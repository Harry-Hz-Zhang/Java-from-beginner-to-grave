package NoName;

public class SystemService {
    public void exit(UserService userService) {
        System.out.println("正在退出系统");
        userService.logout();
        System.out.println("已经退出系统");
    }
}
