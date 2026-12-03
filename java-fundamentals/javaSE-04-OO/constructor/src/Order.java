public class Order {
    private int total;

//    public Order() {
//        System.out.println("构造方法开始执行");
//    }
//    public Order(int total) {
//        System.out.println("构造方法开始执行");
//        this.total = total;
//    }
    // 构造方法中的东西写了两次，不优雅


    // 构造代码块是可以复用的构造部分
    {
        System.out.println("构造方法开始执行");
    }
    public Order() {}
    public Order(int total) {
        this.total = total;
    }

    public static void main(String[] args) {
        Order o1 = new Order();
        Order o2 = new Order(1);

    }
}
