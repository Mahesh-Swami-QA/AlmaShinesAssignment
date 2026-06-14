package page;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class RoleDetailsPage {

    WebDriver driver;
    WebDriverWait wait;

    public RoleDetailsPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    // Locators
    private By roleDropdown = By.name("role");

    private By joiningYearDropdown = By.name("yoj");

    private By graduationYearDropdown = By.name("yop");

    private By termsCheckbox = By.id("privacy-terms");

    private By consentCheckbox = By.id("consent-form");

    private By joinAlumniBtn =
            By.xpath("//*[contains(text(),'Join Alumni Network')]");

    // Methods

    public void selectRole(String role) {

        WebElement roleElement =
                wait.until(ExpectedConditions
                        .elementToBeClickable(roleDropdown));

        Select select = new Select(roleElement);
        select.selectByVisibleText(role);
    }

    public void selectJoiningYear(String year) {

        WebElement joiningYear =
                wait.until(ExpectedConditions
                        .elementToBeClickable(joiningYearDropdown));

        Select select = new Select(joiningYear);
        select.selectByVisibleText(year);
    }

    public void selectGraduationYear(String year) {

        WebElement graduationYear =
                wait.until(ExpectedConditions
                        .elementToBeClickable(graduationYearDropdown));

        Select select = new Select(graduationYear);
        select.selectByVisibleText(year);
    }

    public void acceptTerms() {

        WebElement terms =
                wait.until(ExpectedConditions
                        .presenceOfElementLocated(termsCheckbox));

        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].click();", terms);
    }

    public void acceptConsent() {

        WebElement consent =
                wait.until(ExpectedConditions
                        .presenceOfElementLocated(consentCheckbox));

        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].click();", consent);
    }

    public void clickJoinNetwork() {

        WebElement button =
                wait.until(ExpectedConditions
                        .elementToBeClickable(joinAlumniBtn));

        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].click();", button);
    }

    // Validation Methods

    public String getSelectedRole() {

        Select select =
                new Select(driver.findElement(roleDropdown));

        return select.getFirstSelectedOption().getText();
    }

    public String getSelectedJoiningYear() {

        Select select =
                new Select(driver.findElement(joiningYearDropdown));

        return select.getFirstSelectedOption().getText();
    }

    public String getSelectedGraduationYear() {

        Select select =
                new Select(driver.findElement(graduationYearDropdown));

        return select.getFirstSelectedOption().getText();
    }
}