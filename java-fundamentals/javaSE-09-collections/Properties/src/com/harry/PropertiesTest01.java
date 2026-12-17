package com.harry;

import java.util.Enumeration;
import java.util.Properties;

/**
 *  Properties 又叫做「属性类」。
 *  Properties 类继承自Hashtable类，属于线程安全的类
 *      1. 属于Hashtable的子类，Map集合中的方法都可以用
 *      2. 该Properties集合中没有泛型，键值都是 String
 *      3. 它是一个可以持久化的属性集，具有和IO流技术相结合的方法。
 *      4. 经常和属性配置文件结合，存储一些配置信息
 *      5. 配置文件是什么？
 *          在java程序中，有可能一些信息是动态变化的，例如：连接数据库的信息：用户名、密码、数据库名字...
 *          这些信息是不建议写死到java程序中的，因为写到java程序中，后面修改的时候，还需要修改java源码。
 *          重新编译，重新打jar包，重新部署，重启服务器，麻烦，用户的体验也会中断。
 *          因此，建议将这些动态变化的信息，写到一个配置文件中，将来修改的话，直接修改配置文件，符合OCP原则。
 *          配置文件通常是一个普通的文本文件。
 *      6. 属性配置文件是什么？（有规范）
 *          6.1 属性配置文件的扩展名通常叫做：xx.properties
 *          6.2 属性配置文件中配置了 key=value 信息。
 *          6.3 属性配置文件中 key 和 value 之间通常使用 “=” 分隔。
 *          6.4 属性配置文件中 key 不能重复，如果重复，value会覆盖
 *      7. key - value 都不能为 null
 */
public class PropertiesTest01 {
    public static void main(String[] args) {
        Properties prop = new Properties();

        // 存储
        /**
         *     public synchronized Object setProperty(String key, String value) {
         *         return put(key, value);
         *     }
         */
        prop.setProperty("driver", "com.mysql.jdbc.Driver");
        prop.setProperty("url", "jdbc:mysql://localhost:3306/test");
        prop.setProperty("user", "root");
        prop.setProperty("password", "admin");

        /**    取出  ->   Map.get()
         *     public String getProperty(String key, String defaultValue) {
         *         String val = getProperty(key);
         *         return (val == null) ? defaultValue : val;
         *     }
         */
        String driver = prop.getProperty("driver", "123");
        String url = prop.getProperty("url", "123");
        String user = prop.getProperty("user", "123");
        String password = prop.getProperty("password", "123");

        System.out.println(driver + "  " + url + "  " + user + "  " + password);

        Enumeration<?> names = prop.propertyNames();   // 这里必须写通配符
        while (names.hasMoreElements()) {
            System.out.println(names.nextElement());
        }
    }
}
