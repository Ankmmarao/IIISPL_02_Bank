package com.iispl.main;

import java.util.Scanner;

import com.iispl.service.AccountService;

public class BankApplicationMain {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        boolean exit = false;

        while (!exit) {

            System.out.println("\n========================================");
            System.out.println("      BANK MANAGEMENT SYSTEM");
            System.out.println("========================================");
            System.out.println("1. Customer");
            System.out.println("2. Admin");
            System.out.println("3. Exit");
            System.out.print("Enter Your Choice : ");

            int mainChoice = input.nextInt();

            switch (mainChoice) {

            case 1:

                boolean customerMenu = true;

                while (customerMenu) {

                    System.out.println("\n========== CUSTOMER MENU ==========");
                    
                    System.out.println("1. View My Account");
                    System.out.println("2. Deposit Amount");
                    System.out.println("3. Withdraw Amount");
                    System.out.println("4. View Transactions");
                    System.out.println("5. Back");
                    System.out.println("6. AccessAccount Using CustomerID");
                    System.out.println("7.View Transaction By ID");
                    System.out.println("8.view Account by AccountNumber:");
                    
                    
                    System.out.print("Enter Your Choice : ");

                    int customerChoice = input.nextInt();

                    switch (customerChoice) {

                   

                    case 1:
                        AccountService.viewMyAccount();
                        break;

                    case 2:
                        AccountService.depositAmount();
                        break;

                    case 3:
                        AccountService.withdrawAmount();
                        break;

                    case 4:
                        AccountService.viewTransactions();
                        break;

                    case 5:
                        customerMenu = false;
                        break;
                    case 6:
                    	AccountService.AccessAccountUsingCustomerID();
                    	break;
                    case 7:
                    	AccountService.ViewTransactionByID();
                    	break;
                    case 8:
                    	AccountService.ViewMyAccounts();
                    	break;

                    default:
                        System.out.println("Invalid Choice.");
                    }
                }

                break;

            case 2:

                boolean adminMenu = true;

                while (adminMenu) {

                    System.out.println("\n============= ADMIN MENU =============");
                    
                    System.out.println("1.Create Account");
                    System.out.println("2. Activate Account");
                    System.out.println("3. Deactivate Account");
                    System.out.println("4. Display All Accounts");
                    System.out.println("5. Display All Transactions");
                    System.out.println("6. EMI Deduction");
                    System.out.println("7. Back");
                    System.out.print("Enter Your Choice : ");

                    int adminChoice = input.nextInt();

                    switch (adminChoice) {
                    
                    case 1:
                    	AccountService.createAccount();
                    	break;

                    case 2:
                        AccountService.activateAccount();
                        break;

                    case 3:
                        AccountService.deactivateAccount();
                        break;

                    case 4:
                        AccountService.displayAllAccounts();
                        break;

                    case 5:
                        AccountService.displayAllTransactions();
                        break;

                    case 6:
                        AccountService.createEMITransaction();
                        break;

                    case 7:
                        adminMenu = false;
                        break;

                    default:
                        System.out.println("Invalid Choice.");
                    }
                }

                break;

            case 3:

                System.out.println("\n=================================");
                System.out.println("Thank You for Using Our Bank.");
                System.out.println("Visit Again!");
                System.out.println("=================================");

                exit = true;
                break;

            default:

                System.out.println("Invalid Choice.");
            }
        }

        input.close();
    }
}