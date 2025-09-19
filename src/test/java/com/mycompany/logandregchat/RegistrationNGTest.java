/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/EmptyTestNGTest.java to edit this template
 */
package com.mycompany.logandregchat;

import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * TestNG tests for Registration class
 */
public class RegistrationNGTest {

    Registration registration = new Registration();

    // ---------------- Username Tests ----------------
    @Test
    public void testCheckUserNameValid() {
        Assert.assertTrue(registration.checkUserName("kyl_1"), "Valid username should return true");
    }

    @Test
    public void testCheckUserNameInvalidNoUnderscore() {
        Assert.assertFalse(registration.checkUserName("kyle"), "Username without underscore should return false");
    }

    @Test
    public void testCheckUserNameInvalidTooLong() {
        Assert.assertFalse(registration.checkUserName("kyle_123"), "Username longer than 5 chars should return false");
    }

    // ---------------- Password Tests ----------------
    @Test
    public void testCheckPasswordComplexityValid() {
        Assert.assertTrue(registration.checkPasswordComplexity("Pass@123"), "Valid password should return true");
    }

    @Test
    public void testCheckPasswordComplexityNoCapital() {
        Assert.assertFalse(registration.checkPasswordComplexity("password@123"), "Password without capital should return false");
    }

    @Test
    public void testCheckPasswordComplexityNoNumber() {
        Assert.assertFalse(registration.checkPasswordComplexity("Password@"), "Password without number should return false");
    }

    @Test
    public void testCheckPasswordComplexityNoSpecial() {
        Assert.assertFalse(registration.checkPasswordComplexity("Password123"), "Password without special char should return false");
    }

    @Test
    public void testCheckPasswordComplexityTooShort() {
        Assert.assertFalse(registration.checkPasswordComplexity("P@1a"), "Password shorter than 8 chars should return false");
    }

    // ---------------- Phone Number Tests ----------------
    @Test
    public void testCheckCellPhoneNumberValid() {
        Assert.assertTrue(registration.checkCellPhoneNumber("+27831234567"), "Valid phone number should return true");
    }

    @Test
    public void testCheckCellPhoneNumberInvalidNoPlus() {
        Assert.assertFalse(registration.checkCellPhoneNumber("0831234567"), "Phone without '+' should return false");
    }

    @Test
    public void testCheckCellPhoneNumberTooLong() {
        Assert.assertFalse(registration.checkCellPhoneNumber("+27831234567890"), "Phone longer than 12 chars should return false");
    }

    @Test
    public void testCheckCellPhoneNumberNull() {
        Assert.assertFalse(registration.checkCellPhoneNumber(null), "Null phone number should return false");
    }
}
