package com.iispl.model;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import com.iispl.enums.AccountStatusEnums;
import com.iispl.enums.TypeOfAccount;

public abstract class Account {

    private String accountNumber;
    private BigDecimal accountBalance;
    private AccountStatusEnums accountStatus;
    private LocalDate createdDate;
    private TypeOfAccount accountType;

    private List<Transaction> transactions = new ArrayList<>();

    public Account(String accountNumber,
                   BigDecimal accountBalance,
                   AccountStatusEnums accountStatus,
                   LocalDate createdDate,
                   TypeOfAccount accountType) {

        this.accountNumber = accountNumber;
        this.accountBalance = accountBalance;
        this.accountStatus = accountStatus;
        this.createdDate = createdDate;
        this.accountType = accountType;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public BigDecimal getAccountBalance() {
        return accountBalance;
    }

    public void setAccountBalance(BigDecimal accountBalance) {
        this.accountBalance = accountBalance;
    }

    public AccountStatusEnums getAccountStatus() {
        return accountStatus;
    }

    public void setAccountStatus(AccountStatusEnums accountStatus) {
        this.accountStatus = accountStatus;
    }

    public LocalDate getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(LocalDate createdDate) {
        this.createdDate = createdDate;
    }

    public TypeOfAccount getAccountType() {
        return accountType;
    }

    public void setAccountType(TypeOfAccount accountType) {
        this.accountType = accountType;
    }

    public void addTransaction(Transaction transaction) {
        transactions.add(transaction);
    }

    public List<Transaction> getTransactions() {
        return transactions;
    }

    public abstract String AccountType();
}