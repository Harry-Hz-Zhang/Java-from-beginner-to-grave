package com.harry.packagedemo;

import com.harry.packagedemo.model.Account;
import com.harry.packagedemo.model.SamePackageHelper;
import com.harry.packagedemo.model.sub.SubPackageTester;
import com.harry.packagedemo.service.Date;
import com.harry.packagedemo.service.VipAccount;

/**
 * Java package 核心知识点综合演示入口。
 *
 * 终端命令行编译与运行方式（在 javaSE-02-package 目录下执行）：
 *   javac -encoding UTF-8 -sourcepath src -d out src/com/harry/packagedemo/PackageDemoMain.java
 *   java -cp out com.harry.packagedemo.PackageDemoMain
 *
 * 说明：
 * - 编译时只需传入本入口文件，javac 会根据 -sourcepath src 自动沿着包路径找到并编译所有被引用的类；
 * - 编译器会根据每个源码第一行的 package 语句，在 out 目录下自动建出对应的文件夹层级；
 * - 运行时 JVM 根据 -cp out 和全限定类名 com.harry.packagedemo.PackageDemoMain 定位字节码。
 */
public class PackageDemoMain {

    public static void main(String[] args) {
        // String 和 System 位于 java.lang 包，Java 编译器会自动导入，无需手写 import
        System.out.println("==================================================");
        System.out.println("Java Package 核心知识点演示");
        System.out.println("当前入口类全限定名: " + PackageDemoMain.class.getName());
        System.out.println("==================================================");

        Account account = new Account("Harry");

        System.out.println("\n1. 同包访问（com.harry.packagedemo.model）");
        SamePackageHelper.inspect(account);

        System.out.println("\n2. 父包与子包独立性（model vs model.sub）");
        SubPackageTester.inspect(account);

        System.out.println("\n3. 跨包子类访问（service.VipAccount extends model.Account）");
        VipAccount vipAccount = new VipAccount("Harry", 3);
        vipAccount.showPrivileges();

        System.out.println("\n4. 命名空间防冲突（同名类通过 import + 全限定类名共存）");
        // 通过 import 引入的自定义 Date（com.harry.packagedemo.service.Date）
        Date customDate = new Date(2026, 12, 3);
        // 与自定义 Date 同名时，使用全限定类名区分 JDK 标准库的 java.util.Date
        java.util.Date jdkDate = new java.util.Date(0L);
        System.out.println("  - 自定义类 " + customDate.getClass().getName() + " : " + customDate.format());
        System.out.println("  - 标准库类 " + jdkDate.getClass().getName() + " : epochMillis=" + jdkDate.getTime());

        System.out.println("\n演示完成。");
    }
}
