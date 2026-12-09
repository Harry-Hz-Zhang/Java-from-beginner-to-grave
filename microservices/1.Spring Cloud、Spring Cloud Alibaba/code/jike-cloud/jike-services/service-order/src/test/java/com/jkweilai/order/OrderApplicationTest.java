package com.jkweilai.order;

import com.alibaba.cloud.nacos.discovery.NacosDiscoveryClient;
import com.jkweilai.order.feign.WeatherFeignClient;
import jakarta.annotation.Resource;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.cloud.client.ServiceInstance;
import org.springframework.cloud.client.discovery.DiscoveryClient;

import java.net.URI;
import java.util.List;

// springboot项目的单元测试类，必须使用这个注解标注。
@SpringBootTest
public class OrderApplicationTest {

    // 注入“服务发现”客户端对象
    // DiscoveryClient 是spring cloud通用的，适合任何注册中心使用。
    @Resource
    private DiscoveryClient discoveryClient;

    @Test
    void test01(){
        // 通过“服务发现客户端对象”获取所有的可用的服务名称列表。
        List<String> services = discoveryClient.getServices();
        System.out.println("可用的服务：" + services.size());
        // 遍历服务
        for (String serviceName : services){
            System.out.println("服务的名称：" + serviceName);
            // 根据服务的名字获取这个服务下所有可用的实例。
            List<ServiceInstance> instances = discoveryClient.getInstances(serviceName);
            for (ServiceInstance instance : instances){
                // 获取实例的信息：IP地址和PORT
                /*String ip = instance.getHost();
                int port = instance.getPort();
                System.out.println("实例：" + ip + ":" + port);*/
                String uri = instance.getUri().toString();
                System.out.println(uri);
            }
        }
    }

    // 使用Nacos专用的DiscoveryClient来完成服务的发现。
    @Resource
    private NacosDiscoveryClient nacosDiscoveryClient;

    @Test
    void test02(){
        List<String> services = nacosDiscoveryClient.getServices();
        for (String serviceName : services){
            System.out.println("服务名称：" + serviceName);
            List<ServiceInstance> instances = nacosDiscoveryClient.getInstances(serviceName);
            for (ServiceInstance instance : instances){
                String uri = instance.getUri().toString();
                System.out.println(uri);
            }
        }
    }

    // 将Feign客户端对象注入进来。
    @Resource
    private WeatherFeignClient weatherFeignClient;

    // 测试调用和风天气接口获取实时的天气信息。
    @Test
    void test03(){
        String location = "101010100";
        String apiKey = "2e190ee392ca4538bb0736e2ab795bf1";
        String weatherNow = weatherFeignClient.getWeatherNow(location, apiKey);
        System.out.println(weatherNow);
    }

}



















