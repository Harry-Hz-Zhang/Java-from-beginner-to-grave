package com.jkweilai.demo;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

@SpringBootTest
class SpringSecurityDemoApplicationTests {

    @Test
    void testBcrypt() {
        // BCrypt 密码编码器。
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

        // 对密码进行编码
        String password = encoder.encode("123");

        // 每一次执行输出结果都是不同的。
        // $2a$10$.GyF8EJtw4xeX/MrYTp6xOA2Sz1gC.jj7Hv7v5o8j/B4.rvtlwvKW
        // $2a$ ：算法标识,这表示使用的是 BCrypt 算法
        // 10$：工作因子,默认10，最小4，最大31。这里的 10 意思是 2¹⁰ 次迭代（即 1024 轮）
        // .GyF8EJtw4xeX/MrYTp6xO ：盐。这是一个 22 个字符（16字节）的随机值
        // A2Sz1gC.jj7Hv7v5o8j/B4.rvtlwvKW ：最终的哈希结果，经过 1024 轮计算后得到的 24 字节 的最终密文
        System.out.println(password);

        // $2a$10$db3m3Uj9i5S2zOMi4NwkreOelAejY8lVrFLtA4dCSstgOvDeitrpC
        // $2a$10$FnvOSZaqPJfijM.LdVFt.umLBdGOVNbXbst6hesDYgyvtHRBd3GYu
        // $2a$ 10$ IqYLSITQrk0ZhzNnAz/fnO 6P.0rROZlwKJWzGwWAMq8G0i8zcAEqq

        // 虽然每一次密码都是不一样的，但是这个结果是true？为什么？
        // 不一样是因为盐值不同导致的不同，matches方法每一次都会从密文中提取最新盐值。然后将最新盐值和密码结合之后再重新哈希。
        // 整个过程用户是无感知的。
        System.out.println(encoder.matches("123", password));
    }

}
