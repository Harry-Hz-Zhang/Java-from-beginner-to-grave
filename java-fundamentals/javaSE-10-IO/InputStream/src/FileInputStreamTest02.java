import java.io.FileInputStream;
import java.io.IOException;

/*
    1. FileInputStream的 int read()方法，效率较低：
        一次读取一个字节，假设一个文件是1KB，则 1024个字节。如果采用这个read()方法一次读取一个字节，
        那么程序和硬盘的交互次数是1024次，内存和硬盘的交互次数越多，效率越低。磁盘读和写是一种机械行为。
        CPU的处理速度是极快的，但是由于硬盘的处理速度比较慢，造成了IO阻塞（等待：CPU一直等硬盘）

    2. FileInputStream的 int read(byte[] bs)，效率相对较高：
        在内存当中可以提前准备一个byte[]数组，然后一次从硬盘上最多读取 bs.length 个字节。
        通过这种方式，减少内存和硬盘的交互次数，减少IO的次数，提高程序的执行效率。因此这种
        方式使用较多。

    3. 下面这个代码只适合读英文 / 数字字符的版本，读取中文时就会出现字符编码的问题
        是我们自己对于底层的字节进行处理的，造成的切割问题
*/

public class FileInputStreamTest02 {
    public static void main(String[] args) {
        FileInputStream fis = null;
        try {
            fis = new FileInputStream("java-fundamentals/javaSE-10-IO/TESTFILE/Hello.java");
            // 开始读
            // 准备一个 byte[] 数组.
            byte[] bytes = new byte[10];  // 准备长度 = 10 的字节数组，一次做多读取 10 个字节

            int resCount = 0;
            while ((resCount = fis.read(bytes)) != -1) {
                System.out.print(new String(bytes, 0, resCount));
            }

        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            if (fis != null) {
                try {
                    fis.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }
    }
}
