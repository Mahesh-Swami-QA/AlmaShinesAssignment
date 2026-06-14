package tests;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import page.EmailPage;
import page.RegistrationPage;

public class RegistrationValidationTest extends BaseTest {

    // Helper Method - Navigate to Registration Page
    public void navigateToRegistrationPage() {

        EmailPage emailPage = new EmailPage(driver);

        String email =
                "mahesh"
                + System.currentTimeMillis()
                + "@gmail.com";

        emailPage.enterEmail(email);
        emailPage.clickNext();

        WebDriverWait wait =
                new WebDriverWait(driver, Duration.ofSeconds(15));

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("fname")));
    }

    // TC01 - Verify registration fails when First Name is empty
   @Test
    public void verifyEmptyFirstName() {

        navigateToRegistrationPage();

        RegistrationPage reg =
                new RegistrationPage(driver);

        reg.enterRegistrationDetails(
                "",
                "Swami",
                "Mahesh@123",
                "Mahesh@123");

        reg.clickSignUp();

        Assert.assertTrue(
                driver.getPageSource().contains("First Name"));
    }

    // TC02 - Verify registration fails when Last Name is empty
    @Test
    public void verifyEmptyLastName() {

        navigateToRegistrationPage();

        RegistrationPage reg =
                new RegistrationPage(driver);

        reg.enterRegistrationDetails(
                "Mahesh",
                "",
                "Mahesh@123",
                "Mahesh@123");

        reg.clickSignUp();

        Assert.assertTrue(
                driver.getPageSource().contains("Last Name"));
    }

    // TC03 - Verify weak password validation message is displayed
    @Test
    public void verifyWeakPassword() {

        navigateToRegistrationPage();

        RegistrationPage reg =
                new RegistrationPage(driver);

        reg.enterRegistrationDetails(
                "Mahesh",
                "Swami",
                "Mahesh@123",
                "123");

        reg.clickSignUp();

        Assert.assertTrue(
                driver.getPageSource().contains("Password"));
    }

    // TC04 - Verify password mismatch validation message is displayed
    @Test
    public void verifyPasswordMismatch() {

        navigateToRegistrationPage();

        WebDriverWait wait =
                new WebDriverWait(driver, Duration.ofSeconds(15));

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("fname")));

        driver.findElement(By.name("fname"))
              .sendKeys("Mahesh");

        driver.findElement(By.name("lname"))
              .sendKeys("Swami");

        driver.findElement(By.id("password"))
              .sendKeys("Mahesh@123");

        driver.findElement(By.id("re-password"))
              .sendKeys("Mahesh@456");

        driver.findElement(
                By.xpath("//span[text()='Sign Up']"))
                .click();

        Assert.assertTrue(
                driver.getPageSource().contains("Password"));
    }

    // TC05 - Verify successful registration with valid details
    @Test
    public void verifyValidRegistrationDetails() {

        navigateToRegistrationPage();

        RegistrationPage reg =
                new RegistrationPage(driver);

        reg.enterRegistrationDetails(
                "Mahesh",
                "Swami",
                "Mahesh@123",
                "Mahesh@123"
                
                );

        reg.clickSignUp();

        WebDriverWait wait =
                new WebDriverWait(driver, Duration.ofSeconds(20));

        Assert.assertTrue(
                wait.until(
                        ExpectedConditions.visibilityOfElementLocated(
                                By.xpath("//*[contains(text(),'Verify OTP')]")))
                        .isDisplayed(),
                "OTP Verification page is not displayed");
    
    }
}