import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

public class CalendarTest02 {
    public static void main(String[] args) {
        Calendar ca = Calendar.getInstance();

//        ca.set(Calendar.YEAR, 2019);
//        ca.set(2018, 1, 1);
//        ca.set(2018, 1, 1, 1, 1);
//        ca.set(2018, 1, 1, 1, 1, 1);
//
//        ca.set(2018, Calendar.AUGUST, 1);

        int i = ca.get(Calendar.DAY_OF_WEEK);
        switch (i) {
            case 1 -> System.out.println("Sunday");
            case 2 -> System.out.println("Monday");
            case 3 -> System.out.println("Tuesday");
            case 4 -> System.out.println("Wednesday");
            case 5 -> System.out.println("Thursday");
            case 6 -> System.out.println("Friday");
            case 7 -> System.out.println("Saturday");
            default -> System.out.println("Unknown");
        }

        ca.add(Calendar.MINUTE, 10);

        System.out.println(ca.get(Calendar.MINUTE));

        // 获得Calendar对象保存的时间
        Date d = ca.getTime();
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss SSS");
        System.out.println(simpleDateFormat.format(d));

        Calendar calendar = Calendar.getInstance();
        Date test_d;
        try {
            test_d = simpleDateFormat.parse("2008-08-18 08:08:08 1");
        } catch (ParseException e) {
            throw new RuntimeException(e);
        }
        calendar.setTime(test_d);

    }
}
