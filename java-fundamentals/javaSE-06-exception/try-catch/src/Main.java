/*
    处理异常的第二种方式：真正的处理（捕捉）
        语法格式：
            try {
                尝试执行一段可能会发生异常的代码;
                尝试执行一段可能会发生异常的代码;
            } catch(异常类型的名字1 变量名){
                当程序发生的异常是"异常类型1"的话，进入这个分支执行
            } catch(异常类型的名字2 变量名){

            } catch(异常类型的名字3 变量名){

            } catch(异常类型的名字4 变量名){

            }...
        1. try 语句块中写的代码是有可能发生异常的java语句。表示尝试执行。
        2. 当 try 语句块中的代码发生异常之后，拿着异常的类型 和 catch中的异常类型进行比对，如果类型一致，则进入该
        catch分支，然后处理异常。
        3. catch语句可以编写多个，但是必须遵循 从上到下，从小到大。
 */
public class Main {
    public static void main(String[] args) {
        try {
            m1();
        } catch (IllegalNameException e) {
            throw new RuntimeException(e);
        } catch (IllegalAgeException e) {
            throw new RuntimeException(e);
        }
    }

    public static void m1() throws IllegalNameException, IllegalAgeException{
        Customer customer = new Customer();
        customer.setAge(200);
        customer.setName("jack");
    }

}