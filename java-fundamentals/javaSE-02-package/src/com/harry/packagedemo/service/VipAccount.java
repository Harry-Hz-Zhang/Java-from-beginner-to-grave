package com.harry.packagedemo.service;

import com.harry.packagedemo.model.Account;

/**
 * 知识点 4：跨包继承时的访问权限边界。
 *
 * VipAccount 位于 com.harry.packagedemo.service 包，继承自不同包（com.harry.packagedemo.model）的 Account：
 * 1. 跨包引用必须通过 import 导入 Account。
 * 2. 作为子类，可以直接访问父类的 public 和 protected 成员（balance、getProtectedBalanceInfo）。
 * 3. 即使存在继承关系，跨包子类依然无法访问父类的缺省（package-private）和 private 成员。
 */
public class VipAccount extends Account {

    private final int vipLevel;

    public VipAccount(String owner, int vipLevel) {
        super(owner);
        this.vipLevel = vipLevel;
        // 跨包子类可以直接修改继承而来的 protected 字段
        this.balance += 500.0;
    }

    public void showPrivileges() {
        System.out.println("  [跨包子类访问] 所属包: " + VipAccount.class.getPackageName());
        System.out.println("  - 访问父类 public 字段 owner      : " + this.owner + " (VIP " + vipLevel + ")");
        System.out.println("  - 访问父类 protected 字段 balance : " + this.balance);
        System.out.println("  - 调用父类 protected 方法         : " + this.getProtectedBalanceInfo());

        // 下面两行若取消注释会编译报错：缺省权限只看“是否同包”，不看“是否继承”
        // System.out.println(this.packageNote);
        // System.out.println(this.internalAuditTag());
    }
}
