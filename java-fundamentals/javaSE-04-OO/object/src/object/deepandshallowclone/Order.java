package object.deepandshallowclone;

public class Order implements Cloneable {
    private TotalPrice totalPrice;

    public Order(TotalPrice totalPrice) {
        this.totalPrice = totalPrice;
    }

    public TotalPrice getTotalPrice() {
        return totalPrice;
    }

    @Override
    public Order clone() throws CloneNotSupportedException {
        // 浅克隆只复制字段的值，两个订单仍引用同一个 TotalPrice 对象。
        return (Order)super.clone();
    }

    public Order deepClone() throws CloneNotSupportedException {
        Order newOrder = clone();
        // 让新订单引用自己的 TotalPrice 对象。
        if (totalPrice != null) {
            newOrder.totalPrice = totalPrice.clone();
        }
        return newOrder;
    }

    @Override
    public String toString() {
        return "Order{totalPrice=" + totalPrice + '}';
    }
}
