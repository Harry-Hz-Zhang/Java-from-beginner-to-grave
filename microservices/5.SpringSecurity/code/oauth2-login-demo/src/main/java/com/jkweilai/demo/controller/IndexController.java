package com.jkweilai.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * 1. / 这个资源我没有放行，也是受保护的资源，项目中有 spring security依赖，因此最开始访问 http://localhost:8080/ 的时候，
 * spring security发现你没有登录，由于项目中引入了 OAuth2 Client，因此会自动重定向到github授权页面（通过授权端点URL进行重定向的）
 *
 * 2. 用户在授权页面进行授权。授权成功之后，授权服务器会通过回调URL，给客户应用传递授权码。
 *
 * 3. 现在已经完成授权了，或者说认证成功了，那么我们的 IndexController 中的 index方法就可以继续被访问了。
 * 这个方法上有两个参数：OAuth2AuthorizedClient、OAuth2User，添加上对应了注解，那么这些认证信息就会自动被注入到对应的变量上。
 */
@Controller
public class IndexController {

    /*@GetMapping("/")
    public String index(Model model,
                        @RegisteredOAuth2AuthorizedClient
                        OAuth2AuthorizedClient authorizedClient,
                        @AuthenticationPrincipal
                            OAuth2User oauth2User) {
        model.addAttribute("userName", oauth2User.getName());
        model.addAttribute("clientName", authorizedClient.getClientRegistration().getClientName());
        model.addAttribute("userAttributes", oauth2User.getAttributes());
        return "index";
    }*/

    // 不需要保护的资源
    @GetMapping("/")
    public String index() {
        return "index";
    }
}

// Spring Security + OAuth2 （前后端分离）
/*@RestController
public class IndexController {

    @GetMapping("/")
    public Map<String, Object> index(@RegisteredOAuth2AuthorizedClient OAuth2AuthorizedClient authorizedClient, @AuthenticationPrincipal OAuth2User oauth2User) {
        Map<String, Object> map = new HashMap<>();
        map.put("userName", oauth2User.getName());
        map.put("clientName", authorizedClient.getClientRegistration().getClientName());
        map.put("userAttributes", oauth2User.getAttributes());
        return map;
    }
}*/
