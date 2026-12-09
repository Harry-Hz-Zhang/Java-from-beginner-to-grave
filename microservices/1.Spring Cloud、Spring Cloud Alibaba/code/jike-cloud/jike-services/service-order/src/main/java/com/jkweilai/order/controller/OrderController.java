package com.jkweilai.order.controller;

import com.alibaba.csp.sentinel.annotation.SentinelResource;
import com.alibaba.csp.sentinel.slots.block.BlockException;
import com.jkweilai.order.config.OrderDiscountProperties;
import com.jkweilai.order.config.OrderInventoryProperties;
import com.jkweilai.order.entity.Order;
import com.jkweilai.order.service.OrderService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;

@RefreshScope // 启用动态刷新，这样当nacos中的配置信息修改之后，微服务不需要重启，直接可以获取到最新的配置信息。
@RestController
//@RequestMapping("/api/order")
@RequiredArgsConstructor
@Slf4j
public class OrderController {

    private final OrderService orderService;

    // 读取nacos配置中心上的配置。
    @Value("${order.discount.enable}")
    private Boolean orderDiscountEnable;

    @Value("${order.discount.rate}")
    private Double orderDiscountRate;

    @Value("${order.inventory.timeout}")
    private Long orderInventoryTimeout;

    @Value("${order.timeout.unpaid-auto-cancel}")
    private Long orderTimeoutUnpaidAutoCancel;

    @Value("${order.db-url}")
    private String orderDbUrl;

    @Value("${product.db-url}")
    private String productDbUrl;

    @GetMapping("/config")
    public String config(){
        return "折扣开关：" + orderDiscountEnable + "，折扣率：" + orderDiscountRate + "，查询库存的超时时间："
                + orderInventoryTimeout + "，超时多长时间未支付时关单：" + orderTimeoutUnpaidAutoCancel
                + "，OrderDbUrl=" + orderDbUrl
                + "，productDbUrl=" + productDbUrl;
    }

    /*private final OrderDiscountProperties orderDiscountProperties;
    private final OrderInventoryProperties orderInventoryProperties;

    @GetMapping("/config")
    public String config(){
        return "折扣开关：" + orderDiscountProperties.getEnable() + "，折扣率：" + orderDiscountProperties.getRate() + "，查询库存的超时时间：" + orderInventoryProperties.getTimeout();
    }*/

    // 普通下单（web接口：它是一个资源。）
    @GetMapping("/create/{orderId}/{userId}")
    public Order create(@PathVariable("orderId") String orderId, @PathVariable("userId") String userId) {
        Order order = orderService.createOrder(orderId, userId);
        return order;
    }


    // 秒杀下单（web接口：它也是一个资源）
    @GetMapping({"/seckill/{orderId}/{userId}"})
    // 热点规则的限制，重新定义资源埋点
    @SentinelResource(value = "seckill", fallback = "seckillFallback")
    public Order seckill(@PathVariable("orderId") String orderId, @PathVariable(value = "userId", required = false) String userId) {
        Order order = orderService.createOrder(orderId, userId);
        order.setId("秒杀");
        return order;
    }

    // 秒杀的兜底回调fallback
    // 只要违背了规则，就走这个兜底。
    public Order seckillFallback(String orderId, String userId, Throwable e) {
        System.out.println("seckillFallback...");
        // 自己模拟的数据
        Order order = new Order();
        order.setId("秒杀");
        order.setTotalAmount(new BigDecimal(0));
        order.setNickName("异常信息描述：" + e.getClass());
        order.setProductList(null);
        order.setAddress("");

        return order;
    }

    @GetMapping("/read")
    public String read(){
        log.info("read database!!!");
        return "read database!!!";
    }

    @GetMapping("/write")
    public String write(){
        log.info("write database!!!");
        return "write database!!!";
    }

}
