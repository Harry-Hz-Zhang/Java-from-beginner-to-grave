import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class ListTest02 {
    public static void main(String[] args) {
        List<String> list = new ArrayList<>(List.of(new String[]{"harry", "h", "hz", "HZ"}));

        for (int i = 0; i < list.size(); i++) {
            String name = list.get(i);
            System.out.println(name);
        }
        for (Iterator<String> i = list.iterator(); i.hasNext(); ) {
            System.out.println(i.next());
        }

        // 3. for each也可以用。（for each本质上也是一种语法糖。）
        for (String name : list) {
            System.out.println(name);
        }
        // 上面这个for each和以下这个代码本质上是一样的。
        // 以上的for each编译之后的代码就是下面这个代码。
        for (Iterator<String> iterator = list.iterator(); iterator.hasNext(); ) {
            String name = iterator.next();
            System.out.println(name);
        }

    }
}
