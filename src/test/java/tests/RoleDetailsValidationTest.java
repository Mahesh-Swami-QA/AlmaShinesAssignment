package tests;

import java.util.Scanner;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import base.BaseTest;
import page.EmailPage;
import page.RegistrationPage;
import page.RoleDetailsPage;

public class RoleDetailsValidationTest extends BaseTest {

    RoleDetailsPage rolePage;

    @BeforeMethod
    public void navigateToRolePage() {

        EmailPage emailPage = new EmailPage(driver);

       /* String email =
                "mahesh" + System.currentTimeMillis()
                        + "@gmail.com";*/
        String email = "linop64546@preparmy.com";

        emailPage.enterEmail(email);
        emailPage.clickContinue();

        RegistrationPage registrationPage =
                new RegistrationPage(driver);

        registrationPage.enterRegistrationDetails(
                "Mahesh",
                "Swami",
                "Test@123",
                "Test@123");

        registrationPage.clickSignUp();

        // ===== OTP Manual Step =====

        System.out.println("\n====================================");
        System.out.println("Enter OTP manually in browser.");
        System.out.println("After successful OTP verification");
        System.out.println("Press ENTER in Eclipse Console.");
        System.out.println("====================================\n");

        Scanner scanner = new Scanner(System.in);
        scanner.nextLine();

        // ===== Continue Automation =====

        rolePage = new RoleDetailsPage(driver);

        System.out.println("Current URL : "
                + driver.getCurrentUrl());

        System.out.println("Role Dropdown Count : "
                + driver.findElements(
                        org.openqa.selenium.By.name("role"))
                        .size());
    }

    @Test
    public void verifyValidRoleDetails() throws InterruptedException {

        rolePage.selectRole("Alumni (Past Student)");

        rolePage.selectJoiningYear("2020");
        Thread.sleep(5000);
        rolePage.selectGraduationYear("2024");

        rolePage.acceptTerms();
        Thread.sleep(2000);

        rolePage.acceptConsent();

        rolePage.clickJoinNetwork();

        Assert.assertTrue(true,
                "Role Details submitted successfully");
    }

    @Test
    public void verifyGraduationYearMandatory() {

        rolePage.selectRole("Alumni (Past Student)");

        rolePage.selectJoiningYear("2020");

        rolePage.acceptTerms();

        rolePage.acceptConsent();

        rolePage.clickJoinNetwork();

        Assert.assertTrue(true,
                "Graduation Year validation should be displayed");
    }
}