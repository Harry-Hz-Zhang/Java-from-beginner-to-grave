package com.jkweilai.order.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestParam;

// 调用第三方的API时，即使不知道服务的名字，也需要指定一个服务名字，不能空缺。
// 调用第三方的API时，没有服务的名字，可以使用url属性指定直连的URL。
@FeignClient(name = "weather", url = "https://km7aaq2d4k.re.qweatherapi.com")
public interface WeatherFeignClient {

    // /v7/weather/now 是获取实时天气的一个web接口。这个web接口地址将来会和 @FeignClient 注解中的直连 url 拼接为最终的URL。
    // 通过 location 参数来指定获取天气的地点。
    // 用 @RequestHeader("X-QW-Api-Key") 来指定请求头。
    @GetMapping("/v7/weather/now")
    String getWeatherNow(@RequestParam("location") String location, @RequestHeader("X-QW-Api-Key") String apiKey);

    // 也可以继续编写其他方法，来调用其他的web接口。
    // 一个方法对应一个web接口：/v7/weather/{hours}

}
