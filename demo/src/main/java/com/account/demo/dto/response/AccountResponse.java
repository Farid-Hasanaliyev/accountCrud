package com.account.demo.dto.response;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class AccountResponse {

    private Long id;
    private String accountNumber;
    private String ownerName;
    private String email;
    private String phoneNumber;
    private BigDecimal balance;
    private String status;
}
