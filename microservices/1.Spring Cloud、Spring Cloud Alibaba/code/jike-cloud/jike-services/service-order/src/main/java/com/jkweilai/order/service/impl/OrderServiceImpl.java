package com.jkweilai.order.service.impl;

import com.alibaba.csp.sentinel.Entry;
import com.alibaba.csp.sentinel.SphU;
import com.alibaba.csp.sentinel.annotation.SentinelResource;
import com.alibaba.csp.sentinel.slots.block.BlockException;
import com.jkweilai.order.entity.Order;
import com.jkweilai.order.feign.ProductFeignClient;
import com.jkweilai.order.service.OrderService;
import com.jkweilai.product.entity.Product;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.client.ServiceInstance;
import org.springframework.cloud.client.discovery.DiscoveryClient;
import org.springframework.cloud.client.loadbalancer.LoadBalancerClient;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;

@Service
@Slf4j
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {

    // 专门负责完成：服务发现的API核心客户端对象。
    // 这个主要作用是：发现可用的服务实例，然后通过可用的服务实例拼接URL。
    //private final DiscoveryClient discoveryClient;

    //private final LoadBalancerClient loadBalancerClient;

    // 默认情况下，不做任何特殊处理，RestTemplate不是采用负载均衡的方式远程调用。
    // 这个主要作用是：发送HTTP请求，完成远程调用。（扮演的角色和后面要学习的Feign性质是一样的。）
    //private final RestTemplate restTemplate;

    // 注入Feign客户端（就像你注入Mapper是一样的）
    private final ProductFeignClient productFeignClient;

    @Override
    // 定义createOrder方法是一个资源。
    @SentinelResource(value = "createOrder", blockHandler = "createOrderFallback")
    public Order createOrder(String orderId, String userId) {

        // 根据商品的id查询商品的信息。
        // 假设我们知道这个商品的服务名称是：service-product
        // 直接获取 service-product 服务所有的可用实例。
        // 不管是用哪一种技术实现的远程调用，是使用RestTemplate还是使用Feign，都需要提供两样东西：一个是服务的名字，一个是web接口的地址。
        //List<ServiceInstance> instances = discoveryClient.getInstances("service-product");
        // 从List集合中随便选择一个可用的实例（因为不知道这个List集合中元素的个数，建议取第一个元素）
        //ServiceInstance instance = instances.get(0);

        // 采用负载均衡的方式（这个instance不是固定的。符合负载均衡）
        //ServiceInstance instance = loadBalancerClient.choose("service-product");

        // 获取uri
        //String uri = instance.getUri().toString();
        //log.info("uri: {}", uri);
        // 拼接URL
        //String url = uri + "/api/product/666"; // 666 是商品的id
        //log.info("url: {}", url);

        // 能够达到负载均衡效果的URL。
        //String url = "http://service-product/api/product/666";

        // 发送HTTP请求。
        //Product product = restTemplate.getForObject(url, Product.class);

        // 使用SpringCloud OpenFeign客户端发送HTTP请求，获取商品服务中的商品对象。
        // 以下代码就是一个远程服务调用：使用SpringCloud OpenFeign来完成。
        Product product = productFeignClient.getProductById("666");

        // 这里把数据固定死了。
        Order order = new Order();
        order.setId(orderId);
        order.setUserId(userId);
        order.setNickName("老杜带你学编程");
        order.setAddress("天津北辰区河北工业大学科技园10号楼");

        // 总金额
        order.setTotalAmount(product.getPrice().multiply(new BigDecimal(product.getBuyCount())));

        // 订单关联的商品
        order.setProductList(List.of(product));

        return order;
    }

    // 兜底回调：除了方法名之外，方法的签名与上面方法的签名一致，另外，这个方法还可以有一个BlockException的参数用来接收抛出的异常
    public Order createOrderFallback(String orderId, String userId, BlockException blockException) {
        Order order = new Order();
        order.setId(orderId);
        order.setUserId(userId);
        order.setAddress("异常信息：" + blockException.getClass());
        order.setNickName("未知昵称");
        order.setTotalAmount(BigDecimal.ZERO);
        order.setProductList(null);
        return order;
    }


    /*@Override
    public Order createOrder(String orderId, String userId) {
        // 保护以下这段代码，流控为QPS：1
        Entry entry = null;
        try {
            // 判断是否违规（入口）
            // 当请求违背了myResource资源对应的规则，这一行代码会抛异常。
            entry = SphU.entry("myResource");

            // 从远程获取商品
            Product product = productFeignClient.getProductById("123");

            Order order = new Order();
            order.setId(orderId);
            order.setUserId(userId);
            order.setAddress("天津南开区向阳路街道");
            order.setNickName("极课未来");
            order.setTotalAmount(product.getPrice().multiply(new BigDecimal(product.getBuyCount())));
            order.setProductList(Arrays.asList(product));
            return order;
        } catch (BlockException e) {
            // 如果违规
            // 兜底
            Order order = new Order();
            order.setId(orderId);
            order.setUserId(userId);
            order.setAddress("");
            order.setNickName("未知问题：" + e.getClass());
            order.setTotalAmount(new BigDecimal(0));
            order.setProductList(null);
            return order;

        } finally {
            // 出口
            if (entry != null) {
                entry.exit();
            }
        }
    }*/
}
