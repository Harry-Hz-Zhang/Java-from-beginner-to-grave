public class OperatorDemo {
    public static void main(String[] args) {
        int score = 55;
        score += 10;

        boolean passed = score >= 60 && score <= 100;
        System.out.println(passed ? "及格" : "未及格");

        System.out.println(0b110 & 0b011); // 按位与只保留两个数中同为 1 的位。
    }
}
