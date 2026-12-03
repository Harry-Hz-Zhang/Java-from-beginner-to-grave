package org.harry.spring.entity;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class Account {
    private Long id;
    private String actNo;
    private BigDecimal balance;
}
