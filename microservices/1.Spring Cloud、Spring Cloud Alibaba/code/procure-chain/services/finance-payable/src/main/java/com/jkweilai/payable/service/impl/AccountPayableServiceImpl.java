package com.jkweilai.payable.service.impl;

import com.jkweilai.payable.entity.AccountPayable;
import com.jkweilai.payable.mapper.AccountPayableMapper;
import com.jkweilai.payable.service.AccountPayableService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@RequiredArgsConstructor
@Service
public class AccountPayableServiceImpl implements AccountPayableService {

    private final AccountPayableMapper accountPayableMapper;

    @Transactional
    @Override
    public AccountPayable generateAccountPayable(AccountPayable accountPayable) {
        // 将账单的状态设置为 未支付
        accountPayable.setStatus("UNPAID");
        // 创建时间
        accountPayable.setCreateTime(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss").format(LocalDateTime.now()));
        // 保存账单
        int rows = accountPayableMapper.insert(accountPayable);

        // 模拟异常
        //int i = 10 / 0;

        return rows == 1 ? accountPayable : null;
    }
}