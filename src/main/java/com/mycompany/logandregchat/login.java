/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.logandregchat;

/**
 *
 * @author RC_Student_lab
 */
public class login {

    // Check login with given details
    public boolean loginUser(String inputUsername, String inputPassword, String storedUsername, String storedPassword) {
        return inputUsername.equals(storedUsername) && inputPassword.equals(storedPassword);
    }

    // Return login status message
    public String returnLoginStatus(boolean success, String firstName, String lastName) {
        if (success) {
            return "Welcome " + firstName + ", " + lastName + " it is great to see you again.";
        } else {
            return "Username or password incorrect, please try again.";
        }
    }
}
