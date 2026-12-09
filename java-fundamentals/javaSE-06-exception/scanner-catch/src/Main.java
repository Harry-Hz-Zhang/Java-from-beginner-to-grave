import java.util.InputMismatchException;
import java.util.Scanner;

/*
    需求：
        1. 使用Scanner接收用户键盘输入。（无限循环接收）
        2. 只允许用户输入数字
        3. 当用户输入字符串（非数字时），提示用户，并继续接收用户输入。
        4. 使用异常处理机制。

    这个程序的设计目的：什么时候 try...catch
 */

public class Main {

    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        while(true){
            System.out.print("请输入一个数字：");
            try {
                int num = s.nextInt();  // 异常之后，根本不会到 next 个位置，所以一直异常
                System.out.println("您输入的数字是：" + num);
            }catch (InputMismatchException e){
                System.out.println("输入非法！");
            }
        }
    }
}