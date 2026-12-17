import java.io.FileOutputStream;
import java.nio.charset.StandardCharsets;

/*
    java.io.FileOutputStream:
        1. 文件字节输出流。负责写，以字节方式。
        2. 将内存中的数据，写到硬盘文件上。
        3. 构造方法：
            new FileOutputStream("java-fundamentals/javaSE-10-IO/TESTFILE/test2.txt");
            当文件不存在时，会自动新建文件。

            new FileOutputStream("java-fundamentals/javaSE-10-IO/TESTFILE/Hello.java");
            一上来就会将 Hello.java 文件中内容全部清空，再写入。
        4. FileOutputStream中的常用方法：
            void write(byte[] b) 将整个byte[]数组写出
            void write(byte[] b, int off, int len) 将byte数组的一部分写出
            void write(int b) 写一个字节
*/

public class FileOutputStreamTest01 {
    public static void main(String[] args) throws Exception {
        // 创建文件字节输出流。
        // FileOutputStream out = new FileOutputStream("java-fundamentals/javaSE-10-IO/TESTFILE/test2.txt");
        // 一上来全部清空原始文件，再开始写

        // 这里一上来就不会清空源文件，而是直接 append
        FileOutputStream out =
                new FileOutputStream("java-fundamentals/javaSE-10-IO/TESTFILE/test2.txt", true);

        // 开始写
        // out.write(97);
        // out.write(99);
        // out.write(100);

        String s = "我是harry";
        byte[] bytes = s.getBytes();
        out.write(bytes);

        // 刷新并关闭流
        //     out.flush();  // 暂时不需要这个是因为当前的这个不是缓冲流

        out.close();
    }
}
