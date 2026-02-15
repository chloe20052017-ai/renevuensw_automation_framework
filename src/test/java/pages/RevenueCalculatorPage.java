package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.Duration;

public class RevenueCalculatorPage {

    private WebDriver driver;
    private WebDriverWait wait;

    // Locators
    private final By amountField =
            By.id("vehiclePrice");   // adjust if needed

    private final By calculateButton =
            By.xpath("//button[contains(text(),'Calculate')]");

    private final By popupResult =
            By.className("result");  // adjust if needed

    // Constructor
    public RevenueCalculatorPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // Page loaded validation
    public boolean isLoaded() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(amountField)
        ).isDisplayed();
    }

    // Enter vehicle amount
    public void enterAmount(String amount) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(amountField))
                .sendKeys(amount);
    }

    // Click calculate
    public void clickCalculate() {
        wait.until(ExpectedConditions.elementToBeClickable(calculateButton))
                .click();
    }

    // Popup displayed validation
    public boolean isPopupDisplayed() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(popupResult)
        ).isDisplayed();
    }
}
