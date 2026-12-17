# IO 流概述与体系结构

本文梳理 Java IO 的核心概念（输入与输出、数据源与流、流的三维分类），并按原学习思维导图还原 `java.io` 核心流体系结构；文中所有类名、继承关系、修饰符与实现接口均已对照本地 OpenJDK 21（`java.base` 模块）核对。

## 输入与输出

对于任何程序设计语言而言，输入与输出（Input/Output，简称 IO）系统都是最基础的核心能力之一。程序在运行时不仅需要处理内存中的数据，还常常需要与外部系统交换数据；这些外部系统既可能是本地硬盘文件、数据库、其他程序，也可能是网络连接或雷达、打印机等外部硬件设备。

由于不同外部系统在物理介质与通信协议上差异很大，Java 通过 IO 流对外部系统的读写操作进行统一抽象，屏蔽底层设备和介质差异，让开发者能够以一致的编程模型完成数据交换。

判断“输入”还是“输出”，始终以**当前正在运行的 Java 程序（内存）**作为参照物：

* **输入（Input）**：核心含义是“读”，指程序从外部系统获取数据到内存中。常见场景包括：
  1. **读取硬盘上的文件内容到程序**：例如视频播放器打开本地视频文件，或文档编辑器打开本地文档。
  2. **读取网络上的内容到程序**：例如在浏览器中输入网址后加载网页内容，或从远程服务器下载文件。
  3. **读取数据库系统中的数据到程序**：例如业务系统从数据库查询用户资料与订单记录。
  4. **读取外部硬件系统产生的数据到程序**：例如车载电脑读取雷达扫描数据或传感器采集信息。
* **输出（Output）**：核心含义是“写”，指程序将内存中的数据写出到外部系统，从而完成结果持久化或驱动外部设备。常见场景包括：
  1. **将数据写出到硬盘中**：例如编辑完文档后点击保存，将最新内容写入本地磁盘文件。
  2. **将数据写出到数据库系统中**：例如用户注册网站会员时，后台程序向数据库写入一条新记录。
  3. **将数据写出到外部硬件系统中**：例如向显示器、打印机或其他外设发送输出内容与控制指令。

## 数据源与流

理解“数据源”和“流”的关系，可以借助日常生活中**水塔与水管**的比喻：

* **数据源（Data Source / Destination）**就像水的来源或目的地（例如水塔、水库或家里的水龙头），它是数据的原始来源或最终目的地。习惯上常把数据的来源与目的地统称为数据源，严格区分时则分别称作**数据源（Data Source）**与**数据目的地（Data Destination）**。数据源本身是静态存在的，无论在硬盘上、网络对端还是内存中，它都不会主动移动。
* **流（Stream）**就像连接水源与目的地的水管本身，是一个抽象的、连续的、**单向**的数据序列通道。流负责在数据源（或目的地）与 Java 程序之间搭建桥梁，由程序主动通过这条通道从数据源读取数据，或向目的地写出数据。

```text
 External Data Source / Destination                                              Java Program (Memory)
+----------------------------------+                                            +---------------------+
|                                  |                                            |                     |
|  File       (.txt, .jpg, ...)    |          Input Stream (read only)          |                     |
|  Network    (Socket)             |   =====================================>   |                     |
|  Memory     (byte[], String)     |     InputStream (byte) / Reader (char)     |    Java Program     |
|  Console    (Keyboard /          |                                            |    (variables,      |
|              Display)            |         Output Stream (write only)         |     arrays, ...)    |
|                                  |   <=====================================   |                     |
|                                  |     OutputStream (byte) / Writer (char)    |                     |
+----------------------------------+                                            +---------------------+
```

> 图例：`External Data Source / Destination` = 外部数据源或目的地，`Java Program (Memory)` = Java 程序（内存），`Input Stream (read only)` = 输入流（只读），`Output Stream (write only)` = 输出流（只写），`File` = 文件，`Network` = 网络连接，`Memory` = 内存，`Console` = 控制台（键盘/显示器）。上下两条粗箭头 `=====>` 与 `<=====` 分别代表独立且单向的数据通道：输入流只能从数据源把数据读入程序，输出流只能从程序把数据写出到目的地。其中 `InputStream` / `OutputStream` 与 `Reader` / `Writer` 分别为字节流与字符流的四大顶层基类，具体分类见下文。

在 Java 中，几乎所有可以读取或写入数据的地方都可以视为数据源，常见的有以下四类：

1. **文件**：最常见的数据源，例如硬盘上的 `.txt`、`.jpg`、`.mp3` 等文件。作为输入源时，程序从中读取文件内容；作为输出目的地时，程序向其中写入数据。
2. **网络连接**：例如与远程服务器或另一个正在运行的应用程序之间建立的网络连接。通过网络套接字（Socket）进行通信时，既可以读取对端发来的数据，也可以向对端写出数据。
3. **内存**：例如内存中的字节数组 `byte[]`、字符数组 `char[]` 或字符串 `String`。程序可以从内存对象中按流的方式读取数据，也可以把数据写出到内存缓冲区。
4. **键盘、控制台与显示器（标准 IO）**：分别对应操作系统的标准输入、标准输出与标准错误设备。Java 在 `System` 类中预置了标准输入 `System.in`（通常关联键盘）、标准输出 `System.out`（通常关联控制台或显示器）和标准错误 `System.err`（通常也关联控制台，专门用于输出错误信息）。需要注意，这三个静态字段保存的是 JVM 启动时预创建好的标准流对象引用，支持在运行期重定向到其他数据源或目的地（见下文「与 JDK 21 源码对照」第 7 点）。

## IO 流的分类

为了从不同角度精准挑选合适的流类，Java IO 流通常按照**流的方向**、**处理的数据单位**以及**连接角色与功能层次**三个维度进行分类。

### 按流的方向分类

* **输入流**：数据从数据源流向 Java 程序，以 `InputStream` 或 `Reader` 作为顶层抽象基类，类名通常以 `InputStream` 或 `Reader` 结尾。
* **输出流**：数据从 Java 程序流向目的地，以 `OutputStream` 或 `Writer` 作为顶层抽象基类，类名通常以 `OutputStream` 或 `Writer` 结尾。

### 按处理的数据单位分类

* **字节流（Byte Streams）**：以字节（8-bit）为基本单位进行读写，顶层基类为 `InputStream` 和 `OutputStream`，命名一般以 `Stream` 结尾。字节流是通用的，可以处理图片、音频、视频等任意二进制文件，也可以处理文本文件；但如果直接按单字节读写多字节编码（如 UTF-8、GBK）的文本，自己处理字符切分与编码转换会比较麻烦。
* **字符流（Character Streams）**：以字符（16-bit Unicode 代码单元，即 Java 的 `char`）为基本单位进行读写，顶层基类为 `Reader` 和 `Writer`，命名一般以 `Reader` 或 `Writer` 结尾。字符流专门为文本数据而设计：当与外部字节数据源交互时，转换层（如 `InputStreamReader`、`OutputStreamWriter` 及其子类）会按照指定或默认的字符编码表完成字节与字符之间的编解码转换，只要所用编码与文本实际编码一致，就能正确处理多字节字符，避免乱码；但它**不能**用于处理图片、音频、视频等二进制文件（因为二进制字节经过字符集解码与重新编码后会发生失真，破坏原始数据）。

上述两个维度组合起来，构成了 `java.io` 中流体系的四大抽象基类：

| 数据单位 \ 流的方向 | 输入流（读） | 输出流（写） |
| --- | --- | --- |
| 字节流（8-bit byte） | `InputStream` | `OutputStream` |
| 字符流（16-bit char） | `Reader` | `Writer` |

### 按连接角色与功能层次分类

* **节点流（普通流）**：直接连接到数据源或目的地进行读写。节点流处于 IO 操作的第一线，所有真实的数据读写最终都必须通过节点流完成。
* **处理流（包装流）**：不直接连接数据源或目的地，而是“处理流的流”。处理流通过构造方法包装另一个已有的流对象，在此基础上叠加缓冲、字符编解码、基本数据类型读写、格式化打印或对象序列化等增强能力，其主要目的是简化编程操作或提高 IO 性能。

```text
Input (read):
+-------------+      +------------------+      +----------------------+      +--------------+
|    File     | ===> | FileInputStream  | ===> | BufferedInputStream  | ===> | Java Program |
| (Data Src)  |      |  (Node Stream)   |      | (Processing Stream)  |      |   (Memory)   |
+-------------+      +------------------+      +----------------------+      +--------------+

Output (write):
+-------------+      +------------------+      +----------------------+      +--------------+
|    File     | <=== | FileOutputStream | <=== | BufferedOutputStream | <=== | Java Program |
| (Data Dest) |      |  (Node Stream)   |      | (Processing Stream)  |      |   (Memory)   |
+-------------+      +------------------+      +----------------------+      +--------------+
```

> 图例：`Data Src` = 数据源，`Data Dest` = 数据目的地，`Node Stream` = 节点流，`Processing Stream` = 处理流，`Java Program (Memory)` = Java 程序（内存）。图中以文件字节缓冲读写为例，展示了典型的装饰者模式（Decorator Pattern）嵌套方式：`FileInputStream` / `FileOutputStream` 作为节点流直接对接磁盘文件，`BufferedInputStream` / `BufferedOutputStream` 作为处理流包裹节点流并增加内存缓冲区，以减少底层系统调用次数；实际开发中还可以继续向外嵌套更多处理流。使用处理流包装节点流时，关闭最外层的处理流即可自动刷新输出缓冲区（对输出流而言）并连带关闭其内部包装的流。

## IO 流的体系结构

Java 在 `java.io` 包中提供了种类丰富的 IO 流类，以便根据数据源类型、功能特性和性能需求进行组合。

### 体系结构图

下图按原思维导图的分支顺序还原了核心 IO 流体系，并结合 OpenJDK 21 源码修正了原图中的三处笔误、补全了 `abstract` 与 `@Deprecated` 标记。

```text
                                                                         +--- BufferedReader
                                                                         |
                                                                         +--- InputStreamReader --- FileReader
                                                                         |
                                                                         +--- StringReader
                                           +--- Reader (abstract) -------+
                                           |                             +--- PipedReader
                                           |                             |
                                           |                             +--- CharArrayReader [1]
                                           |                             |
                                           |                             +--- FilterReader (abstract) --- PushbackReader
                   +--- Character Streams -+
                   |                       |                             +--- BufferedWriter
                   |                       |                             |
                   |                       |                             +--- OutputStreamWriter --- FileWriter
                   |                       |                             |
                   |                       |                             +--- PrintWriter [2]
                   |                       +--- Writer (abstract) -------+
                   |                                                     +--- StringWriter
                   |                                                     |
                   |                                                     +--- PipedWriter
                   |                                                     |
                   |                                                     +--- CharArrayWriter
                   |                                                     |
                   |                                                     +--- FilterWriter (abstract)
+------------+     |
| IO Streams |-----+
+------------+     |
                   |                                                     +--- FileInputStream
                   |                                                     |
                   |                                                     |                         +--- BufferedInputStream
                   |                                                     |                         |
                   |                                                     +--- FilterInputStream ---+--- DataInputStream
                   |                                                     |                         |
                   |                                                     |                         +--- PushbackInputStream [3]
                   |                       +--- InputStream (abstract) --+
                   |                       |                             +--- ObjectInputStream
                   |                       |                             |
                   |                       |                             +--- PipedInputStream
                   |                       |                             |
                   |                       |                             +--- SequenceInputStream
                   |                       |                             |
                   |                       |                             +--- StringBufferInputStream (deprecated)
                   |                       |                             |
                   |                       |                             +--- ByteArrayInputStream
                   +--- Byte Streams ------+
                                           |                             +--- FileOutputStream
                                           |                             |
                                           |                             |                          +--- BufferedOutputStream
                                           |                             |                          |
                                           |                             +--- FilterOutputStream ---+--- DataOutputStream
                                           |                             |                          |
                                           |                             |                          +--- PrintStream
                                           +--- OutputStream (abstract) -+
                                                                         +--- ObjectOutputStream
                                                                         |
                                                                         +--- PipedOutputStream
                                                                         |
                                                                         +--- ByteArrayOutputStream
```

> 图例：`IO Streams` = IO 流，`Character Streams` = 字符流，`Byte Streams` = 字节流。最左侧两级分支（由 `IO Streams` 分为 `Character Streams` 与 `Byte Streams`，再分为四大抽象基类）属于概念分类；从 `Reader`、`Writer`、`InputStream`、`OutputStream` 四个基类向右展开的每一级连线均表示 Java 的类继承（`extends`）关系，父类在左、子类在右。`(abstract)` 表示该类在 JDK 中为抽象类（不能直接 `new`），`(deprecated)` 表示该类已被标注 `@Deprecated` 废弃；`[1]`、`[2]`、`[3]` 标出了原思维导图存在的三处拼写笔误，图中已按 JDK 21 真实类名修正，原图写法见下表。

### 原图文字与笔误对照

| 图中位置 / 标记 | 原思维导图写法 | JDK 21 真实类名 / 译注 |
| --- | --- | --- |
| `IO Streams` | `IO流` | 概念根节点 |
| `Character Streams` | `字符流` | 分类节点 |
| `Byte Streams` | `字节流` | 分类节点 |
| `CharArrayReader [1]` | `ByteArrayReader` | `java.io.CharArrayReader`（JDK 中不存在 `ByteArrayReader`） |
| `PrintWriter [2]` | `PrinterWriter` | `java.io.PrintWriter`（没有 `er`） |
| `PushbackInputStream [3]` | `PushbakInputStream` | `java.io.PushbackInputStream`（漏了字母 `c`） |

### 按角色与用途分类速查

下表从连接角色（节点流/处理流）与功能定位这一维度，重新汇总体系结构图中的 34 个非根流类（加上 `InputStream`、`OutputStream`、`Reader`、`Writer` 4 个顶层基类，完整覆盖导图全部 38 个类）：

| 用途类别 | 常见定位 | 字节流（输入 / 输出） | 字符流（输入 / 输出） |
| --- | --- | --- | --- |
| 文件流 | 节点流（`FileReader`/`FileWriter` 继承自转换流） | `FileInputStream` / `FileOutputStream` | `FileReader` / `FileWriter` |
| 内存数组流 | 节点流 | `ByteArrayInputStream` / `ByteArrayOutputStream` | `CharArrayReader` / `CharArrayWriter` |
| 内存字符串流 | 节点流 | `StringBufferInputStream`（已废弃） / — | `StringReader` / `StringWriter` |
| 管道流（线程间通信） | 节点流 | `PipedInputStream` / `PipedOutputStream` | `PipedReader` / `PipedWriter` |
| 缓冲流 | 处理流 | `BufferedInputStream` / `BufferedOutputStream` | `BufferedReader` / `BufferedWriter` |
| 转换流（字节与字符互转） | 处理流 | — | `InputStreamReader` / `OutputStreamWriter` |
| 数据流（读写基本类型与字符串） | 处理流 | `DataInputStream` / `DataOutputStream` | — |
| 对象流（序列化与反序列化） | 处理流 | `ObjectInputStream` / `ObjectOutputStream` | — |
| 打印流（便捷格式化输出） | 处理流（兼具文件便捷构造） | — / `PrintStream` | — / `PrintWriter` |
| 回退流（预读并推回缓冲区） | 处理流 | `PushbackInputStream` / — | `PushbackReader` / — |
| 合并流（串联多个输入流） | 处理流 | `SequenceInputStream` / — | — |
| 过滤流基类（装饰器基类） | 处理流基类 | `FilterInputStream` / `FilterOutputStream` | `FilterReader` / `FilterWriter` |

## 与 JDK 21 源码对照

下表列出上图中全部 38 个类在 OpenJDK 21（`java.base` 模块）中的准确声明；这些类全部位于 `java.io` 包中，其中所涉及的接口 `Readable` 与 `Appendable` 位于 `java.lang` 包，其余类型与接口（`Closeable`、`Flushable`、`DataInput`、`DataOutput`、`ObjectInput`、`ObjectOutput`、`ObjectStreamConstants`）均位于 `java.io` 包（且 `Closeable extends java.lang.AutoCloseable`）。

| 类型 | JDK 21 中的声明 |
| --- | --- |
| `Reader` | `public abstract class Reader implements Readable, Closeable` |
| `BufferedReader` | `public class BufferedReader extends Reader` |
| `InputStreamReader` | `public class InputStreamReader extends Reader` |
| `FileReader` | `public class FileReader extends InputStreamReader` |
| `StringReader` | `public class StringReader extends Reader` |
| `PipedReader` | `public class PipedReader extends Reader` |
| `CharArrayReader` | `public class CharArrayReader extends Reader` |
| `FilterReader` | `public abstract class FilterReader extends Reader` |
| `PushbackReader` | `public class PushbackReader extends FilterReader` |
| `Writer` | `public abstract class Writer implements Appendable, Closeable, Flushable` |
| `BufferedWriter` | `public class BufferedWriter extends Writer` |
| `OutputStreamWriter` | `public class OutputStreamWriter extends Writer` |
| `FileWriter` | `public class FileWriter extends OutputStreamWriter` |
| `PrintWriter` | `public class PrintWriter extends Writer` |
| `StringWriter` | `public class StringWriter extends Writer` |
| `PipedWriter` | `public class PipedWriter extends Writer` |
| `CharArrayWriter` | `public class CharArrayWriter extends Writer` |
| `FilterWriter` | `public abstract class FilterWriter extends Writer` |
| `InputStream` | `public abstract class InputStream implements Closeable` |
| `FileInputStream` | `public class FileInputStream extends InputStream` |
| `FilterInputStream` | `public class FilterInputStream extends InputStream` |
| `BufferedInputStream` | `public class BufferedInputStream extends FilterInputStream` |
| `DataInputStream` | `public class DataInputStream extends FilterInputStream implements DataInput` |
| `PushbackInputStream` | `public class PushbackInputStream extends FilterInputStream` |
| `ObjectInputStream` | `public class ObjectInputStream extends InputStream implements ObjectInput, ObjectStreamConstants` |
| `PipedInputStream` | `public class PipedInputStream extends InputStream` |
| `SequenceInputStream` | `public class SequenceInputStream extends InputStream` |
| `StringBufferInputStream` | `public class StringBufferInputStream extends InputStream`（`@Deprecated`） |
| `ByteArrayInputStream` | `public class ByteArrayInputStream extends InputStream` |
| `OutputStream` | `public abstract class OutputStream implements Closeable, Flushable` |
| `FileOutputStream` | `public class FileOutputStream extends OutputStream` |
| `FilterOutputStream` | `public class FilterOutputStream extends OutputStream` |
| `BufferedOutputStream` | `public class BufferedOutputStream extends FilterOutputStream` |
| `DataOutputStream` | `public class DataOutputStream extends FilterOutputStream implements DataOutput` |
| `PrintStream` | `public class PrintStream extends FilterOutputStream implements Appendable, Closeable` |
| `ObjectOutputStream` | `public class ObjectOutputStream extends OutputStream implements ObjectOutput, ObjectStreamConstants` |
| `PipedOutputStream` | `public class PipedOutputStream extends OutputStream` |
| `ByteArrayOutputStream` | `public class ByteArrayOutputStream extends OutputStream` |

1. **四大抽象基类与公共资源接口**。`InputStream`、`OutputStream`、`Reader`、`Writer` 均为 `abstract` 类，它们共同实现了 `java.io.Closeable` 接口（该接口继承自 `java.lang.AutoCloseable`），因此四大流家族的所有子类都能放进 `try (...)`（try-with-resources）语句中在代码块结束时自动关闭。两个输出流基类 `OutputStream` 与 `Writer` 还额外实现了 `Flushable`，提供 `flush()` 方法用于将缓冲区中尚未写出的数据强制刷新到底层目的地；字符流基类 `Reader` 与 `Writer` 则分别实现了 `Readable` 和 `Appendable`，方便与 `Scanner`、`Formatter` 等标准库工具协同。
2. **三处笔误与已废弃的 `StringBufferInputStream`**。原思维导图把 `CharArrayReader` 写成了 `ByteArrayReader`、把 `PrintWriter` 写成了 `PrinterWriter`、把 `PushbackInputStream` 写成了 `PushbakInputStream`，JDK 21 标准库中并不存在这三种拼写。另外，`StringBufferInputStream` 自 JDK 1.1 起已被废弃（JDK 源码中标注为 `@Deprecated`）：从其源码可知，`read()` 方法在底层通过 `buffer.charAt(pos++) & 0xFF` 逐字符读取并只截取低 8 位作为字节返回，高 8 位直接被丢弃，无法正确处理中文等非 Latin-1 字符；从字符串读取字符数据时应使用字符流 `StringReader`。
3. **`FileReader` / `FileWriter` 的双重身份与默认编码演进**。在分类速查中，读写文件的 `FileReader` 和 `FileWriter` 常按用途归入文件节点流，但从继承树看，它们分别直接继承自转换流 `InputStreamReader` 和 `OutputStreamWriter`：调用 `new FileReader(...)` 或 `new FileWriter(...)` 时，构造方法会在内部创建一个 `FileInputStream` 或 `FileOutputStream` 交给父类完成字节与字符之间的编解码。从 JDK 11 起，两者新增了直接传入 `Charset` 的构造方法；自 JDK 18（JEP 400）起，未显式指定字符集时使用的 `Charset.defaultCharset()` 在各个操作系统上统一默认为 `UTF-8`（JDK 21 中默认即为 `UTF-8`），消除了不同操作系统之间的默认编码差异（但若读取以 `GBK` 等非 `UTF-8` 编码保存的历史文件，仍需显式指定字符集，否则依然会出现乱码），因此显式指定编码仍是更稳妥的工程习惯。
4. **`Filter*` 家族的修饰符差异与处理流的继承格局**。对照 JDK 21 声明可以看到：`FilterReader` 和 `FilterWriter` 是 `abstract` 类，而 `FilterInputStream` 和 `FilterOutputStream` 在类声明上并没有 `abstract` 修饰符——其中 `FilterInputStream` 的构造方法 `protected FilterInputStream(InputStream in)` 为 `protected`，在外部代码中不能直接 `new`，通常通过子类继承使用；`FilterOutputStream` 的构造方法 `public FilterOutputStream(OutputStream out)` 为 `public`，本身就可以直接实例化。同时，`java.io` 包内没有提供 `FilterWriter` 的公开内置子类，它主要作为基类供开发者自定义字符过滤输出流时继承。此外需要注意，并不是所有“处理流”都继承自 `Filter*`：字节流中的 `ObjectInputStream`、`ObjectOutputStream`、`SequenceInputStream` 直接继承 `InputStream` 或 `OutputStream`，字符流中的 `BufferedReader`、`BufferedWriter`、`PrintWriter`、`InputStreamReader`、`OutputStreamWriter` 也直接继承 `Reader` 或 `Writer`；判断一个类属于节点流还是处理流，依据是它“直接对接数据源，还是封装另一个流”，而不是是否继承自 `Filter*`。
5. **`PrintStream` 与 `PrintWriter` 的双重构造方式**。两者是日常输出最常用的打印流：它们既可以通过构造方法包装一个已有的输出流作为处理流使用（`PrintStream` 包装 `OutputStream`，`PrintWriter` 可包装 `Writer` 或 `OutputStream`），也提供了直接接收 `String` 文件路径或 `File` 对象的便捷构造方法，在内部自动创建并封装底层的文件输出流及字符编码转换逻辑。此外，两个打印流都提供了 `print`、`println`、`printf`、`format` 等免抛 `IOException` 的便捷方法（内部记录错误状态，可通过 `checkError()` 查询）。顺带一提，`PrintStream` 的类声明显式写了 `implements Appendable, Closeable`，其中的 `Closeable` 已通过父类 `FilterOutputStream` 及其父类 `OutputStream` 间接实现，属于 JDK 源码中保留的显式接口标注。
6. **字符流“16-bit Unicode”的准确含义**。Java 中的基本数据类型 `char` 占 16 位，采用 UTF-16 编码表示一个代码单元（code unit）。对于常见汉字和 ASCII 等基本多文种平面（BMP）字符，1 个 `char` 恰好对应 1 个字符；而对于部分生僻汉字和 Emoji 等增补平面字符，1 个字符需要由 2 个 `char` 组成的代理对（surrogate pair）来表示。字符流在内存侧按 `char`（16-bit UTF-16 代码单元）读写，在与外部字节数据源交互时，由转换层按选定的字符编码（如 UTF-8、GBK）完成字节序列与 UTF-16 字符序列之间的映射。
7. **`System.in`、`System.out` 与 `System.err` 的真实类型**。在 `java.lang.System` 中，三者的声明分别是 `public static final InputStream in`、`public static final PrintStream out` 和 `public static final PrintStream err`。严格来说，键盘、控制台和显示器才是物理上的外部数据源或目的地，而 `System.in`、`System.out`、`System.err` 则是 JVM 启动时预先创建好并关联到操作系统标准输入/输出/错误句柄的**流对象**。必要时还可以调用 `System.setIn`、`System.setOut`、`System.setErr` 将它们重定向到文件或其他自定义流。
8. **图中省略的 `java.io` 常见相关类**。上方的思维导图覆盖了学习 Java IO 时最核心的 38 个流类，同一包中还有少量未收入图中的延伸类或辅助类。例如继承自 `BufferedReader` 的行号读取流 `LineNumberReader`、继承自 `FilterInputStream` 且已废弃的 `LineNumberInputStream`；另外，同在 `java.io` 包但**不属于**四大家族继承树的还有 `File`（用于表示文件或目录的路径抽象并执行元数据与目录操作，本身不是流）以及 `RandomAccessFile`（直接继承 `Object`，实现了 `DataOutput`、`DataInput`、`Closeable`，支持通过文件指针在文件任意位置直接读写）。
