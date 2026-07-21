package com.iispl.model;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.iispl.enums.TransactionStatus;
import com.iispl.enums.TransactionType;

public class Transaction {

    private String transactionId;
    private BigDecimal amount;
    private LocalDate timestamp;
    private TransactionType transactionType;
    private TransactionStatus transactionStatus;

    public Transaction(String transactionId,
                       BigDecimal amount,
                       LocalDate timestamp,
                       TransactionType transactionType,
                       TransactionStatus transactionStatus) {

        this.transactionId = transactionId;
        this.amount = amount;
        this.timestamp = timestamp;
        this.transactionType = transactionType;
        this.transactionStatus = transactionStatus;
    }

    public String getTransactionId() {
        return transactionId;
    }

    public void setTransactionId(String transactionId) {
        this.transactionId = transactionId;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public LocalDate getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDate timestamp) {
        this.timestamp = timestamp;
    }

    public TransactionType getTransactionType() {
        return transactionType;
    }

    public void setTransactionType(TransactionType transactionType) {
        this.transactionType = transactionType;
    }

    public TransactionStatus getTransactionStatus() {
        return transactionStatus;
    }

    public void setTransactionStatus(TransactionStatus transactionStatus) {
        this.transactionStatus = transactionStatus;
    }
}