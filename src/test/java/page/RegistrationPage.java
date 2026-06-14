package page;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class RegistrationPage {

    WebDriver driver;

    public RegistrationPage(WebDriver driver) {
        this.driver = driver;
    }

    By firstName = By.name("fname");
    By lastName = By.name("lname");
    By password = By.id("password");
    By confirmPassword = By.id("re-password");

    By signUpButton =
            By.xpath("//span[text()='Sign Up']");

    public void enterRegistrationDetails(
            String firstName,
            String lastName,
            String password,
            String confirmPasswordValue){
    
    

        WebDriverWait wait =
                new WebDriverWait(driver, Duration.ofSeconds(15));

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("fname")));

        driver.findElement(By.name("fname"))
              .sendKeys(firstName);

        driver.findElement(By.name("lname"))
              .sendKeys(lastName);

        driver.findElement(By.id("password"))
              .sendKeys(password);
        driver.findElement(confirmPassword)
        .sendKeys(confirmPasswordValue);
    }
    public void clickSignUp() {

        driver.findElement(signUpButton)
              .click();
    }
}