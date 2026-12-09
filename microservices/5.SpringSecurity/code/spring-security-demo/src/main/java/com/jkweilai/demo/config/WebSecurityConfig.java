package com.jkweilai.demo.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import java.util.Arrays;

@Configuration
// 开启细粒度的方法授权
@EnableMethodSecurity
//@EnableWebSecurity // security的开关。可以不写。因为底层会自动根据依赖进行自动配置。
public class WebSecurityConfig {

    @Bean
    public CorsConfigurationSource corsConfigurationSource() {
        CorsConfiguration config = new CorsConfiguration();

        // 允许的前端地址（协议+域名+端口）
        config.setAllowedOrigins(Arrays.asList("http://localhost:5173"));

        // 允许的HTTP请求方法（必须包含OPTIONS）
        config.setAllowedMethods(Arrays.asList("GET", "POST", "PUT", "DELETE", "OPTIONS"));

        // 允许的请求头（*表示全部允许）
        config.setAllowedHeaders(Arrays.asList("*"));

        // 允许携带凭证（Cookie等），开启时allowedOrigins不能为*
        config.setAllowCredentials(true);

        // 将配置应用到所有接口
        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", config);
        return source;
    }

    // UserDetailsService 被称为：用户信息查询器接口。
    // 不管你是基于内存认证的，还是基于数据库认证的，这个接口的实例必须在IoC容器中存在。
    // UserDetailsService接口中只有一个方法： UserDetails loadUserByUsername(String username) throws UsernameNotFoundException;
    // UserDetails 是：代表用户的详细信息。
    // loadUserByUsername()：这是核心方法，底层会自动调用这个方法，我们程序员不用管。(这个方法的作用是：根据用户名获取用户的信息)
    // InMemoryUserDetailsManager 这个对象本质上是一个用户信息管理器对象。（只不过是基于内存的，security框架自带的。）
    /*@Bean
    public UserDetailsService userDetailsService() {

        System.out.println("服务器启动阶段创建 UserDetailsService 的Bean对象，纳入IoC容器的管理。创建的是哪个对象？InMemoryUserDetailsManager");

        // 如果做的是内存认证，就需要使用security提供的类: InMemoryUserDetailsManager
        InMemoryUserDetailsManager manager = new InMemoryUserDetailsManager();

        // 创建一个用户，该用户在内存当中
        UserDetails user = User.withDefaultPasswordEncoder()  // 使用默认的密码编码器（默认的加密器）
                .username("jack") // 指定用户名
                .password("111") // 指定密码
                .roles("ADMIN", "ROLE") // 指定角色
                .build(); // 构建方法

        System.out.println("密码：" + user.getPassword());

        // 设置用户的用户名和密码等信息。
        manager.createUser(user);

        return manager;
    }*/

    // 如果要采用基于数据库的认证方式，需要将 DBUserDetailsManager 纳入IoC容器的管理。
    // 注意该方法的返回值：必须是 DBUserDetailsManager 类型对象。不能是：UserDetailsService
    // 当然，也可以采用另外一种方式，直接在 DBUserDetailsManager 类上添加 @Component注解。
    /*@Bean
    public DBUserDetailsManager userDetailsService() {
        DBUserDetailsManager manager = new DBUserDetailsManager();
        return manager;
    }*/


    // 通过以下的代码可以重新定义安全过滤器链规则。
    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {

        // 配置所有HTTP请求都需要登录才能访问
        http.authorizeHttpRequests((authorize) -> {

            // 基于Request的授权，需要在这里编写代码，并且必须在 anyRequest() 之前编写。
            // 哪个权限可以访问哪个资源（这里让 具体的权限  和  具体的资源  进行绑定）
            //authorize.requestMatchers("/user/list").hasAuthority("USER_LIST");
            //authorize.requestMatchers("/user/add").hasAuthority("USER_ADD");

            // 角色 和 资源 关联
            //authorize.requestMatchers("/user/**").hasRole("ADMIN");

            authorize.anyRequest().authenticated();
        });

        // 开启默认的表单登录页面（/login）
        //http.formLogin(Customizer.withDefaults());

        // 走自定义的登录页
        http.formLogin((formLogin) -> {

            // /login 这个请求是不需要认证的。permitAll() 方法的作用是：不需要认证即可访问。
            formLogin
                    .loginPage("/login")
                    .permitAll()
                    .failureUrl("/login?err")
                    .usernameParameter("uname")
                    .passwordParameter("pwd")
                    .successHandler(new MyAuthenticationSuccessHandler())
                    .failureHandler(new MyAuthenticationFailureHandler());

            /*formLogin.loginPage("/login");
            formLogin.permitAll();*/
        });

        // 开启HTTP Basic认证（浏览器弹窗登录）
        http.httpBasic(Customizer.withDefaults());

        // 关闭 防csrf 攻击
        // 对于前后端分离的项目：防csrf攻击的过滤器需要关闭。
        http.csrf(csrf -> csrf.disable());

        // 重新定制注销的流程
        http.logout(logout -> logout.logoutSuccessHandler(new MyLogoutSuccessHandler()));

        // 定制当用户未认证的情况下访问某个资源时，向前端响应json
        http.exceptionHandling(exception -> {
            exception.authenticationEntryPoint(new MyAuthenticationEntryPoint());
        });

        // 配置会话并发管理
        http.sessionManagement(session -> {
            // 1 表示一个账号只能在一个设备上使用
            session.maximumSessions(1).expiredSessionStrategy(new MySessionInformationExpiredStrategy());
        });

        // 启用cors配置
        http.cors(cors -> {
            cors.configurationSource(corsConfigurationSource());
        });

        // 构建并返回配置好的 SecurityFilterChain 对象
        return http.build();
    }

}
