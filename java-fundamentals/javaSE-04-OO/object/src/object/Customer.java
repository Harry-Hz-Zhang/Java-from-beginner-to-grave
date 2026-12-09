package object;

public class Customer {
    private String name;
    private Address address;
    public Customer() {}
    public Customer(String name, Address address) {
        this.name = name;
        this.address = address;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Customer c) {
            return this.name.equals(c.name) && this.address.equals(c.address);
        }
        return false;
    }

    @Override
    public String toString() {
        return "Customer{" +
                "name='" + name + '\'' +
                ", address=" + address +  // 默认调用 toString 方法
                '}';
    }

}
