public class ArrayTest02 {
    public static void main(String[] args) {
        int[] a = new int[10];

        for (int i = 0; i < a.length; i++) {
            System.out.println("-> " + a[i]);
        }
        for (int i = a.length - 1; i >= 0; i--) {
            System.out.println("-> " + a[i]);
        }

        // 静态创建数组 -> 2种方式
        int[] b = new int[]{1, 2, 3, 4, 5};
        int[] b_ = {0, 1, 2, 3, 4, 5};

        for (int i = 0; i < b.length; i++) {
            System.out.println("-> " + b[i]);
        }

        // 字符串数组中存储的其实是地址
        String[] s = new String[]{"a", "b", "c", null, "d"};
        for (int i = 0; i < s.length; i++) {
            System.out.println("-> " + s[i]);
        }

        System.out.println(b[b.length - 1]);
        b[b.length - 1] = 100;
        System.out.println(b[b.length - 1]);


        // 直接调用静态方法，打印数组。
        //print({10,2,30,4}); // 这种方式不支持简写。
        print(new int[]{10,2,30,4}); // 方法调用时传参的话，这个参数必须使用完整形式。
    }
    public static void print(int[] arr){
        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i]);
        }
    }
}
