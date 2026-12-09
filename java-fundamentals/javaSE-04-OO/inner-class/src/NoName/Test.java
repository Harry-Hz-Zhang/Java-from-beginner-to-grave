package NoName;

import NoName.impl.UserServiceImpl;

public class Test {
    public static void main(String[] args) {
        SystemService systemService = new SystemService();

        UserService userService = new UserServiceImpl();  // 多态
        systemService.exit(userService);

        systemService.exit(new UserService() {   // { } 就代表着接口的实现
            // 这里可以是一个 new 抽象类
            @Override
            public void logout() {
                System.out.println("LOGOUT!!!!!!!!!");
            }

            // 首先定义了一个没有名字的匿名内部类 -> 实现了一个方法
            //
        });
    }
}
