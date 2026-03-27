package com.example.ewallet.demo.Entity;


import jakarta.persistence.*;
import lombok.Data;
import lombok.Getter;
import org.antlr.v4.runtime.misc.NotNull;
import org.springframework.beans.factory.annotation.Autowired;

import java.math.BigDecimal;

@Data
@Entity
public class Wallet {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(unique = true)
    private String acctNumber;


    private String upiPin;
    private String bankName;
    private BigDecimal balance;

    @ManyToOne
    @JoinColumn(name = "user_id",nullable = false)
    private User user;

}
