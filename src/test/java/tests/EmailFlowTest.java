package tests;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import page.EmailPage;

public class EmailFlowTest extends BaseTest {

    // TC01 - Invalid Email
    @Test
    public void verifyInvalidEmailFormat() {

        EmailPage emailPage = new EmailPage(driver);

        emailPage.enterEmail("abc");
        emailPage.clickNext();

        WebDriverWait wait =
                new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement errorMessage =
                wait.until(
                        ExpectedConditions.visibilityOfElementLocated(
                                By.xpath("//*[contains(text(),'valid E-mail Address')]")));

        Assert.assertTrue(
                errorMessage.isDisplayed(),
                "Invalid email validation not displayed");
    }

    // TC02 - Empty Email
    @Test
    public void verifyEmptyEmail() {

        EmailPage emailPage = new EmailPage(driver);

        emailPage.clickNext();

        WebElement emailField =
                driver.findElement(By.id("email"));

        String validationMessage =
                emailField.getAttribute("validationMessage");

        Assert.assertFalse(
                validationMessage.isEmpty(),
                "Required field validation not displayed");
    }

    // TC03 - Existing Email
    @Test
    public void verifyExistingEmailNavigatesToLoginPage() {

        EmailPage emailPage = new EmailPage(driver);

        // Replace with actual registered email
        emailPage.enterEmail("your_registered_email@gmail.com");
        emailPage.clickNext();

        WebDriverWait wait =
                new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement passwordField =
                wait.until(
                        ExpectedConditions.visibilityOfElementLocated(
                                By.name("password")));

        Assert.assertTrue(
                passwordField.isDisplayed(),
                "User was not redirected to Login Page");
    }

    // TC04 - New Email
    @Test
    public void verifyNewEmailNavigatesToRegistrationPage() {

        EmailPage emailPage = new EmailPage(driver);

        String newEmail =
                "mahesh"
                        + System.currentTimeMillis()
                        + "@gmail.com";

        emailPage.enterEmail(newEmail);
        emailPage.clickNext();

        WebDriverWait wait =
                new WebDriverWait(driver, Duration.ofSeconds(10));

        Assert.assertTrue(
                wait.until(
                        ExpectedConditions.visibilityOfElementLocated(
                                By.name("fname")))
                        .isDisplayed(),
                "First Name field is not displayed");

        Assert.assertTrue(
                wait.until(
                        ExpectedConditions.visibilityOfElementLocated(
                                By.id("password")))
                        .isDisplayed(),
                "Password field is not displayed");
    }

    // TC05 - Email With Leading Spaces
    @Test
    public void verifyEmailWithLeadingSpaces() {

        EmailPage emailPage = new EmailPage(driver);

        emailPage.enterEmail("   test@gmail.com");
        emailPage.clickNext();

        WebDriverWait wait =
                new WebDriverWait(driver, Duration.ofSeconds(10));

        Assert.assertTrue(
                wait.until(
                        ExpectedConditions.visibilityOfElementLocated(
                                By.name("fname")))
                        .isDisplayed(),
                "System did not handle leading spaces correctly");
    }
}