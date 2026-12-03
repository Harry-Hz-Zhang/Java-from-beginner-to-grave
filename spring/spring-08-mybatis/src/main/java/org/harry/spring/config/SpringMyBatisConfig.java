package org.harry.spring.config;


import com.zaxxer.hikari.HikariDataSource;
import org.mybatis.spring.SqlSessionFactoryBean;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.*;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.Resource;
import org.springframework.jdbc.datasource.DataSourceTransactionManager;
import org.springframework.transaction.annotation.EnableTransactionManagement;

import javax.sql.DataSource;

@Configuration
// 包扫描
@ComponentScan("org.harry.spring")
// 开启基于注解的事务管理（让 @Transactional 生效）
@EnableTransactionManagement
// 引入外部配置文件
@PropertySource("classpath:jdbc.properties")
@PropertySource(value = "classpath:jdbc-local.properties", ignoreResourceNotFound = true)
// Mapper 扫描包
//@MapperScan(basePackages = {"org.harry.spring.mapper"})
@MapperScan("org.harry.spring.mapper")
public class SpringMyBatisConfig {

    @Bean
    public DataSource dataSource(
            @Value("${jdbc.driver}")  // 这个语法在
            String driverClassName,
            @Value("${jdbc.url}")
            String url,
            @Value("${jdbc.username}")
            String username,
            @Value("${jdbc.password}")
            String password) {
        HikariDataSource dataSource = new HikariDataSource();
        dataSource.setDriverClassName(driverClassName);
        dataSource.setJdbcUrl(url);
        dataSource.setUsername(username);
        dataSource.setPassword(password);
        return dataSource;
    }

    // 这里会自动注入
    @Bean
    public SqlSessionFactoryBean sqlSessionFactoryBean(
            @Value("${mybatis.config.location}")
            String configLocation,

            // 自动注入
            DataSource dataSource,

            @Value("${mybatis.type.aliases.package}")
            String typeAliasesPackage) {
        SqlSessionFactoryBean sqlSessionFactoryBean = new SqlSessionFactoryBean();

        Resource resource = new ClassPathResource(configLocation);  // 从哪里加载资源
        sqlSessionFactoryBean.setConfigLocation(resource);
        sqlSessionFactoryBean.setDataSource(dataSource);
        sqlSessionFactoryBean.setTypeAliasesPackage(typeAliasesPackage);

        return sqlSessionFactoryBean;
    }

    // 只是写这个还不可以，需要手动写配置开启（@EnableTransactionManagement）
    @Bean
    public DataSourceTransactionManager transactionManager(DataSource dataSource) {
        return new DataSourceTransactionManager(dataSource);
    }
}
