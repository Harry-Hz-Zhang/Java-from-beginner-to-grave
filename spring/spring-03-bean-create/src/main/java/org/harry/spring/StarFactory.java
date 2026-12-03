package org.harry.spring;

public class StarFactory {

    public static Star get() {
        // 底层是我们自己 new 出来的
        return new Star();
    }
}
