import java.text.SimpleDateFormat;
import java.util.Date;

public class DateTest02 {
    public static void main(String[] args) {
        Date date = new Date(1); // 传入毫秒数进行构造
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss SSS");
        System.out.println(simpleDateFormat.format(date));
        // 1970-01-01 08:00:00 001

        // 因为在东八区，所以会快 8h

        Date d1 = new Date(System.currentTimeMillis());
        System.out.println(simpleDateFormat.format(d1));

        // 往前数 10 天
        Date dd1 = new Date(System.currentTimeMillis() - 1000 * 60 * 60 * 24 * 10);
        System.out.println(simpleDateFormat.format(dd1));
    }
}
