package com.harry.packagedemo.model;

/**
 * 知识点 1：包名与物理文件夹严格一一对应。
 *
 * 本模块在 javaSE-02-package.iml 中将 src 声明为 Sources Root（IDEA 中显示为蓝色）。
 * 因此，本类位于 src/com/harry/packagedemo/model/Account.java，
 * 文件第一行的包声明必须严格为 package com.harry.packagedemo.model;。
 *
 * 本类同时提供四种访问控制权限的成员，用于配合其他包中的类演示 package 的权限边界。
 */
public class Account {

    /** private：仅本类内部可见 */
    private final String secretPin = "PIN-9527";

    /** 缺省（package-private）：仅本类与同一个包内的类可见 */
    String packageNote = "仅 com.harry.packagedemo.model 同包可见";

    /** protected：本类、同包类，以及不同包中的子类可见 */
    protected double balance = 1000.0;

    /** public：任何包中的类均可见 */
    public final String owner;

    public Account(String owner) {
        this.owner = owner;
    }

    public String getSelfSummary() {
        // 本类内部可以访问全部四种权限的成员
        return String.format(
                "Account{owner='%s', balance=%.1f, packageNote='%s', secretPin='%s'}",
                owner, balance, packageNote, secretPin
        );
    }

    /** 缺省权限方法：用于验证同包可调、子包与跨包不可调 */
    String internalAuditTag() {
        return "[包内审计标签] owner=" + owner;
    }

    /** protected 方法：用于验证同包与跨包子类可调，但跨包非子类不可调 */
    protected String getProtectedBalanceInfo() {
        return "受保护余额信息: " + balance;
    }
}
