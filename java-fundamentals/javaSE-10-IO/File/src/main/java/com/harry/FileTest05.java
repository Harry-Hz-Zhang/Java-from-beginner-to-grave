package com.harry;

import java.io.File;

public class FileTest05 {
    public static void main(String[] args) {
        dfs(new File("."));
    }
    public static void dfs(File f) {
        File[] list = f.listFiles();
        if (list != null) {
            for (File fi : list) {
                if (fi.isDirectory()) dfs(fi);
                else System.out.println(fi);
            }
        }
    }
}
