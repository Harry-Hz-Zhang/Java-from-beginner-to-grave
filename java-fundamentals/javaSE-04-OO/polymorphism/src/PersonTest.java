public class PersonTest {
    public static void main(String[] args) {
        Person person = new Student();

        System.out.println(person.name);  // 输出 P
//        是因为在编译阶段，person 绑定的就是 Person
//        实例变量不存在覆盖的说法


    }
}
