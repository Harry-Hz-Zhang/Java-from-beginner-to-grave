package com.harry;

public class StringBuilderDemo {
    public static void main(String[] args) {
        stringBuilderAppend(); // 测试StringBuilder耗时
        stringBufferAppend(); // 测试StringBuffer耗时
        stringAppend(); // 测试String耗时
    }
    // 测试String耗时
    public static void stringAppend() {
        String str = "";
        long now1 = System.currentTimeMillis(); // 开始时间
        for (int i = 0; i < 1000000; i++) { // 进行1000000次字符串拼接
            str += i; // 相当于产生了10000个StringBuffer对象
        }
        long now2 = System.currentTimeMillis(); // 结束时间
        System.out.println("String耗时：" + (now2 - now1) + "ms");
    }
    // 测试StringBuffer耗时
    public static void stringBufferAppend() {
        StringBuffer sb = new StringBuffer();
        long now1 = System.currentTimeMillis(); // 开始时间
        for (int i = 0; i < 1000000; i++) { // 进行1000000次字符串拼接
            sb.append(i);
        }
        long now2 = System.currentTimeMillis();	// 结束时间
        System.out.println("StringBuffer耗时：" + (now2 - now1) + "ms");
    }
    // 测试StringBuilder耗时
    public static void stringBuilderAppend() {
        StringBuilder sb = new StringBuilder();
        long now1 = System.currentTimeMillis(); // 开始时间
        for (int i = 0; i < 1000000; i++) { // 进行1000000次字符串拼接
            sb.append(i);
        }
        long now2 = System.currentTimeMillis(); // 结束时间
        System.out.println("StringBuilder耗时：" + (now2 - now1) + "ms");
    }
}

/*
    StringBuilder耗时：15ms
    StringBuffer耗时：21ms
    String耗时：368189ms
 */

/*
    StringBuffer和StringBuilder的运行效率几乎一致，这是因为二者都是对对象本身进行操作，不会生成新的字符串对象。
    二者的区别主要是StringBuffer是线程安全的，而StringBuilder是线程不安全的，
    所以StringBuilder的运行效率略高于StringBuffer。

    String是不可变的对象，每次对String进行操作的时候，都会生成一个新的对象（StringBuilder），
    占用大量内存空间，这会对系统的性能造成影响，执行效率最低。
    所以在平时编程的过程中，如果字符串需要经常改变，应该尽量避免使用String。
 */