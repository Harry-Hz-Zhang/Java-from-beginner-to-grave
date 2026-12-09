public class Main {
    public static void main(String[] args) {
        // 创建2行3列的字符串数组
        String[][] students = new String[2][3];

        // 初始化数据
        students[0][0] = "张三";
        students[0][1] = "李四";
        students[0][2] = "王五";
        students[1][0] = "赵六";
        students[1][1] = "钱七";
        students[1][2] = "孙八";

        // 遍历输出
        System.out.println("学生名单:");
        for (int i = 0; i < students.length; i++) {
            System.out.print("第 " + (i + 1) + " 组: ");
            for (int j = 0; j < students[i].length; j++) {
                System.out.print(students[i][j] + " ");
            }
            System.out.println();
        }

        int[][] arr = new int[3][];
//        arr[0] = {1, 2}; // X
        arr[0] = new int[2];
        arr[1] = new int[4];
        arr[2] = new int[3];

        // 直接初始化不规则二维数组
        String[][] students_ = new String[4][];

        students_[0] = new String[]{"张三", "李四"};           // 2个学生
        students_[1] = new String[]{"王五", "赵六", "钱七"};   // 3个学生
        students_[2] = new String[]{"孙八"};                  // 1个学生
        students_[3] = new String[]{"周九", "吴十", "郑十一", "王十二"}; // 4个学生
    }
}