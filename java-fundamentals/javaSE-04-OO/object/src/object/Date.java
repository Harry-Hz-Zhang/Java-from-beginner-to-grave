package object;

public class Date {
    private int year;
    private int month;
    private int day;

    public Date() { }
    public Date(int year, int month, int day) {
        this.year = year;
        this.month = month;
        this.day = day;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public int getMonth() {
        return month;
    }

    public void setMonth(int month) {
        this.month = month;
    }

    public int getDay() {
        return day;
    }

    public void setDay(int day) {
        this.day = day;
    }

    @Override
    public String toString() {
        return  "Date{" + "year=" + year + ", month=" + month + ", day=" + day + '}';
    }

    @Override
    public boolean equals(Object obj) {
        // 如果两个引用指向同一个对象，直接返回 true，提升性能
        if (this == obj) {
            return true;
        }
        // instanceof 会自动处理 obj 为 null 的情况，为 null 时直接返回 false
        if (obj instanceof Date d) {
            return this.year == d.year && this.month == d.month && this.day == d.day;
        }
        return false;
    }
}
