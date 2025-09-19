/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.logandregchat;

/**
 *
 * @author RC_Student_lab
 */
  import java.util.Scanner;

public class Logandregchat{
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Registration registration = new Registration();
        login login = new login();

        System.out.println("=== User Registration ===");

        System.out.print("Enter first name: ");
        String firstName = scanner.nextLine();

        System.out.print("Enter last name: ");
        String lastName = scanner.nextLine();

        System.out.print("Enter username: ");
        String username = scanner.nextLine();

        if (!registration.checkUserName(username)) {
            System.out.println("Invalid username format.");
            return;
        }

        System.out.print("Enter password: ");
        String password = scanner.nextLine();

        if (!registration.checkPasswordComplexity(password)) {
            System.out.println("Invalid password format.");
            return;
        }

        System.out.print("Enter cell phone: ");
        String cellPhone = scanner.nextLine();

        if (!registration.checkCellPhoneNumber(cellPhone)) {
            System.out.println("Invalid cell phone format.");
            return;
        }

        // Store details as simple values
        String storedUser = username;
        String storedPass = password;

        System.out.println("User successfully registered.\n");

        // === Login Phase with 3 attempts ===
        System.out.println("=== Login ===");
        int attempts = 3;
        boolean loggedIn = false;

        while (attempts > 0 && !loggedIn) {
            System.out.print("Enter username: ");
            String inputUser = scanner.nextLine();

            System.out.print("Enter password: ");
            String inputPass = scanner.nextLine();

            boolean success = login.loginUser(inputUser, inputPass, storedUser, storedPass);

            if (success) {
                System.out.println(login.returnLoginStatus(true, firstName, lastName));
                loggedIn = true;
            } else {
                attempts--;
                if (attempts > 0) {
                    System.out.println("Incorrect login. Attempts left: " + attempts);
                } else {
                    System.out.println("Too many failed attempts. Goodbye.");
                }
            }
        }

        scanner.close();
    }
}
