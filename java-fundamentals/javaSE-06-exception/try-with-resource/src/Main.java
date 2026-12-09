import java.io.FileInputStream;
import java.io.IOException;

/*
    try-with-resource语法。
    使用这种语法，我们是不需要手动释放资源的，资源自动释放。
 */

public class Main {
    public static void main(String[] args) {

        // 凡是在 try后面小括号中定义的资源，都会被自动管理，自动释放，不需要程序员手动释放了。
        try(FileInputStream io = new FileInputStream("d")) {
            int data = io.read();
            System.out.println("oi oi oi");
        } catch (IOException e) {
            e.printStackTrace();
            System.out.println(e.getMessage());
        }
    }
}