package com.harry.packagedemo.model.sub;

import com.harry.packagedemo.model.Account;

/**
 * 知识点 3：父文件夹与子文件夹属于完全独立的两个包，不存在上下级继承关系。
 *
 * 虽然硬盘目录 model/sub/ 位于 model/ 文件夹内部，但在 Java 编译器眼中，
 * com.harry.packagedemo.model.sub 与 com.harry.packagedemo.model 互不相干：
 * 1. 使用 Account 必须显式 import com.harry.packagedemo.model.Account;
 * 2. 只能访问 Account 的 public 成员；
 * 3. 不能访问 Account 的缺省（package-private）和 protected 成员（因为既不同包也不是子类）。
 */
public class SubPackageTester {

    public static void inspect(Account account) {
        System.out.println("  [子包访问] 所属包: " + SubPackageTester.class.getPackageName());
        System.out.println("  - 与 Account 是否同包             : "
                + SubPackageTester.class.getPackageName().equals(Account.class.getPackageName()));
        System.out.println("  - 访问 public 字段 owner          : " + account.owner);
        System.out.println("  - 调用 public 方法 getSelfSummary : " + account.getSelfSummary());

        // 下面三行若取消注释均会编译报错，证明“物理子文件夹 != 同包”：
        // System.out.println(account.packageNote);          // 编译错误：packageNote 在 Account 中不是公共的
        // System.out.println(account.internalAuditTag());   // 编译错误：internalAuditTag() 在 Account 中不是公共的
        // System.out.println(account.balance);              // 编译错误：balance 在 Account 中是 protected 访问控制
    }
}
