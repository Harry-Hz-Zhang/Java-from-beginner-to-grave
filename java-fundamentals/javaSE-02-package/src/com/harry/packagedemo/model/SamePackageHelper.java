package com.harry.packagedemo.model;

/**
 * 知识点 2：同文件夹 + 相同的 package 声明 = 同一个包。
 *
 * 1. 本类与 Account 同处于 com.harry.packagedemo.model 包中，因此无需 import Account。
 * 2. 同包类可以直接访问 Account 的 public、protected 和缺省（package-private）成员。
 * 3. 即使是同包类，依然无法访问 Account 的 private 成员。
 */
public class SamePackageHelper {

    public static void inspect(Account account) {
        System.out.println("  [同包访问] 所属包: " + SamePackageHelper.class.getPackageName());
        System.out.println("  - 访问 public 字段 owner          : " + account.owner);
        System.out.println("  - 访问 protected 字段 balance     : " + account.balance);
        System.out.println("  - 访问缺省字段 packageNote        : " + account.packageNote);
        System.out.println("  - 调用缺省方法 internalAuditTag() : " + account.internalAuditTag());
        System.out.println("  - 调用 protected 方法             : " + account.getProtectedBalanceInfo());

        // 下面这行若取消注释会编译报错：secretPin 在 Account 中是 private 访问控制
        // System.out.println(account.secretPin);
    }
}
