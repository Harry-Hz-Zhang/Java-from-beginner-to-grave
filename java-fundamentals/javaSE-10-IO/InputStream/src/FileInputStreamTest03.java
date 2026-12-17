import java.io.FileInputStream;
import java.io.IOException;

/*
    try-with-resources 语法：
        1. 在 try 后面添加一个小括号，在小括号当中声明的资源，离开 try 代码块后都会自动关闭，
           无需再手写 finally 判空和 close() 代码。
        2. try 后面小括号中不能随便写代码，必须实现了 java.lang.AutoCloseable（或其子接口
           java.io.Closeable，提供 close() 方法）的资源类才有资格出现在这里。
        3. 若在括号中声明多个资源，彼此用分号「;」分隔（最后一个分号可省略），程序会按声明的逆序自动关闭。
*/
public class FileInputStreamTest03 {
    public static void main(String[] args) {
        try (FileInputStream fis = new FileInputStream("java-fundamentals/javaSE-10-IO/TESTFILE/Hello.java")) {
            // 准备 byte[] 缓冲区按块读取
            byte[] bytes = new byte[1024];
            int readCount;
            while ((readCount = fis.read(bytes)) != -1) {
                System.out.print(new String(bytes, 0, readCount));
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
