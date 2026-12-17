# JavaSE-10 IO 流

1. **IO 流的四大家族**

   Java IO 流体系的四个顶层抽象基类均位于 `java.io` 包中：

   | 类名 | 方向与操作 | 数据单位 |
   | --- | --- | --- |
   | `java.io.InputStream` | 输入、读 | 字节流 |
   | `java.io.OutputStream` | 输出、写 | 字节流 |
   | `java.io.Reader` | 输入、读 | 字符流 |
   | `java.io.Writer` | 输出、写 | 字符流 |

2. **所有流都实现了 `Closeable` 接口**

   在 `java.io` 流的体系结构中，所有的流都实现了 `java.io.Closeable`（可关闭的，继承自 `java.lang.AutoCloseable`）接口，因此都提供了 `close()` 方法用于关闭流。

   > 注意：流使用完毕之后一定要养成关闭的习惯（或使用 `try-with-resources` 语句自动关闭），因为流会占用底层操作系统等宝贵资源，比较耗费资源。

3. **所有输出流都实现了 `Flushable` 接口**

   在 `java.io` 流的体系结构中，所有的输出流（`OutputStream`、`Writer` 及其子类）都实现了 `java.io.Flushable`（可刷新的）接口，因此都提供了 `flush()` 方法用于刷新输出流。

   > 作用是什么？`flush()` 会将输出流中残留的数据强行写出并清空缓冲区。特别是对于 IO 流中的缓冲输出流来说，每次写完数据后都需要养成手动刷新一下的习惯。

更多关于 IO 概念与完整继承体系的内容，请参阅 [IO流概述与体系结构.md](./docs/IO流概述与体系结构.md)。
