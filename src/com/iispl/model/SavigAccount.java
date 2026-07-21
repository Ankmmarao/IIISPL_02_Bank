package com.iispl.model;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.iispl.enums.AccountStatusEnums;
import com.iispl.enums.TypeOfAccount;

public class SavigAccount extends Account {

    private String roi;

    public SavigAccount(String accountNumber,
                         BigDecimal accountBalance,
                         AccountStatusEnums accountStatus,
                         LocalDate createdDate,
                         TypeOfAccount accountType,
                         String roi) {

        super(accountNumber,
              accountBalance,
              accountStatus,
              createdDate,
              accountType);

        this.roi = roi;
    }

    public String getRoi() {
        return roi;
    }

    public void setRoi(String roi) {
        this.roi = roi;
    }

    @Override
    public String AccountType() {
        return "Saving Account";
    }
}