package com.iispl.model;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.iispl.enums.AccountStatusEnums;
import com.iispl.enums.TypeOfAccount;

public class CurrentAccount extends Account {

    private String gstNumber;

    public CurrentAccount(String accountNumber,
                          BigDecimal accountBalance,
                          AccountStatusEnums accountStatus,
                          LocalDate createdDate,
                          TypeOfAccount accountType,
                          String gstNumber) {

        super(accountNumber,
              accountBalance,
              accountStatus,
              createdDate,
              accountType);

        this.gstNumber = gstNumber;
    }

    public String getGstNumber() {
        return gstNumber;
    }

    public void setGstNumber(String gstNumber) {
        this.gstNumber = gstNumber;
    }

    @Override
    public String AccountType() {
        return "Current Account";
    }
}