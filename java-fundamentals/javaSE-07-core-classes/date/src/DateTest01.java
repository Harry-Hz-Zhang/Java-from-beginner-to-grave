import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

public class DateTest01 {
    public static void main(String[] args) {
        // 通过 java.util.Date 来创建日期时间
        // Date 日期类中的大部分构造方法都过时了。没有过时的只有两个：
        // Date()
        // Date(long date)

        // 无参数构造方法：获取的是系统当前日期时间。
        Date now = new Date();
        System.out.println(now);
        // 日期格式化
        //SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        //SimpleDateFormat sdf = new SimpleDateFormat("HH:mm:ss yyyy-MM-dd");
        //SimpleDateFormat sdf = new SimpleDateFormat("HH:mm:ss");
        //SimpleDateFormat sdf = new SimpleDateFormat("HH/mm/ss");

        SimpleDateFormat sdf = new SimpleDateFormat("HH");
        String strDate = sdf.format(now);
        System.out.println(strDate);
    }
}
