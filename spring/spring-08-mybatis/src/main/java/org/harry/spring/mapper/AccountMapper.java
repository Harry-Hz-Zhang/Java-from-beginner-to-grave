package org.harry.spring.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.harry.spring.entity.Account;

@Mapper  // 将 AccountMapper 对应的动态代理类对象，纳入 IOC 容器的管理
public interface AccountMapper {  // 这里使用的也是 JDK 的代理，创建了一个类

    /**
     * 根据账户查询信息
     * @param actNo 账号
     * @return 账户信息
     */
    Account selectByActNo(String actNo);

    /**
     * 根据账户的余额
     * @param account 账户对象
     * @return 1 表示成功，其他失败
     */
    int updateBalanceByActNo(Account account);
}
