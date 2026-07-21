package com.iispl.model;

import java.util.ArrayList;
import java.util.List;

public class CustomerAccount {

    private String customerId;

    private List<Account> accounts = new ArrayList<>();

    public CustomerAccount(String customerId) {
        this.customerId = customerId;
    }

    public String getCustomerId() {
        return customerId;
    }

    public void setCustomerId(String customerId) {
        this.customerId = customerId;
    }

    public List<Account> getAccounts() {
        return accounts;
    }

    public void addAccount(Account account) {
        accounts.add(account);
    }
}