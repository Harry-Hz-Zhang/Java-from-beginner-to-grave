import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

/*
    Date ==> String（日期格式化）
    String ==> Date（解析日期）
*/
public class DateTest03 {
    public static void main(String[] args) throws ParseException {
        // Date ==> String
        Date date = new Date(); // 获取系统当前日期
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss"); // 创建日期格式化对象
        String dateStr = sdf.format(date); // 格式化
        System.out.println(dateStr);

        // String ==> Date
        String strDate = "2008-08-08 08:08:08 888";
        sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss SSS");
        Date date2 = sdf.parse(strDate);  // 解析
        System.out.println(date2);
    }
}
