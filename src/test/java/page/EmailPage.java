package page;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class EmailPage {

    WebDriver driver;
    WebDriverWait wait;

    public EmailPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // Locators
    private By emailField = By.id("email");

    // Better locator than i.submit-icon
    private By nextButton = By.id("emailBtn");

    public void enterEmail(String email) {

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(emailField));

        driver.findElement(emailField).clear();
        driver.findElement(emailField).sendKeys(email);
    }

    public void clickNext() {

        wait.until(
                ExpectedConditions.elementToBeClickable(nextButton))
                .click();
    }

    // Alias method so existing tests don't fail
    public void clickContinue() {
        clickNext();
    }
}