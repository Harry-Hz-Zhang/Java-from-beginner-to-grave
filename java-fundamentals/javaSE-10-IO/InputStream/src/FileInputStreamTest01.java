import java.io.FileInputStream;
import java.io.IOException;

/**
 *  java.io.FileInputStream
 *      1. 文件字节输入流
 *      2. 以字节为单位读取，一次读取 1 byte = 8 bit
 */

public class FileInputStreamTest01 {
    public static void main(String[] args)  {

        FileInputStream in = null;
        try {
            in = new FileInputStream("java-fundamentals/javaSE-10-IO/TESTFILE/test.txt");
            // 一个 char 是两个 byte

            // 如果返回值 == -1 表示没有读取到任何的数据，表示已经到了末尾
            int readByte;
            while ((readByte = in.read()) != -1) {
                System.out.print(readByte + " ");
            }
        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            if (in != null) {
                try {
                    in.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }


    }
}
