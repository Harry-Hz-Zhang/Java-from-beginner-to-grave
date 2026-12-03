public class LoopDemo {
    public static void main(String[] args) {
        for (int i = 1; i <= 5; i++) {
            if (i == 2) {
                continue; // 跳过本轮。
            }
            if (i == 4) {
                break; // 结束循环。
            }
            System.out.println(i);
        }

        int count = 2;
        while (count > 0) {
            System.out.println(count);
            count--;
        }

        do {
            System.out.println("至少执行一次");
        } while (count > 0);
    }
}
