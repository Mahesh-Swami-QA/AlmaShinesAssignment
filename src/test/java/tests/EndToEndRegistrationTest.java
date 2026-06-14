package tests;

import java.util.Scanner;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import page.EmailPage;
import page.RegistrationPage;
import page.RoleDetailsPage;

public class EndToEndRegistrationTest extends BaseTest {

    @Test
    public void verifyRegistrationTillOTPPage() throws InterruptedException {

        // Step 1 - Email Page
        EmailPage emailPage = new EmailPage(driver);

        String email = "maheshswami7864@gmail.com";

        emailPage.enterEmail(email);
        emailPage.clickNext();

        // Step 2 - Registration Page
        RegistrationPage registrationPage =
                new RegistrationPage(driver);

        registrationPage.enterRegistrationDetails(
                "Mahesh",
                "Swami",
                "Mahesh@123",
                "Mahesh@123");

        registrationPage.clickSignUp();

        // Step 3 - Verify OTP Page Displayed

        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("Current URL : "
                + driver.getCurrentUrl());

        System.out.println("Page Title : "
                + driver.getTitle());

        System.out.println("\n================================");
        System.out.println("OTP Page Displayed Successfully");
        System.out.println("Enter OTP manually in browser.");
        System.out.println("After OTP verification press ENTER.");
        System.out.println("================================\n");

        Scanner scanner = new Scanner(System.in);
        scanner.nextLine();

        // Verify user moved to Role Details page

        Assert.assertTrue(
                driver.getCurrentUrl().contains("switch"),
                "Role Details page not displayed after OTP verification");

        System.out.println("OTP Verification Successful");
        System.out.println("Role Details Page Displayed");
        RoleDetailsPage rolePage =
                new RoleDetailsPage(driver);

        rolePage.selectRole("Alumni (Past Student)");

        rolePage.selectJoiningYear("2020");

        rolePage.selectGraduationYear("2024");

        rolePage.acceptTerms();

        rolePage.acceptConsent();

        rolePage.clickJoinNetwork();
        Thread.sleep(5000);

        System.out.println("Final URL : "
                + driver.getCurrentUrl());

        System.out.println(
                "Join Alumni Network button clicked successfully");
        
    }
}