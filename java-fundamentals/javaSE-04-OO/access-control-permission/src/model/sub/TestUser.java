package model.sub;

import model.*;

public class TestUser {
    public static void main(String[] args) {
        User user = new User();
//        System.out.println(user.privateVar);  // X
//        System.out.println(user.defaultVar);  // X
//        System.out.println(user.protectedVar);  // X
        System.out.println(user.publicVar);

        SubUser user_ = new SubUser();

        user_.Test();
    }
}
