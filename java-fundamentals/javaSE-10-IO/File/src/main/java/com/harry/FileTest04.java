package com.harry;

import java.io.File;
import java.io.FileFilter;

public class FileTest04 {
    public static void main(String[] args) {
        // 创建 File 对象
        File file = new File("./java-fundamentals/javaSE-10-IO/File/src/main/java/com/harry/");
        // 获取指定目录下的文件
        File[] files = file.listFiles(new FileFilter() {
            /**
             * 执行过滤操作
             * @param pathname 遍历出来的file对象
             * @return 如果返回true，则保留获得该文件或文件夹
             */
            @Override
            public boolean accept(File pathname) {
                return pathname.isFile();
            }
        });

        // 遍历获取到的所有符合条件的文件
        for (File f : files) {
            System.out.println(f.getName());
        }
    }
}
