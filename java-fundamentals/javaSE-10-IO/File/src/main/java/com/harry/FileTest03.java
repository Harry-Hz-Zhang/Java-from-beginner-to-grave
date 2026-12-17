package com.harry;

import java.io.File;
import java.io.FilenameFilter;
import java.io.IOException;

/*
    File类中其他常用的方法:
        1. String[] list(); 遍历目录中的文件和文件夹名字。
        2. File[] listFiles(); 遍历目录中的文件和文件夹对象。
 */
public class FileTest03 {
    public static void main(String[] args) throws IOException {
        // list方法，遍历文件和文件夹
        File file = new File(".");  // 当前的项目根目录
        // /Users/zhanghongze/Projects/Java-from-beginner-to-grave  换算成绝对路径的话
        String[] list = file.list();
        if (list != null) {
            for (String path : list) {
                System.out.println(path);
            }
        }

        File[] l = file.listFiles(new FilenameFilter() {
            /**
             * 执行过滤操作
             * @param dir 指的是需要遍历的file对象
             * @param name 遍历出来的文件夹或文件名称
             * @return 如果返回true，则保留获得该文件或文件夹
             */
            @Override
            public boolean accept(File dir, String name) {
                return name.endsWith(".java");
            }
        });
        // 遍历获取到的所有符合条件的文件
        System.out.println("所有 java 格式的文件");
        if (l != null) {
            for(File f : l) System.out.println(f.getName());
        } else {
            System.out.println("  没有");
        }

        // listFiles方法，遍历目录中的文件
        System.out.println("全部的文件：");
        File[] files = file.listFiles();
        if (files != null) {
            for (File f : files) {
                System.out.println(f);
            }
        }
    }
}
