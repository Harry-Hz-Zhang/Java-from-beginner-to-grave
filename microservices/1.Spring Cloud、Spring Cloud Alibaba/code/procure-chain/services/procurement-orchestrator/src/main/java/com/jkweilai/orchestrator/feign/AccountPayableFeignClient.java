package com.jkweilai.orchestrator.feign;

import com.jkweilai.payable.entity.AccountPayable;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.math.BigDecimal;

@FeignClient(value = "finance-payable")
public interface AccountPayableFeignClient {

    @PostMapping("/api/payable/generate")
    AccountPayable generate(@RequestParam("orderId") Long orderId,
                                   @RequestParam("amount") BigDecimal amount);
}
