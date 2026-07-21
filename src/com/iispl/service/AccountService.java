package com.iispl.service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.UUID;

import com.iispl.enums.AccountStatusEnums;
import com.iispl.enums.TransactionStatus;
import com.iispl.enums.TransactionType;
import com.iispl.enums.TypeOfAccount;
import com.iispl.model.Account;
import com.iispl.model.CurrentAccount;
import com.iispl.model.CustomerAccount;
import com.iispl.model.SavigAccount;
import com.iispl.model.Transaction;

public class AccountService {

    static Scanner input = new Scanner(System.in);
    /*
     * LIST OF THE CUSTOMER ACCOUNT DETAILS CUSTOMERLIST
     */

    static List<CustomerAccount> customerList = new ArrayList<>();
    /*
     * LIST OF ACCOUNTS DATA SSTORE IN ACCOUNTLIST
     */
    static List<Account> accountList = new ArrayList<>();
    
    
   
    

    //==================== FIND CUSTOMER ====================

    public static CustomerAccount findCustomerById(String customerId) {

        for (CustomerAccount customer : customerList) {

            if (customer.getCustomerId().equals(customerId)) {
                return customer;
            }
        }

        return null;
    }

    //==================== FIND ACCOUNT ====================

    public static Account findAccountByNumber(String accountNumber) {

        for (Account account : accountList) {

            if (account.getAccountNumber().equals(accountNumber)) {
                return account;
            }
        }

        return null;
    }
    //==================== FIND TRANSACTION ID ====================
    
    public static Transaction findTransactionById(String transactionId) {

        for (Account account : accountList) {

            for (Transaction transaction : account.getTransactions()) {

                if (transaction.getTransactionId().equals(transactionId)) {
                    return transaction;
                }
            }
        }

        return null;
    }
    

    //==================== CREATE ACCOUNT ====================

    public static void createAccount() {

        System.out.print("Enter Customer ID : ");
        String customerId = input.next();

        CustomerAccount customer = findCustomerById(customerId);

        if (customer == null) {

            customer = new CustomerAccount(customerId);
            customerList.add(customer);
        }

        System.out.print("Enter Account Number : ");
        String accountNumber = input.next();

        if (findAccountByNumber(accountNumber) != null) {

            System.out.println("Account Already Exists.");
            return;
        }

        System.out.print("Enter Initial Deposit : ");
        BigDecimal amount = input.nextBigDecimal();

        System.out.println("\nChoose Account Type");
        System.out.println("1. Saving Account");
        System.out.println("2. Current Account");
        System.out.print("Enter Choice : ");

        int choice = input.nextInt();

        Account account = null;

        switch (choice) {

        case 1:

            System.out.print("Enter ROI : ");
            String roi = input.next();

            account = new SavigAccount(
                    accountNumber,
                    amount,
                    AccountStatusEnums.ACTIVE,
                    LocalDate.now(),
                    TypeOfAccount.SAVING,
                    roi);

            break;

        case 2:

            System.out.print("Enter GST Number : ");
            String gst = input.next();

            account = new CurrentAccount(
                    accountNumber,
                    amount,
                    AccountStatusEnums.ACTIVE,
                    LocalDate.now(),
                    TypeOfAccount.CURRENT,
                    gst);

            break;

        default:

            System.out.println("Invalid Account Type.");
            return;
        }

        Transaction transaction = new Transaction(

                UUID.randomUUID().toString(),
                amount,
                LocalDate.now(),
                TransactionType.CREDITED,
                TransactionStatus.COMPLETED);

        account.addTransaction(transaction);

        customer.addAccount(account);

        accountList.add(account);

        System.out.println("\n==================================");
        System.out.println("Account Created Successfully");
        System.out.println("Customer ID : " + customerId);
        System.out.println("Account No  : " + accountNumber);
        System.out.println("Balance     : " + amount);
        System.out.println("==================================");
    }
    public static void ViewTransactionByID() {

        System.out.print("Enter Transaction ID : ");
        String tid = input.next();

        Transaction transaction = findTransactionById(tid);

        if (transaction == null) {
            System.out.println("Transaction ID Not Found.");
            return;
        }

        System.out.println("\n================ TRANSACTION DETAILS ================");

        System.out.printf("%-15s %-12s %-15s %-25s %-15s%n",
                "Transaction ID",
                "Amount",
                "Type",
                "Date",
                "Status");

        System.out.println("--------------------------------------------------------------------------");

        System.out.printf("%-15s %-12.2f %-15s %-25s %-15s%n",
                transaction.getTransactionId(),
                transaction.getAmount(),
                transaction.getTransactionType(),
                transaction.getTimestamp(),
                transaction.getTransactionStatus());
    }

    //==================== VIEW MY ACCOUNT DETAILS USING THE ACCOUNT NUMBER====================
    public static void ViewMyAccounts() {

        System.out.print("Enter Account Number: ");
        String acn = input.next();

        boolean found = false;

        System.out.println("\n================ ACCOUNT DETAILS ================");

        System.out.printf("%-15s %-15s %-15s %-12s %-20s %-15s%n",
                "Customer ID",
                "Account No",
                "Balance",
                "Status",
                "Created Date",
                "Type");

        System.out.println("-----------------------------------------------------------------------------------------------");

        for (CustomerAccount customer : customerList) {

            for (Account acc : customer.getAccounts()) {

                if (acc.getAccountNumber().equals(acn)) {

                    System.out.printf("%-15s %-15s %-15.2f %-12s %-20s %-15s%n",
                            customer.getCustomerId(),
                            acc.getAccountNumber(),
                            acc.getAccountBalance(),
                            acc.getAccountStatus(),
                            acc.getCreatedDate(),
                            acc.getAccountType());

                    found = true;
                    break;
                }
            }

            if (found) {
                break;
            }
        }

        if (!found) {
            System.out.println("Account Number Not Found.");
        }
    }
    //====================VIEW SPECIFIC ACCOUNT DETAILS BY CUSTOMER ID ====================
    public static void viewMyAccount() {

        System.out.print("Enter Customer ID : ");
        String customerId = input.next();

        CustomerAccount customer = findCustomerById(customerId);

        if (customer == null) {

            System.out.println("Customer Not Found.");
            return;
        }

        if (customer.getAccounts().isEmpty()) {

            System.out.println("No Accounts Found.");
            return;
        }

        System.out.println("\n================ ACCOUNT DETAILS ================");

        System.out.printf("%-15s %-12s %-15s %-12s %-15s%n",
                "Account No",
                "Type",
                "Balance",
                "Status",
                "Created Date");

        System.out.println("--------------------------------------------------------------------------");

        for (Account account : customer.getAccounts()) {

            System.out.printf("%-15s %-12s %-15s %-12s %-15s%n",
                    account.getAccountNumber(),
                    account.getAccountType(),
                    account.getAccountBalance(),
                    account.getAccountStatus(),
                    account.getCreatedDate());

            if (account instanceof SavigAccount) {

                SavigAccount sa = (SavigAccount) account;
                System.out.println("ROI        : " + sa.getRoi());
            }

            if (account instanceof CurrentAccount) {

                CurrentAccount ca = (CurrentAccount) account;
                System.out.println("GST Number : " + ca.getGstNumber());
            }

            System.out.println("--------------------------------------------------------------------------");
        }
    }

//==================== ACCESS THE ACCOUNT DETAILS USING THE CUSTOMERID ====================
    
    public static void AccessAccountUsingCustomerID() {

        System.out.print("Enter the Customer ID: ");
        String id = input.next();

        CustomerAccount customer = findCustomerById(id);

        if (customer == null) {
            System.out.println("Customer ID not found.");
            return;
        }

        System.out.println("\n================ ACCOUNT DETAILS ================");

        System.out.printf("%-15s %-15s %-15s %-15s%n",
                "Customer ID",
                "Account No",
                "Account Type",
                "Account Status");

        System.out.println("--------------------------------------------------------------");

        for (Account acc : customer.getAccounts()) {

            System.out.printf("%-15s %-15s %-15s %-15s%n",
                    customer.getCustomerId(),
                    acc.getAccountNumber(),
                    acc.getAccountType(),
                    acc.getAccountStatus());
        }
    }
    //==================== DEPOSITE OF THE ACCOUNT ====================
public static void depositAmount() {

  System.out.print("Enter Account Number : ");
  String accountNumber = input.next();

  Account account = findAccountByNumber(accountNumber);

  if (account == null) {

      System.out.println("Account Not Found.");
      return;
  }

  if (account.getAccountStatus() == AccountStatusEnums.INACTIVE) {

      System.out.println("Account is Inactive.");
      return;
  }

  System.out.print("Enter Deposit Amount : ");
  BigDecimal amount = input.nextBigDecimal();

  if (amount.compareTo(BigDecimal.ZERO) <= 0) {

      System.out.println("Invalid Amount.");
      return;
  }

  account.setAccountBalance(
          account.getAccountBalance().add(amount));

  Transaction transaction = new Transaction(
          UUID.randomUUID().toString(),
          amount,
          LocalDate.now(),
          TransactionType.DEPOSIT,
          TransactionStatus.COMPLETED);

  account.addTransaction(transaction);

  System.out.println("\nAmount Deposited Successfully.");
  System.out.println("Available Balance : " + account.getAccountBalance());
}

//==================== WITHDRAW AMOUNT ====================

public static void withdrawAmount() {

  System.out.print("Enter Account Number : ");
  String accountNumber = input.next();

  Account account = findAccountByNumber(accountNumber);

  if (account == null) {

      System.out.println("Account Not Found.");
      return;
  }

  if (account.getAccountStatus() == AccountStatusEnums.INACTIVE) {

      account.addTransaction(
              new Transaction(
                      UUID.randomUUID().toString(),
                      BigDecimal.ZERO,
                      LocalDate.now(),
                      TransactionType.WITHDRAWAL,
                      TransactionStatus.FAILED));

      System.out.println("Account is Inactive.");
      return;
  }

  System.out.print("Enter Withdrawal Amount : ");
  BigDecimal amount = input.nextBigDecimal();

  if (amount.compareTo(BigDecimal.ZERO) <= 0) {

      System.out.println("Invalid Amount.");
      return;
  }

  if (account.getAccountBalance().compareTo(amount) < 0) {

      account.addTransaction(
              new Transaction(
                      UUID.randomUUID().toString(),
                      amount,
                      LocalDate.now(),
                      TransactionType.WITHDRAWAL,
                      TransactionStatus.FAILED));

      System.out.println("Insufficient Balance.");
      return;
  }

  BigDecimal minimumBalance = new BigDecimal("1000");

  if (account.getAccountBalance()
          .subtract(amount)
          .compareTo(minimumBalance) < 0) {

      account.addTransaction(
              new Transaction(
                      UUID.randomUUID().toString(),
                      amount,
                      LocalDate.now(),
                      TransactionType.WITHDRAWAL,
                      TransactionStatus.FAILED));

      System.out.println("Minimum Balance of ₹1000 must be maintained.");
      return;
  }

  account.setAccountBalance(
          account.getAccountBalance().subtract(amount));

  account.addTransaction(
          new Transaction(
                  UUID.randomUUID().toString(),
                  amount,
                  LocalDate.now(),
                  TransactionType.WITHDRAWAL,
                  TransactionStatus.COMPLETED));

  System.out.println("\nWithdrawal Successful.");
  System.out.println("Remaining Balance : " + account.getAccountBalance());
}

//==================== VIEW TRANSACTIONS ====================

public static void viewTransactions() {

  System.out.print("Enter Account Number : ");
  String accountNumber = input.next();

  Account account = findAccountByNumber(accountNumber);

  if (account == null) {

      System.out.println("Account Not Found.");
      return;
  }

  if (account.getTransactions().isEmpty()) {
	  
	  

      System.out.println("No Transactions Found.");
      return;
  }

  System.out.println("\n================ TRANSACTION HISTORY ================");

  System.out.printf("%-38s %-12s %-15s %-12s %-12s%n",
          "Transaction ID",
          "Date",
          "Type",
          "Amount",
          "Status");

  System.out.println("-----------------------------------------------------------------------------------------------");

  for (Transaction transaction : account.getTransactions()) {

      System.out.printf("%-38s %-12s %-15s %-12s %-12s%n",
              transaction.getTransactionId(),
              transaction.getTimestamp(),
              transaction.getTransactionType(),
              transaction.getAmount(),
              transaction.getTransactionStatus());
  }

  System.out.println("-----------------------------------------------------------------------------------------------");
}

//==================== EMI TRANSACTION ====================

public static void createEMITransaction() {

  System.out.print("Enter Account Number : ");
  String accountNumber = input.next();

  Account account = findAccountByNumber(accountNumber);

  if (account == null) {

      System.out.println("Account Not Found.");
      return;
  }

  if (account.getAccountStatus() == AccountStatusEnums.INACTIVE) {

      account.addTransaction(
              new Transaction(
                      UUID.randomUUID().toString(),
                      BigDecimal.ZERO,
                      LocalDate.now(),
                      TransactionType.EMI,
                      TransactionStatus.FAILED));

      System.out.println("Account is Inactive.");
      return;
  }

  System.out.print("Enter EMI Amount : ");
  BigDecimal emiAmount = input.nextBigDecimal();

  if (account.getAccountBalance().compareTo(emiAmount) < 0) {

      account.addTransaction(
              new Transaction(
                      UUID.randomUUID().toString(),
                      emiAmount,
                      LocalDate.now(),
                      TransactionType.EMI,
                      TransactionStatus.FAILED));

      System.out.println("Insufficient Balance. EMI Deduction Failed.");
      return;
  }

  account.setAccountBalance(
          account.getAccountBalance().subtract(emiAmount));

  account.addTransaction(
          new Transaction(
                  UUID.randomUUID().toString(),
                  emiAmount,
                  LocalDate.now(),
                  TransactionType.EMI,
                  TransactionStatus.COMPLETED));

  System.out.println("\nEMI Deducted Successfully.");
  System.out.println("Remaining Balance : " + account.getAccountBalance());
}

//==================== ACTIVATE ACCOUNT ====================

public static void activateAccount() {

  System.out.print("Enter Account Number : ");
  String accountNumber = input.next();

  Account account = findAccountByNumber(accountNumber);

  if (account == null) {

      System.out.println("Account Not Found.");
      return;
  }

  account.setAccountStatus(AccountStatusEnums.ACTIVE);

  System.out.println("--------------------------------");
  System.out.println("Account Activated Successfully");
  System.out.println("Account Number : " + account.getAccountNumber());
  System.out.println("--------------------------------");
}

//==================== DEACTIVATE ACCOUNT ====================

public static void deactivateAccount() {

  System.out.print("Enter Account Number : ");
  String accountNumber = input.next();

  Account account = findAccountByNumber(accountNumber);

  if (account == null) {

      System.out.println("Account Not Found.");
      return;
  }

  account.setAccountStatus(AccountStatusEnums.INACTIVE);

  System.out.println("--------------------------------");
  System.out.println("Account Deactivated Successfully");
  System.out.println("Account Number : " + account.getAccountNumber());
  System.out.println("--------------------------------");
}
//==================== DISPLAY ALL ACCOUNTS ====================

public static void displayAllAccounts() {

  if (customerList.isEmpty()) {
      System.out.println("No Customer Records Found.");
      return;
  }

  System.out.println("\n==================================== ALL ACCOUNT DETAILS ====================================");

  System.out.printf("%-12s %-15s %-10s %-12s %-12s %-15s %-10s %-15s%n",
          "CustomerID",
          "Account No",
          "Type",
          "Balance",
          "Status",
          "Created Date",
          "ROI",
          "GST Number");

  System.out.println("--------------------------------------------------------------------------------------------------------------");

  for (CustomerAccount customer : customerList) {
  
      for (Account account : customer.getAccounts()) {

          String roi = "-";
          String gst = "-";

          if (account instanceof SavigAccount) {
              roi = ((SavigAccount) account).getRoi();
          }

          if (account instanceof CurrentAccount) {
              gst = ((CurrentAccount) account).getGstNumber();
          }

          System.out.printf("%-12s %-15s %-10s %-12s %-12s %-15s %-10s %-15s%n",
                  customer.getCustomerId(),
                  account.getAccountNumber(),
                  account.getAccountType(),
                  account.getAccountBalance(),
                  account.getAccountStatus(),
                  account.getCreatedDate(),
                  roi,
                  gst);
      }
  }
}



//==================== DISPLAY ALL TRANSACTIONS ====================

public static void displayAllTransactions() {

  if (customerList.isEmpty()) {
      System.out.println("No Transactions Found.");
      return;
  }

  System.out.println("\n============================================= ALL TRANSACTIONS =============================================");

  System.out.printf("%-12s %-12s %-20s %-12s %-12s %-12s %-12s %-15s %-12s%n",
          "CustomerID",
          "AccountNo",
          "TransactionID",
          "Deposit",
          "Withdrawal",
          "Credit",
          "Status",
          "Type",
          "Date");

  System.out.println("------------------------------------------------------------------------------------------------------------------------------");

  for (CustomerAccount customer : customerList) {

      for (Account account : customer.getAccounts()) {

          boolean firstTransaction = true;

          for (Transaction transaction : account.getTransactions()) {

              String deposit = "-";
              String withdrawal = "-";
              String credit = "-";

              switch (transaction.getTransactionType()) {

              case DEPOSIT:
                  deposit = transaction.getAmount().toString();
                  break;

              case WITHDRAWAL:
                  withdrawal = transaction.getAmount().toString();
                  break;

              case CREDITED:
                  credit = transaction.getAmount().toString();
                  break;

              case EMI:
                  withdrawal = transaction.getAmount().toString();
                  break;

              default:
                  break;
              }

              if (firstTransaction) {

                  System.out.printf("%-12s %-12s %-20s %-12s %-12s %-12s %-12s %-15s %-12s%n",
                          customer.getCustomerId(),
                          account.getAccountNumber(),
                          transaction.getTransactionId(),
                          deposit,
                          withdrawal,
                          credit,
                          transaction.getTransactionStatus(),
                          transaction.getTransactionType(),
                          transaction.getTimestamp());

                  firstTransaction = false;

              } else {

                  System.out.printf("%-12s %-12s %-20s %-12s %-12s %-12s %-12s %-15s %-12s%n",
                          "",
                          "",
                          transaction.getTransactionId(),
                          deposit,
                          withdrawal,
                          credit,
                          transaction.getTransactionStatus(),
                          transaction.getTransactionType(),
                          transaction.getTimestamp());
              }
          }

          System.out.println(); // Blank line between accounts
      }
  }
}
}
