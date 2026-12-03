package org.harry.spring.config;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.EnableAspectJAutoProxy;

@Configuration
@ComponentScan("org.harry.spring")  // 组建扫描
@EnableAspectJAutoProxy(proxyTargetClass = false)
public class SpringConfig {

}
