# Bean 的生命周期

## Bean生命周期之5步

### 图
```text
   (*)  start
    |
    v
  +------------------------------+
  | 1. Instantiate Bean          | <--- no-arg constructor  -> new User()
  +------------------------------+      createBeanInstance()
    |
    v
  +------------------------------+
  | 2. Populate Properties       | <--- setter methods      -> setName(..)
  +------------------------------+      populateBean()
    |
    v
  +------------------------------+
  | 3. Initialize Bean           | <--- init-method (custom)-> initBean()
  +------------------------------+      initializeBean()
    |
    v
  +------------------------------+
  | 4. Use Bean                  | <--- getBean()           -> user.xxx()
  +------------------------------+
    |
    v
  +------------------------------+
  | 5. Destroy Bean              | <--- destroy-method      -> destroyBean()
  +------------------------------+      (on context.close())
    |
    v
   (@)  end

```
> 图例：Instantiate Bean = 实例化 Bean，Populate Properties = Bean 属性赋值，Initialize Bean = 初始化 Bean，Use Bean = 使用 Bean，Destroy Bean = 销毁 Bean。箭头右侧第一行是这一步调用的方法，第二行是 Spring 源码里对应的方法。

### 步骤：

[/Users/zhanghongze/Projects/Java-from-beginner-to-grave/spring/spring-04-bean-life-cycle/src/main/java/org/harry/spring/User.java]
1. 实例化 Bean：Spring 调用无参构造方法创建对象，对应源码 createBeanInstance()。
2. Bean 属性赋值：Spring 调用 set 方法注入属性（<property name="name" .../> 会调用 setName()），对应源码 populateBean()。
3. 初始化 Bean：Spring 调用你自己配置的 init 方法，对应源码 initializeBean()。这个方法需要你自己写，并在 XML 里用 init-method 指定，否则看不到这一步的效果。
4. 使用 Bean：通过 getBean() 拿到 Bean 后调用它的业务方法，比如 userService.save()。
5. 销毁 Bean：Spring 调用你自己配置的 destroy 方法。这一步只有手动关闭容器才会触发，也就是调用 context.close()。

## Bean生命周期之7步

**在以上的5步中，第3步是初始化Bean，如果你还想在初始化前和初始化后添加代码，可以加入“Bean后处理器”。**

编写一个类实现BeanPostProcessor类，并且重写before和after方法：[/Users/zhanghongze/Projects/Java-from-beginner-to-grave/spring/spring-04-bean-life-cycle/src/main/java/org/harry/spring/LogBeanPostProcessor.java]

一定要注意：在 spring.xml 文件中配置的Bean后处理器将作用于当前配置文件中所有的Bean。

所以其实在第一步和第二步之前都是什么事情也干不了的，只有到了第二步，也就是 setter 注入的时候，才可以进行一些操作


## Bean生命周期之10步

**一句话理解：** 10 步就是在 5 步的基础上，在「初始化 Bean」前后多插了几个“检查点”和“钩子”，让你有更多机会在 Bean 创建、销毁的过程中插入自己的代码。

### 图

```text
         (*) start
         |
         v
    +--------------------------------------+
    | 1. Instantiate Bean                  |      <-- User()  no-arg constructor
    +--------------------------------------+
         |
         v
    +--------------------------------------+
    | 2. Populate Properties               |      <-- setName(..)
    +--------------------------------------+
         |
  +======|== INIT phase ========================+
  |      v                                      |
  | +--------------------------------------+    |
  | | 3. Check *Aware interfaces           |    | <-- setBeanName()
  | |                                      |    |     setBeanClassLoader()
  | +--------------------------------------+    |     setBeanFactory()
  |      |                                      |
  |      v                                      |
  | +--------------------------------------+    |
  | | 4. BeanPostProcessor: before         |    | <-- postProcessBeforeInitialization()
  | +--------------------------------------+    |
  |      |                                      |
  |      v                                      |
  | +--------------------------------------+    |
  | | 5. Check InitializingBean            |    | <-- afterPropertiesSet()
  | +--------------------------------------+    |
  |      |                                      |
  |      v                                      |
  | +--------------------------------------+    |
  | | 6. Initialize Bean                   |    | <-- init-method -> initBean()
  | +--------------------------------------+    |
  |      |                                      |
  |      v                                      |
  | +--------------------------------------+    |
  | | 7. BeanPostProcessor: after          |    | <-- postProcessAfterInitialization()
  | +--------------------------------------+    |
  |      |                                      |
  +======|======================================+
         |
  +======|== USE phase =========================+
  |      v                                      |
  | +--------------------------------------+    |
  | | 8. Use Bean                          |    | <-- getBean() -> user.xxx()
  | +--------------------------------------+    |
  |      |                                      |
  +======|======================================+
         |
  +======|== DESTROY phase =====================+
  |      |  (triggered by context.close())      |
  |      v                                      |
  | +--------------------------------------+    |
  | | 9. Check DisposableBean              |    | <-- destroy()
  | +--------------------------------------+    |
  |      |                                      |
  |      v                                      |
  | +--------------------------------------+    |
  | | 10. Destroy Bean                     |    | <-- destroy-method -> destroyBean()
  | +--------------------------------------+    |
  |      |                                      |
  +======|======================================+
         |
         v
         (@) end
```

> 图例：Instantiate Bean = 实例化 Bean，Populate Properties = Bean 属性赋值，Check \*Aware interfaces = 检查 Bean 是否实现了 Aware 相关接口，BeanPostProcessor before / after = Bean 后处理器 before / after 执行，Check InitializingBean = 检查是否实现了 InitializingBean 接口，Initialize Bean = 初始化 Bean，Use Bean = 使用 Bean，Check DisposableBean = 检查是否实现了 DisposableBean 接口，Destroy Bean = 销毁 Bean。INIT / USE / DESTROY phase = 初始化 / 使用 / 销毁阶段。箭头右侧是这一步会被调用的方法。

### 和 5 步、7 步对比

| 5 步 | 7 步 | 10 步 |
| --- | --- | --- |
| 1. 实例化 Bean | 1. 实例化 Bean | 1. 实例化 Bean |
| 2. Bean 属性赋值 | 2. Bean 属性赋值 | 2. Bean 属性赋值 |
|  |  | **3. 检查 Aware 相关接口** |
|  | 3. 后处理器 before | 4. 后处理器 before |
|  |  | **5. 检查 InitializingBean 接口** |
| 3. 初始化 Bean | 4. 初始化 Bean | 6. 初始化 Bean |
|  | 5. 后处理器 after | 7. 后处理器 after |
| 4. 使用 Bean | 6. 使用 Bean | 8. 使用 Bean |
|  |  | **9. 检查 DisposableBean 接口** |
| 5. 销毁 Bean | 7. 销毁 Bean | 10. 销毁 Bean |

加粗的 3 步就是 10 步比 7 步多出来的部分，它们都是“**检查 Bean 有没有实现某个接口，实现了就调用**”。

### 每一步在干什么

1. **实例化 Bean**：调用无参构造方法 `User()`，对象“出生”了，但属性都是空的。
2. **Bean 属性赋值**：调用 `setName()` 等 set 方法，把 XML 里配置的值塞进去。
3. **检查 Aware 相关接口**：Spring 问一句“你想知道一些关于自己的信息吗？”，实现了哪个接口就把对应的东西“告诉”你（见下一节）。
4. **Bean 后处理器 before**：调用 `BeanPostProcessor` 的 `postProcessBeforeInitialization()`，在初始化**之前**插入代码。
5. **检查 InitializingBean 接口**：如果实现了，就调用 `afterPropertiesSet()`。从名字就能看出来：属性设置完了（after properties set），做点准备工作吧。
6. **初始化 Bean**：调用你在 XML 中用 `init-method` 配置的方法，比如 `initBean()`。
7. **Bean 后处理器 after**：调用 `postProcessAfterInitialization()`，在初始化**之后**插入代码。到这一步，Bean 才算真正“准备好了”。
8. **使用 Bean**：`getBean()` 拿到它，调用业务方法。
9. **检查 DisposableBean 接口**：容器关闭时，如果实现了，就先调用 `destroy()`。
10. **销毁 Bean**：再调用你在 XML 中用 `destroy-method` 配置的方法，比如 `destroyBean()`。

### Aware 相关接口是什么意思？

`Aware` 的意思是“**知道的、意识到的**”。默认情况下，Bean 只管干活，**它不知道自己叫什么、被谁加载、住在哪个工厂里**。如果 Bean 想知道这些信息，就实现对应的 Aware 接口，Spring 会在第 3 步主动把信息“递”给它：

| 接口 | Spring 会调用的方法 | 传给 Bean 的东西 |
| --- | --- | --- |
| `BeanNameAware` | `setBeanName(String name)` | 这个 Bean 的名字（XML 里的 `id`，比如 `"user"`） |
| `BeanClassLoaderAware` | `setBeanClassLoader(ClassLoader classLoader)` | 加载这个 Bean 的类加载器 |
| `BeanFactoryAware` | `setBeanFactory(BeanFactory beanFactory)` | 创建这个 Bean 的 Bean 工厂对象 |

可以把它想象成新员工入职：公司（Spring）先把你招进来（实例化），给你发工位和电脑（属性赋值），然后如果你主动问，HR 会告诉你“你的工号是多少（BeanName）、你是哪个部门招的（ClassLoader）、你属于哪家公司（BeanFactory）”。

### 两种写法的对照：接口 vs XML 配置

初始化和销毁各有两种“插代码”的方式，**接口方式先执行，XML 配置方式后执行**：

| 时机 | 实现接口（先执行） | XML 配置（后执行） |
| --- | --- | --- |
| 初始化 | `InitializingBean.afterPropertiesSet()`（第 5 步） | `init-method="initBean"`（第 6 步） |
| 销毁 | `DisposableBean.destroy()`（第 9 步） | `destroy-method="destroyBean"`（第 10 步） |

实际开发中更推荐 XML 配置（或注解 `@PostConstruct` / `@PreDestroy`）的方式，因为实现接口会让你的类和 Spring 绑死在一起。

### 测试代码

让 `User` 类实现 5 个接口：`BeanNameAware`、`BeanClassLoaderAware`、`BeanFactoryAware`、`InitializingBean`、`DisposableBean`，并实现所有方法：

```java
public class User implements BeanNameAware, BeanClassLoaderAware, BeanFactoryAware,
                             InitializingBean, DisposableBean {
    private String name;

    public User() {
        System.out.println("1.实例化Bean");
    }

    public void setName(String name) {
        this.name = name;
        System.out.println("2.Bean属性赋值");
    }

    public void initBean() {
        System.out.println("6.初始化Bean");
    }

    public void destroyBean() {
        System.out.println("10.销毁Bean");
    }

    @Override
    public void setBeanClassLoader(ClassLoader classLoader) {
        System.out.println("3.类加载器：" + classLoader);
    }

    @Override
    public void setBeanFactory(BeanFactory beanFactory) throws BeansException {
        System.out.println("3.Bean工厂：" + beanFactory);
    }

    @Override
    public void setBeanName(String name) {
        System.out.println("3.bean名字：" + name);
    }

    @Override
    public void destroy() throws Exception {
        System.out.println("9.DisposableBean destroy");
    }

    @Override
    public void afterPropertiesSet() throws Exception {
        System.out.println("5.afterPropertiesSet执行");
    }
}
```

第 4 步和第 7 步来自 Bean 后处理器（上一节的 `LogBeanPostProcessor`），记得在 `spring.xml` 里把它和 `User` 一起配置上：

```xml
<bean class="org.harry.spring.LogBeanPostProcessor"/>

<bean id="user" class="org.harry.spring.User"
      init-method="initBean" destroy-method="destroyBean">
    <property name="name" value="zhangsan"/>
</bean>
```

预期输出顺序（第 4、7 步的文字取决于你后处理器里怎么写）：

```text
1.实例化Bean
2.Bean属性赋值
3.bean名字：user
3.类加载器：jdk.internal.loader.ClassLoaders$AppClassLoader@...
3.Bean工厂：org.springframework.beans.factory.support.DefaultListableBeanFactory@...
4.Bean后处理器的before方法执行
5.afterPropertiesSet执行
6.初始化Bean
7.Bean后处理器的after方法执行
8.使用Bean
9.DisposableBean destroy
10.销毁Bean
```

### 小结

* 三个 Aware 接口的执行顺序固定是：`BeanName` → `BeanClassLoader` → `BeanFactory`。
* 第 3、5、9 步是“**可选的**”：Bean 没实现对应接口，Spring 就直接跳过。
* 第 4、7 步需要配置 Bean 后处理器才会执行，而且它作用于**当前配置文件中所有的 Bean**。
* 第 9、10 步只有调用 `context.close()` 关闭容器才会触发，并且只对 `singleton` 作用域的 Bean 生效。
