package com.insurance.service;

import com.insurance.dao.*;
import java.util.Scanner;

public class InsuranceService {

    CustomerDAO customerDAO = new CustomerDAO();
    PolicyDAO policyDAO = new PolicyDAO();
    ClaimDAO claimDAO = new ClaimDAO();
    Scanner sc = new Scanner(System.in);

    public void menu() {
        while (true) {
            System.out.println("\n--- Insurance System ---");
            System.out.println("1. Add Customer");
            System.out.println("2. View Customers");
            System.out.println("3. Add Policy");
            System.out.println("4. View Policies");
            System.out.println("5. Add Claim");
            System.out.println("6. View Claims");
            System.out.println("7. Exit");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Name: ");
                    String name = sc.next();
                    System.out.print("Email: ");
                    String email = sc.next();
                    System.out.print("Phone: ");
                    String phone = sc.next();
                    customerDAO.addCustomer(name, email, phone);
                    break;

                case 2:
                    customerDAO.viewCustomers();
                    break;

                case 3:
                    System.out.print("Policy Name: ");
                    String pname = sc.next();
                    System.out.print("Premium: ");
                    double premium = sc.nextDouble();
                    System.out.print("Duration: ");
                    int duration = sc.nextInt();
                    policyDAO.addPolicy(pname, premium, duration);
                    break;

                case 4:
                    policyDAO.viewPolicies();
                    break;

                case 5:
                    System.out.print("Customer ID: ");
                    int cid = sc.nextInt();
                    System.out.print("Policy ID: ");
                    int pid = sc.nextInt();
                    System.out.print("Claim Amount: ");
                    double amt = sc.nextDouble();
                    claimDAO.addClaim(cid, pid, amt);
                    break;

                case 6:
                    claimDAO.viewClaims();
                    break;

                case 7:
                    System.exit(0);
            }
        }
    }
}