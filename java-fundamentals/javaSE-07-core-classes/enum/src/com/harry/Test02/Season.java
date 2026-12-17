package com.harry.Test02;

/*
    枚举的高级特性：
        1. 当枚举值定义之后，枚举值后面要写其他代码，那么枚举值必须以 ";" 结尾。
        2. 枚举值在定义的时候必须写在类体的最开始位置。
        3. 每一个枚举值都是一个对象。
        4. 枚举类型中的所有构造方式都是 private，所以不允许外部 new枚举值
*/
//public enum Season {
//    // 这里其实每一个枚举值都调用了无参数的构造方法。
//    SPRING, SUMMER, AUTUMN, WINTER;
//
//    // 这是普通属性
//    private String name;
//    private String desc;
//}

public enum Season {
    // 这里其实每一个枚举值都调用了有参数的构造方法。
    SPRING("春季", "春意盎然"),
    SUMMER("夏季", "夏日炎炎"),
    AUTUMN("秋季", "秋高气爽"),
    WINTER("冬季", "白雪皑皑");

    // 这是普通属性
    private String name;
    private String desc;

    // 构造方法
    Season(String name, String desc) {
        this.name = name;
        this.desc = desc;
    }

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getDesc() {
        return desc;
    }
    public void setDesc(String desc) {
        this.desc = desc;
    }

    @Override
    public String toString() {
        return "Season{" +
                "desc='" + desc + '\'' +
                ", name='" + name + '\'' +
                '}';
    }
}
