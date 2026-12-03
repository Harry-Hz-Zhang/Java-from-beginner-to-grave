package org.harry.spring.service;

import org.harry.spring.entity.Account;

import java.math.BigDecimal;

public interface AccountService {

    /**
     * 转账的方式
     * @param from
     * @param to
     * @param amount
     */
    void transfer(String from, String to, BigDecimal amount);
}
