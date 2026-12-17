package comparator;

import java.util.Arrays;
import java.util.Comparator;

public class VipTest {
    public static void main(String[] args) {
        // 创建Vip多个对象
        Vip v1 = new Vip("jack", 20);
        Vip v2 = new Vip("lucy", 21);
        Vip v3 = new Vip("tom", 22);
        Vip v4 = new Vip("jerry", 23);
        Vip v5 = new Vip("lisi", 18);

        Vip[] vips = {v1, v2, v3, v4, v5};

        // 排序
        Arrays.sort(vips, new VipComparatorByAge());
        // 遍历
        for (Vip vip : vips) {
            System.out.println(vip);
        }
        Arrays.sort(vips, new Comparator<Vip>() {
            @Override
            public int compare(Vip o1, Vip o2) {
                return o1.getName().equals(o2.getName()) ? o2.getAge() - o1.getAge() : o1.getName().compareTo(o2.getName());
            }
        });

        System.out.println(Arrays.toString(vips));
    }
}
