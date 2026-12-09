public class Main {
    public static void main(String[] args) {
        m1();
    }

    public static void m1() {
        try {
            m2();
        } catch (IllegalAgeException e) {
//            throw new RuntimeException(e);
            e.printStackTrace();
        } catch (IllegalNameException e) {
//            throw new RuntimeException(e);
            e.printStackTrace();
        }
        System.out.println("hello java");
    }

    public static void m2() throws IllegalAgeException, IllegalNameException {
        m3();
    }

    public static void m3() throws IllegalAgeException, IllegalNameException {
        Customer customer = new Customer();
        customer.setAge(200);
        customer.setName("jack");
    }
}
