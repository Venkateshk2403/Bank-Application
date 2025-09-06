package com.bankapp.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class Transaction {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String type; // DEPOSIT / WITHDRAW / TRANSFER
    private Double amount;
    private LocalDateTime timestamp;

    @ManyToOne
    private User user;

    // Getters and Setters
}
