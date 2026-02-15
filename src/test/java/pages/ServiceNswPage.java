package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.Duration;

public class ServiceNswPage {

    private WebDriver driver;
    private WebDriverWait wait;

    // Locators
    private final By stampDutyLink =
            By.xpath("//a[contains(text(),'Stamp duty')]");

    private final By checkOnlineButton =
            By.xpath("//a[contains(text(),'Check online')]");

    // Constructor (FIXED — name matches class)
    public ServiceNswPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // Open homepage
    public void open() {
        driver.get("https://www.service.nsw.gov.au/transaction/check-motor-vehicle-stamp-duty");
    }

    // Click Stamp Duty
    public void clickStampDutyCalculator() {
        wait.until(ExpectedConditions.elementToBeClickable(stampDutyLink)).click();
    }

    // Click Check Online
    public void clickCheckOnline() {
        wait.until(ExpectedConditions.elementToBeClickable(checkOnlineButton)).click();
    }
}
