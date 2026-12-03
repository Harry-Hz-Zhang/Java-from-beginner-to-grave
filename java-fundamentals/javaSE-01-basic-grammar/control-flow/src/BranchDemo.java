public class BranchDemo {
    public static void main(String[] args) {
        int score = 75;
        if (score >= 60) {
            System.out.println("及格");
        } else {
            System.out.println("未及格");
        }

        int day = 2;
        switch (day) {
            case 1:
                System.out.println("周一");
                break;
            case 2:
                System.out.println("周二");
                break;
            default:
                System.out.println("其他日期");
        }
    }
}
