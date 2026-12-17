import java.util.UUID;

public class Main {
    public static void main(String[] args) {
        // 生成一个随机的UUID对象
        UUID uuid = UUID.randomUUID();

        // 把UUID对象转化为字符串
        String code = uuid.toString();
        System.out.println(code);
    }
}