package model;

public class TestUser {
    public static void main(String[] args) {
        User user = new User();
//        System.out.println(user.privateVar);  // X
        System.out.println(user.defaultVar);
        System.out.println(user.protectedVar);
        System.out.println(user.publicVar);
    }
}
