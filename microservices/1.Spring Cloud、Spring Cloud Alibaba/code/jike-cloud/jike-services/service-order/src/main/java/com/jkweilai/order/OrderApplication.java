package com.jkweilai.order;

import com.alibaba.cloud.nacos.NacosConfigManager;
import com.alibaba.nacos.api.config.ConfigService;
import com.alibaba.nacos.api.config.listener.Listener;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Bean;

import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

// 启用服务发现，但是对于当前的版本来说，不需要手动指定。
//@EnableDiscoveryClient

// 启动FeignClient扫描
@EnableFeignClients
@SpringBootApplication
public class OrderApplication {
    // 编写主类以及主入口。
    public static void main(String[] args) {
        SpringApplication.run(OrderApplication.class, args);
    }

    // 监听配置的变化
    // ApplicationRunner 是springboot提供的接口：这个接口中的方法将在应用启动后被自动调用。
    // @Bean 注解标注的方法的返回值会被自动纳入IoC容器。
    // 另外还有@Bean注解标注的方法，这个方法上的参数会自动注入。自动从IoC容器中找对应的bean，找不到就会报错。
    // 下面这个代码会自动从IoC容器中找 NacosConfigManager 对象。只要咱们加入了nacos的依赖。这个bean就是存在的，因此可以自动注入。
    // NacosConfigManager: 管理nacos配置信息的管理器。
    @Bean
    public ApplicationRunner getApplicationRunner(NacosConfigManager nacosConfigManager) {
        /*return new ApplicationRunner() {
            @Override
            public void run(ApplicationArguments args) throws Exception {
                // 这个run方法的执行时机：在应用启动之后，这里的run方法会被自动调用。不需要我们管。
                // 如果说以后有这样的需求：在应用启动之后，需要执行一段代码，那么你可以把这段代码放到这里就行了。
            }
        };*/

        return args -> {
            // 获取ConfigService对象
            ConfigService configService = nacosConfigManager.getConfigService();
            // 注册监听
            configService.addListener("service-order-dev.properties", "DEFAULT_GROUP", new Listener() {
                @Override
                public Executor getExecutor() {
                    // 底层是通过线程池来监听的配置变化的，因此这个方法要求返回一个线程池
                    return Executors.newFixedThreadPool(5);
                }

                @Override
                public void receiveConfigInfo(String configInfo) {
                    System.out.println("配置信息发生了变化：" + configInfo);
                    System.out.println("发送邮件....");
                }
            });
        };
    }
}
