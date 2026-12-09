package model.sub;

import model.User;

public class SubUser extends User {
    public void Test() {
        System.out.println(this.protectedVar);
        System.out.println(this.publicVar);

        // 这里的 protected 可以访问是因为在当前的这个 Test() { } 括号内部
        // 所以是可以访问的
    }
}
