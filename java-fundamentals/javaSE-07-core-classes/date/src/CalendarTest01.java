import java.util.Calendar;

public class CalendarTest01 {
    public static void main(String[] args) {
        // Calendar日历类
        // 通过静态方法创建当前日期对象
        // 获得保存“当前时间”的Calender对象
        Calendar calendar = Calendar.getInstance();

        // 底层创建的对象是：java.util.GregorianCalendar 这个类
        System.out.println(calendar);

        // 日历信息非常详细，怎么获取日历当中的部分信息。
        // 获取日历当中年信息

        // get方法的参数是常量：常量在这里前作用是
        // 1.增强可读性
        // 2.安全

        int year = calendar.get(Calendar.YEAR); // 获取年份

        // 注意：0表示1月，1表示2月，2表示3月，...，11表示12月
        int month = calendar.get(Calendar.MONTH);// 获取月份
        int day = calendar.get(Calendar.DAY_OF_MONTH); // 获取本月第几天
        int hour = calendar.get(Calendar.HOUR_OF_DAY); // 获取小时
        int minute = calendar.get(Calendar.MINUTE); // 获取分钟
        int second = calendar.get(Calendar.SECOND); // 获取秒
        int milliSecond = calendar.get(Calendar.MILLISECOND); // 获取毫秒

        // 注意：1表示星期日，2表示星期一，...，7表示星期六
        int week = calendar.get(Calendar.DAY_OF_WEEK); // 获取星期几
        int days = calendar.get(Calendar.DAY_OF_YEAR); // 获取本年度第几天

        System.out.println(
                year + " "
                + month + " "
                + day + " "
                + hour + " "
                + minute + " "
                + second + " "
                + milliSecond + " "
                + week + " "
                + days);

    }
}
