package object.deepandshallowclone;

public class CloneTest {
    public static void main(String[] args) throws CloneNotSupportedException {
        System.out.println("浅克隆");
        testClone(false);

        System.out.println();
        System.out.println("深克隆");
        testClone(true);
    }

    private static void testClone(boolean deepClone) throws CloneNotSupportedException {
        // 创建对象
        TotalPrice totalPrice = new TotalPrice(10000);
        Order order = new Order(totalPrice);
        System.out.println(order);

        // 克隆对象
        Order newOrder = deepClone ? order.deepClone() : order.clone();
        System.out.println(newOrder);

        // 修改 10000 为 5000
        // 看看原对象内部的数据有没有被破坏
        newOrder.getTotalPrice().setNumber(5000);

        System.out.println("原对象的总价： " + order.getTotalPrice().getNumber());
        System.out.println("新对象的总价： " + newOrder.getTotalPrice().getNumber());
    }
}
