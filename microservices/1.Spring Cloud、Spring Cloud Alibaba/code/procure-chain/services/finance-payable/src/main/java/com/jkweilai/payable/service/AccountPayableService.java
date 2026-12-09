package com.jkweilai.payable.service;

import com.jkweilai.payable.entity.AccountPayable;

public interface AccountPayableService {

    /**
     * 生成应付账款记录
     * @param accountPayable 应付账款
     * @return 应付账款数据
     */
    AccountPayable generateAccountPayable(AccountPayable accountPayable);

}
