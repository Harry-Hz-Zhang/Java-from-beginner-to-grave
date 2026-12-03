// 自定义的日期
public class Date {
    private  int day;
    private int month;
    private int year;

//    // 无参数构造方法
//    public Date() {
//        this.day = 1;
//        this.month = 1;
//        this.year = 1;
//    }

    // 代码复用
    public Date() {
        this(1, 1);  // 只能写在第一行
//        this();  // 递归构造函数调用
    }

    // 全参数构造方法
    public Date(int day, int month, int year) {
        this.day = day;
        this.month = month;
        this.year = year;
    }
    public Date(int day, int month) {
        this.day = day;
        this.month = month;
    }

    public void print() {
        System.out.println(day + "/" + month + "/" + year);
    }
}
