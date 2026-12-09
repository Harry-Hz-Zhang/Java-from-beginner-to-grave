package com.jkweilai.payable.controller;

import com.jkweilai.payable.entity.AccountPayable;
import com.jkweilai.payable.service.AccountPayableService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;

@RequestMapping("/api/payable")
@RestController
@RequiredArgsConstructor
public class AccountPayableController {

    private final AccountPayableService accountPayableService;

    @PostMapping("/generate")
    public AccountPayable generate(@RequestParam("orderId") Long orderId,
                                   @RequestParam("amount") BigDecimal amount) {
        AccountPayable accountPayable = new AccountPayable();
        accountPayable.setOrderId(orderId);
        accountPayable.setAmount(amount);
        return accountPayableService.generateAccountPayable(accountPayable);
    }
}
