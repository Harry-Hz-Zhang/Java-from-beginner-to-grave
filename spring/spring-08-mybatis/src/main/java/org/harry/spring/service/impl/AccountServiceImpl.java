package org.harry.spring.service.impl;

import org.harry.spring.entity.Account;
import org.harry.spring.mapper.AccountMapper;
import org.harry.spring.service.AccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

@Service
public class AccountServiceImpl implements AccountService {

    @Autowired
    private AccountMapper accountMapper;

    // 这个方法必须保证事务
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void transfer(String from, String to, BigDecimal amount) {
        Account fromAccount = accountMapper.selectByActNo(from);
        if  (fromAccount.getBalance().compareTo(amount) < 0) {
            throw new RuntimeException("余额不足");
        }

        Account toAccount = accountMapper.selectByActNo(to);

        fromAccount.setBalance(fromAccount.getBalance().subtract(amount));
        toAccount.setBalance(toAccount.getBalance().add(amount));

        int rows = accountMapper.updateBalanceByActNo(fromAccount);
        rows += accountMapper.updateBalanceByActNo(toAccount);

        if (rows != 2) {
            throw new RuntimeException("转账失败");
        }
    }
}
