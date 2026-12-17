package comparator;

import java.util.Comparator;

public class VipComparatorByName implements Comparator<Vip> {
    @Override
    public int compare(Vip o1, Vip o2) {
        return o1.getName().compareTo(o2.getName());
    }
}
