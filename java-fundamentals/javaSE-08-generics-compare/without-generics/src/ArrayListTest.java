public class ArrayListTest {
    public static void main(String[] args) {
        ArrayList a = new ArrayList(100);
        a.add("abc");
        a.add('z');
        a.add(1);
        a.add(true);
        a.add(Math.PI);

        for (int i = 0; i < a.size(); i++) {
            System.out.println(a.get(i));

            /*
                没有泛型的代码很麻烦，而且容易出问题
                每一次都需要向下转型

                实际开发中集合存储的元素类型一般都是统一的
             */
            if (a.get(i) instanceof String s) {
                System.out.println(s.charAt(0));
            }
        }
    }
}
