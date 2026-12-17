package comparator;

import java.util.Comparator;

public class VipComparatorByAge implements Comparator<Vip> {
    @Override
    public int compare(Vip o1, Vip o2) {
        return new Integer(o1.getAge()).compareTo(o2.getAge());
    }
}
