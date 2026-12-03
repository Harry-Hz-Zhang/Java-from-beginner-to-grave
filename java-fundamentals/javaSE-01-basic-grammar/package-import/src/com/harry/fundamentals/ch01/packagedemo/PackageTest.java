/*
 * 1. package 包机制的作用是什么？
 *    把不同功能的类放到不同的包中，便于管理和维护。
 *    例如，dao 包放数据库访问代码，service 包放业务代码，controller 包放 Web 接口代码。
 *
 * 2. 怎样声明包？
 *    package 包名;
 *    一个源文件最多有一条包声明，写在 import 和类声明之前。
 *
 * 3. 包名的每一段都必须是合法标识符，通常使用小写字母。
 *
 * 4. 包名通常以倒序域名开头，再按需加上项目名、模块名和功能名。
 *    本例的包名是 com.harry.fundamentals.ch01.packagedemo。
 *
 * 5. 添加 package 后，怎样编译和运行？
 *    在 PackageTest.java 所在目录执行以下命令。编译时，javac 会在当前目录按包名生成目录。
 *        javac -d . *.java
 *    命令格式为 javac -d 生成路径 Java源文件路径。
 *
 *    运行格式为 java 全类名。本例执行以下命令。
 *        java com.harry.fundamentals.ch01.packagedemo.PackageTest
 *
 *    java 命令会启动 Java 虚拟机（JVM）。省略 -cp 且未设置 CLASSPATH 时，
 *    类加载器默认从当前目录下的 com 开始查找，逐层找到 PackageTest.class 并加载它。
 *    模块的源码根目录是 src。按上面的命令运行时，类路径根目录是当前目录（.）。
 *
 * 6. 本例的全类名是 com.harry.fundamentals.ch01.packagedemo.PackageTest。
 *    本例的简类名是 PackageTest。
 */
package com.harry.fundamentals.ch01.packagedemo;

public class PackageTest {
    public static void main(String[] args) {
        System.out.println("Hello World!");
    }
}
