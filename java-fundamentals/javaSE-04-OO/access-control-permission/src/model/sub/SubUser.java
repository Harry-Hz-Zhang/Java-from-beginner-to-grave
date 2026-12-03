package model.sub;

import model.User;

public class SubUser extends User {
    public void Test() {
        System.out.println(this.protectedVar);
        System.out.println(this.publicVar);
    }
}
