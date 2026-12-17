import java.io.FileInputStream;

/*
    FileInputStream 常用方法：
        1. long skip(long n)：跳过并丢弃输入流中的 n 个字节（返回值是实际跳过的字节数）。
        2. int available()：返回当前流中还能读取到的剩余字节数量（对本地文件即文件剩余未读字节数）。
*/
public class FileInputStreamTest04 {
    public static void main(String[] args) throws Exception {
        FileInputStream in = new FileInputStream("java-fundamentals/javaSE-10-IO/TESTFILE/test.txt");

        // 跳过两个字节。
        long k = in.skip(2);  // 跳过了 a  b

        // 读
        System.out.println(new String(new byte[]{(byte) in.read()}) + ", k = " + k); // 99

        // 现在流中还能读取到的剩余的字节数量。
        System.out.println("剩余字节数量: " + in.available());

        in.close();
    }
}
