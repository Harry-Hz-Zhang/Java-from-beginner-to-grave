/*
    异常的处理包括两种方式:
        第一种方式: 在方法的签名后面添加 “throws 异常类型名”，将异常继续上抛给调用者，让调用者来处理。
        第二种方式: 使用“try..catch”语法进行异常的捕捉。

        怎么选择?
            如果希望这个异常调用者来处理，一定选择: throws。
*/
public class Customer {
    private String name;
    private int age;

    public Customer() {};

    public Customer(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) throws IllegalNameException {
        if (name == null) {
            throw new IllegalNameException("no name");
        }
        if (name.isEmpty()) {
            throw new IllegalNameException("no name");
        }
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) throws IllegalAgeException {
        if (!(age >= 1 && age <= 100) ) {
            // 手动让异常发生。
            // 以下这一行代码可以完成两个效果：
            // 第一：将异常信息传递出去，传递给调用者。
            // 第二：终止当前方法的执行。
            throw new IllegalAgeException("年龄非法");

            // 之后无法写代码 -> 因为到不了
        }
        this.age = age;
    }
}
