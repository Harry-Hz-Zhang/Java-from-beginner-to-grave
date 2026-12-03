# Java Package 与源代码根目录（Sources Root）详解

> 本文整理自学习问答记录，系统梳理 Java 中包（`package`）与物理文件夹的对应关系、同包/父子包边界、IntelliJ IDEA 蓝色目录（Sources Root）的识别原理，以及底层原生工具 `javac` / `java` 定位根目录与类路径的实际机制，并配套本模块 `src/` 下的可运行示例项目进行验证。

---

## 核心结论速览

| 核心问题 | 结论 |
| --- | --- |
| `package` 和文件夹层级有没有关系？ | **在同一个源代码根目录下严格一一对应**；但**跨多个源代码根目录或 JAR 包**时，物理位置很远的文件只要相对根目录的子路径和 `package` 声明一致，就属于同一个包。 |
| 放在同一个文件夹下就等于同包吗？ | **前提是文件顶部的 `package` 声明一致**。决定归属的根本依据是 `package` 语句而非单纯文件夹位置；父文件夹与子文件夹属于**完全独立**的两个包。 |
| IDEA 为什么会自动把根目录标蓝？ | 不是口头约定，而是 IDEA 解析了配置文件：普通模块读取 `.iml` 中的 `<sourceFolder>`，Maven 模块读取 `pom.xml` 继承的 Super POM 默认约定。 |
| 底层 `javac` / `java` 怎么识别根目录？ | 底层工具不认识 `.iml`，完全依赖命令行参数：编译期靠 `javac -sourcepath` 和 `-d`，运行期靠 `java -cp`；省略参数时默认以当前终端目录为根。 |

---

## 一、Package 与文件夹层级的关系

### 1. 单个源代码根目录内：严格一一对应

在 Java 项目中，存放源码的起点文件夹被称为**源代码根目录（Sources Root）**（例如普通模块中的 `src`，或 Maven 项目中的 `src/main/java`）。

在同一个源代码根目录内部，**每一级包名都必须对应一层真实的物理文件夹**，包名中的点号 `.` 直接对应目录层级分隔符：

- 当文件第一行声明 `package com.harry.user;` 时，编译器和 IDE 要求该文件必须位于 `<Sources Root>/com/harry/user/` 目录下。
- 如果文件被放进了 `<Sources Root>/abc/` 目录，却依然声明 `package com.harry.user;`，IDE 会直接提示语法错误，编译器按包路径查找类时也会因路径不匹配而失败。

### 2. 跨多个源代码根目录：物理隔离、逻辑统一

一个完整的 Java 项目通常包含多个源代码根目录，还可能引入外部工程打包好的 JAR 归档文件。在编译和运行时，构建工具与 JVM 会把各个源代码根目录（编译后对应的字节码输出目录，例如 `target/classes`、`target/test-classes`）以及外部 JAR 包合并到一个统一的**类路径（Classpath）**中。

因此，物理位置相隔很远的两个文件，只要它们各自相对于所属源代码根目录的子路径一致，且文件顶部的 `package` 声明一致，就属于同一个包。最典型的工程场景是主业务代码与单元测试代码分离：

```text
my-project/
├── src/main/java/
│   └── com/harry/
│       └── User.java          （声明：package com.harry;）
└── src/test/java/
    └── com/harry/
        └── UserTest.java      （声明：package com.harry;）
```

### 3. 对访问控制权限的实际影响与边界条件

- **测试友好且目录整洁**：由于 `UserTest` 与 `User` 在逻辑上属于同一个包，测试类可以直接访问 `User` 类中用**缺省（不写修饰符）**和 **`protected`** 修饰的成员，既方便测试内部细节，又不会把测试代码混进正式业务目录。
- **Java 9+ 模块化（JPMS）的边界条件**：在传统 Classpath 模式下，不同工程模块甚至可以定义相同的包名；但若启用了 Java 9 引入的模块化系统（JPMS），把同一个包拆散放到两个不同模块里的行为被称为**拆分包（Split Package）**，会被编译器禁止。不过主业务代码与单元测试代码最终归属同一模块，不受此限制。

---

## 二、「同文件夹 = 同包」的成立条件与常见误区

在规范的 Java 项目中，“同一个文件夹下的类属于同一个包”通常成立，但**最终决定类归属的依据是代码第一行的 `package` 声明，而不是单纯的文件夹位置**。

### 成立的两种常见情况

1. **同一子文件夹 + 一致的 `package` 声明**：例如两个文件都在 `src/com/harry/packagedemo/model/` 下，且顶部都写了 `package com.harry.packagedemo.model;`。使用 IDE 新建类时会自动补全对应包声明，只要不手动改坏，自然同包。
2. **源码根目录第一层 + 均无 `package` 声明（无名包）**：直接放在 `src/` 第一层且都不写 `package` 语句的类，归属于**无名包（Unnamed Package）**。无名包内的类可以互相访问，但只适合语法初学练习，不适合正式工程项目（且有包名的类无法 `import` 无名包里的类）。

### 两个必须警惕的误区

1. **同文件夹但 `package` 声明不一致**：如果两个文件同在 `com/harry/` 目录下，但一个写了 `package com.harry;`，另一个漏写或写成了别的包名，IDE 会直接报告包声明与目录路径不匹配的错误，编译器也不会把它们当作同包（按 `-sourcepath` 查找类时同样会因路径不匹配而失败）。
2. **父文件夹与子文件夹属于完全独立的包**：虽然硬盘上的 `com/harry/sub/` 位于 `com/harry/` 内部，但 **Java 的包之间不存在上下级继承关系**。在访问控制校验时，`com.harry` 和 `com.harry.sub` 是两个互不相干的独立包：
   - 互相引用必须显式使用 `import`（或全限定类名）；
   - 彼此**不能**互相访问缺省（包私有）权限的成员变量和方法。

---

## 三、源代码根目录（Sources Root）的定义与 IDEA 蓝色目录原理

源代码根目录并不是靠口头约定的“玄学规范”，而是由**项目配置文件显式记录、再由 IDE 解析生效**的实际配置。IntelliJ IDEA 把目录图标标成蓝色，正是配置生效后的可视化体现。

### 1. 普通 Java 模块：通过 `.iml` 文件识别

以本模块 `javaSE-02-package` 为例，模块根目录下存在 IntelliJ IDEA 专属的模块配置文件 `javaSE-02-package.iml`（XML 格式），其中明确记录了源码根目录：

```xml
<content url="file://$MODULE_DIR$">
  <sourceFolder url="file://$MODULE_DIR$/src" isTestSource="false" />
</content>
```

`isTestSource="false"` 表示该目录是正式主源代码目录（蓝色）；若为 `true`，则会显示为测试源代码目录（绿色）。

### 2. Maven 模块：通过 `pom.xml` 与 Super POM 内置约定识别

以 `javaSE-01-basic-grammar`（Maven 模块名 `javaSE-01-basic`）模块为例，其根目录包含 Maven 核心配置文件 `pom.xml`。Maven 遵循**约定优于配置（Convention over Configuration）**原则，所有 Maven 项目默认继承一份内置全局配置 **Super POM**，其中预先约定了目录角色：

- `src/main/java`：主业务代码根目录（IDEA 标蓝）
- `src/test/java`：单元测试代码根目录（IDEA 标绿）
- `target`：编译与打包产物目录（IDEA 标橙，排除源码索引）

当 IDEA 识别到 `pom.xml` 时，就会按 Maven 规范初始化目录属性并将其可视化。

### 3. 目录标蓝后的底层影响

将文件夹标记为 Sources Root 不仅是视觉区分，更直接影响 IDE 的语义分析与构建行为：

1. **决定包名计算的起点**：IDEA 校验 `package` 语句时，严格从蓝色目录的下一层开始计算。例如 `src/main/java` 中只有 `java` 是蓝色，因此外层的 `src` 和 `main` 不会计入包名，内部 `com/harry/...` 才对应包名 `com.harry...`。
2. **决定代码是否参与编译与索引**：点击运行按钮时，IDE 只会自动扫描并编译蓝色（主源码）和绿色（测试源码）目录下的 `.java` 文件；放进普通灰色目录里的 `.java` 文件只会被当作普通纯文本处理。

### 4. 如何修改 Sources Root

- **普通 `.iml` 模块**：右键目标文件夹 -> `Mark Directory as` -> `Sources Root`，IDEA 会直接将新路径写入 `.iml` 文件，文件夹立即变蓝。
- **Maven 模块**：仅靠右键临时修改会在下次 `Reload Maven Project` 时被 `pom.xml` 覆盖；如需永久修改，应在 `pom.xml` 的 `<build>` 中通过 `<sourceDirectory>` 标签声明。

---

## 四、底层原生工具（`javac` 与 `java`）如何识别根目录

JDK 原生命令行工具 `javac`（编译器）和 `java`（JVM 启动命令）**完全不认识 `.iml` 文件**，也不具备“自动查找源码根目录”的能力。它们完全依赖执行命令时显式传入的参数；若不传参数，则默认把**当前终端工作目录**视为根目录。

### 1. 编译阶段：`javac` 通过 `-sourcepath` 与 `-d` 定位目录

- `-sourcepath <dir>`：指定源代码根目录。当编译入口文件遇到对本项目其他类的引用（如 `com.harry.packagedemo.model.Account`）时，`javac` 会从 `-sourcepath` 指定的根目录出发，顺着 `com/harry/packagedemo/model/Account.java` 自动定位并一并编译。
- `-d <dir>`：指定 `.class` 字节码输出根目录。编译器会读取源码第一行的 `package` 声明，并在输出目录下自动生成对应的包目录层级。

示例命令：

```bash
javac -encoding UTF-8 -sourcepath src -d out src/com/harry/packagedemo/PackageDemoMain.java
```

### 2. 运行阶段：`java` 通过 `-cp`（`-classpath`）定位字节码根目录

运行阶段 JVM 不再关心 `.java` 源码位置，只关心编译生成的 `.class` 字节码放在哪个根目录下：

- `-cp <dir>`（全称 `-classpath`）：告诉 JVM 去哪个根目录搜索类文件。
- 紧跟其后的是**全限定类名**（包名 + 类名，用 `.` 分隔，**不要**带 `.class` 后缀，也不要写成文件路径）。

示例命令：

```bash
java -cp out com.harry.packagedemo.PackageDemoMain
```

JVM 会以 `out` 为根，将 `com.harry.packagedemo.PackageDemoMain` 映射为 `out/com/harry/packagedemo/PackageDemoMain.class` 并加载执行。

### 3. IDEA 与底层工具的真实关系

大型项目往往包含众多源码目录与第三方依赖库，手动拼接极长的 `-sourcepath`、`-d`、`-cp` 命令既繁琐又容易出错。**IntelliJ IDEA 的本质作用是读取 `.iml` 或 `pom.xml` 中记录的路径配置，在你点击绿色运行按钮时，自动替你拼装出标准的 `javac` 与 `java -classpath ...` 命令并交给底层 JDK 执行**。

> **亲手验证技巧**：在 IDEA 中运行任意包含 `main` 方法的类后，展开底部 `Run` 控制台第一行被折叠的命令，就能直接看到 IDEA 在后台拼装出的完整 `java -classpath ...` 调用命令。

---

## 五、本模块配套演示项目说明

本模块的 `src/` 目录下配套编写了一个简洁、零依赖的 `package` 演示项目，目录结构如下：

```text
javaSE-02-package/
├── javaSE-02-package.iml
├── docs/
│   └── package与源代码根目录详解.md
└── src/
    └── com/
        └── harry/
            └── packagedemo/
                ├── PackageDemoMain.java         # 主入口：串联全部演示场景，并演示同名类冲突解决
                ├── model/
                │   ├── Account.java             # 核心实体：定义 4 种访问权限成员，演示包与目录严格对应
                │   ├── SamePackageHelper.java   # 同包助手：演示同文件夹同包无需 import，可访问 default/protected/public
                │   └── sub/
                │       └── SubPackageTester.java # 子包测试：演示父包与子包完全独立，需 import 且不可访问 default/protected
                └── service/
                    ├── VipAccount.java          # 跨包子类：演示跨包继承可访问父类 protected，仍不可访问 default
                    └── Date.java                # 同名自定义类：与 java.util.Date 同名，演示命名空间隔离
```

### 覆盖的核心知识点

1. **包与目录一一对应**：`src` 在 `javaSE-02-package.iml` 中被声明为 Sources Root，其下 `com/harry/packagedemo/...` 严格映射各级包名。
2. **同包免 `import` 与包级权限**：`SamePackageHelper` 与 `Account` 同属 `com.harry.packagedemo.model`，可直接访问 `default`、`protected`、`public` 成员。
3. **父子包无继承关系**：`SubPackageTester` 位于物理子目录 `model/sub/`，包名为 `com.harry.packagedemo.model.sub`，必须 `import` 父包中的 `Account`，且只能访问其 `public` 成员。
4. **跨包子类权限边界**：`VipAccount` 位于 `com.harry.packagedemo.service` 并继承 `Account`，可访问 `protected` 和 `public` 成员，仍无法访问 `default` 和 `private` 成员。
5. **命名空间防冲突与全限定类名**：`PackageDemoMain` 同时使用自定义 `com.harry.packagedemo.service.Date` 与 JDK 标准库 `java.util.Date`，演示如何通过包机制避免类名冲突。

### 终端命令行实操验证

在 `javaSE-02-package` 模块目录下执行以下命令，即可亲手验证前文所述的 `javac -sourcepath -d` 与 `java -cp` 机制：

```bash
# 在仓库根目录下进入本模块目录
cd java-fundamentals/javaSE-02-package

# 1. 仅传入入口文件，借助 -sourcepath src 自动发现并编译所有被引用的同项目源码，输出到 out 目录
javac -encoding UTF-8 -sourcepath src -d out src/com/harry/packagedemo/PackageDemoMain.java

# 2. 查看 out 目录下编译器按 package 声明自动生成的目录层级
find out -type f

# 3. 通过 -cp out 指定类路径根目录，传入全限定类名运行
java -cp out com.harry.packagedemo.PackageDemoMain
```
