package com.example.ewallet.demo.DTO;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class TransactionResponse {
    private Long walletId;
    private Long userId;
    private Long merchantId;
    private String userName, merchantName, status;
    private BigDecimal amount, fees;
}
