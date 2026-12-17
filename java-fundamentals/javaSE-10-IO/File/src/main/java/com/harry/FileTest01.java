package com.harry;

// 关于计算机中的标准正斜杠，反斜杠的规定 -> 从左向右看，上坡为正/  下坡为反\

import java.io.File;
import java.io.IOException;

/**
 *  实例化一个File对象就可以表示某个“文件”或“目录”
 *
 *     1. jdk当中提供了一套可以读和写文件的类库。都在 java.io 包下。
 *     2. 关于 java.io.File的理解
 *         2.1 File 它本身不是流对象。因为它是直接继承的 Object。通过它不能完成文件的读和写。
 *         2.2 File 代表：一个目录或一个文件的路径名的抽象表示形式。
 *             File代表硬盘上的一个文件或者一个目录。
 *
 *     3. 关于File类中常用的方法
 *         3.1 必须掌握的构造方法: File(String pathname)
 *         3.2 判断文件/目录是否存在: file.exists()
 *         3.3 以目录形式新建: file.mkdir();
 *         3.4 以文件形式新建: file.createNewFile();
 *         3.5 以多重目录形式新建: file.mkdirs();
 */

public class FileTest01 {
    public static void main(String[] args) throws IOException {
        // 创建File对象
        File f1 = new File("/Users/zhanghongze/Projects/Java-from-beginner-to-grave/java-fundamentals/javaSE-10-IO/File/src/main/java/com/harry");
        // 这里的 f1 表示的是一个目录
        System.out.println("f1 是一个 Directory 吗？" + f1.isDirectory());

        File f2 = new File("/Users/zhanghongze/Projects/Java-from-beginner-to-grave/java-fundamentals/javaSE-10-IO/File/src/main/java/com/harry/FileTest01.java");
        // 这里的 f2 表示的是一个文件
        System.out.println("f2 是一个 File 吗？" + f2.isFile());

        File f3 = new File("/Users/zhanghongze/Projects/Java-from-beginner-to-grave/java-fundamentals/javaSE-10-IO/File/src/main/java/com/harry/a.txt");
        System.out.println(f3.exists());
        // 判断一下 f3 这个文件/目录是否存在

        // 如果不存在则用文件的形式新建 -> createNewFile()
        if (!f3.exists()) {
            try {
                System.out.println(f3.createNewFile());
            } catch (IOException e) {
                e.printStackTrace();
            }
        }

        // 如果不存在则用目录的形式新建 -> mkdir()
        File f4 = new File("/Users/zhanghongze/Projects/Java-from-beginner-to-grave/java-fundamentals/javaSE-10-IO/File/src/main/java/com/harry/TEST");
        if (!f4.exists()) System.out.println(f4.mkdir());

        // 如果不存在则用多层目录的形式新建 -> mkdirs()
        File f5 = new File("/Users/zhanghongze/Projects/Java-from-beginner-to-grave/java-fundamentals/javaSE-10-IO/File/src/main/java/com/harry/TEST/a/b/c/d/");
        if (!f5.exists()) System.out.println(f5.mkdirs());
    }
}
