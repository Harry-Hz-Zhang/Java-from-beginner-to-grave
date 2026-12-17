package com.harry;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

/*
    File类中其他常用的方法:
        1. boolean canRead(); 判断文件是否可读。
        2. boolean canWrite(); 判断文件是否可写。
        3. boolean delete(); 删除文件/目录
        4. File getAbsoluteFile();
        5. String getAbsolutePath(); 获取文件或者目录的绝对路径。
        6. String getName(); 获取文件名或者目录名
        7. String getParent();  获取文件/目录的父路径
        8. File getParentFile(); 换成了一个文件
        9. String getPath(); 返回此抽象路径名的绝对路径或相对路径
        10. boolean isAbsolute(); 判断该File是否代表一个绝对路径
        11. boolean renameTo(File dest); 重命名文件/目录。
        12. boolean isDirectory(); 测试此抽象路径名表示的文件是否是一个目录
        13. boolean isFile(); 测试此抽象路径名表示的文件是否是一个标准文件
        14. public boolean isHidden();	测试此抽象路径名指定的文件是否是一个隐藏文件
 */
public class FileTest02 {
    public static void main(String[] args) throws IOException {

        File f1 = new File("/Users/zhanghongze/Projects/Java-from-beginner-to-grave/java-fundamentals/javaSE-10-IO/File/src/main/java/com/harry/a.txt");
        System.out.println(f1.canRead());
        System.out.println(f1.canWrite());
        //        // 1. 取消写权限（只读）
        //        f1.setWritable(false);
        //        或者快捷方法：f1.setReadOnly();
        //        // 2. 取消读权限
        //        f1.setReadable(false);
        //        // 3. 设置可执行权限
        //        f1.setExecutable(true);
        //        // 4. 恢复读写权限
        //        f1.setReadable(true);
        //        f1.setWritable(true);

        System.out.println();
        // 在IDEA的java project当中，默认的当前路径是哪里?
        // 是 project 的根
        File f2 = new File("/Users/zhanghongze/Projects/Java-from-beginner-to-grave/java-fundamentals/javaSE-10-IO/File/src/main/java/com/harry/log");
        if (!f2.exists()) {
            f2.createNewFile(); // /Users/zhanghongze/Projects/Java-from-beginner-to-grave/log
        }
        System.out.println("f2: " + f2.getAbsoluteFile());
        System.out.println("f2: " + f2.getAbsolutePath());
        System.out.println("f2: " + f2.getPath());  // -> 获取「构造方法里面出入的路径参数」

        System.out.println();
        File f3 = new File("/Users/zhanghongze/Projects/Java-from-beginner-to-grave/java-fundamentals/javaSE-10-IO/File/src/main/java/com/harry/abcd.txt");
        System.out.println("f3: " + f3.getPath());
        System.out.println("f3 路径是一个绝对路径吗？" + f3.isAbsolute());

        System.out.println();
        File f4 = new File("a/b/c");
        System.out.println("f4: " + f4.getPath());
        System.out.println("f4: " + f4.getAbsoluteFile());
        System.out.println("f4: " + f4.getAbsolutePath());
        System.out.println("f4 路径是一个绝对路径吗？" + f4.isAbsolute());

        System.out.println();
        File file = new File("/Users/zhanghongze/Projects/Java-from-beginner-to-grave/java-fundamentals/javaSE-10-IO/File/src/main/java/com/harry/abc.txt");
        if(!file.exists()) file.createNewFile();
        System.out.println(file.getName());  // 获取文件的名字是目录的名字
        System.out.println(file.getParent());  // 获取文件 / 目录的父路径
        System.out.println(file.getParentFile());  // 获取文件 / 目录的父路径
        System.out.println(file.length());   // 返回由此抽象路径名表示的文件的长度
        System.out.println(file.lastModified());  // 返回此抽象路径名表示的文件最后一次被修改的时间

        long res = file.lastModified();
        Date date = new Date(res);
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        System.out.println(sdf.format(date));
    }
}
