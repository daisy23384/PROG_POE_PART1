/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/EmptyTestNGTest.java to edit this template
 */
package com.mycompany.logandregchat;

import org.testng.annotations.Test;
import static org.testng.Assert.*;

/**
 * TestNG tests for login class
 */
public class loginNGTest {

    @Test
    public void testLoginUser() {
        login log = new login();

        // Correct login
        assertTrue(log.loginUser("kyl_1", "Pass123!", "kyl_1", "Pass123!"));

        // Incorrect password
        assertFalse(log.loginUser("kyl_1", "WrongPass", "kyl_1", "Pass123!"));

        // Incorrect username
        assertFalse(log.loginUser("wrongUser", "Pass123!", "kyl_1", "Pass123!"));
    }

    @Test
    public void testReturnLoginStatus() {
        login log = new login();

        // Success message
        assertEquals(log.returnLoginStatus(true, "Kyle", "Smith"),
                     "Welcome Kyle, Smith it is great to see you again.");

        // Failure message
        assertEquals(log.returnLoginStatus(false, "Kyle", "Smith"),
                     "Username or password incorrect, please try again.");
    }
}
