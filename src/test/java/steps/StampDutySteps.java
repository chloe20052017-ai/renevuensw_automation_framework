package steps;

import io.cucumber.java.en.*;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static org.junit.Assert.*;

public class StampDutySteps {

    WebDriver driver;
    WebDriverWait wait;

    @Given("I open the Service NSW stamp duty page")
    public void i_open_the_service_nsw_stamp_duty_page() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        driver.get("https://www.service.nsw.gov.au/transaction/check-motor-vehicle-stamp-duty");
    }

    @When("I click the Check online button")
    public void i_click_the_check_online_button() {
        WebElement checkOnlineBtn = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.linkText("Check online")
                )
        );
        checkOnlineBtn.click();
    }

    @Then("I should land on the Revenue NSW calculator page")
    public void i_should_land_on_the_revenue_nsw_calculator_page() {
        wait.until(ExpectedConditions.urlContains("revenue.nsw.gov.au"));
        String currentUrl = driver.getCurrentUrl();
        assertTrue(currentUrl.contains("revenue.nsw.gov.au"));
    }

    @When("I select {string} and enter vehicle amount {string}")
    public void i_select_and_enter_vehicle_amount(String answer, String amount) {

        if (answer.equalsIgnoreCase("Yes")) {
            WebElement yesRadio = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            By.xpath("//label[contains(text(),'Yes')]")
                    )
            );
            yesRadio.click();
        }

        WebElement amountField = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.id("purchasePrice")
                )
        );
        amountField.clear();
        amountField.sendKeys(amount);
    }

    @When("I click Calculate")
    public void i_click_calculate() {
        WebElement calculateBtn = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//button[contains(text(),'Calculate')]")
                )
        );
        calculateBtn.click();
    }

    @Then("the calculation popup should be displayed")
    public void the_calculation_popup_should_be_displayed() {

        WebElement resultPopup = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.className("modal-content")
                )
        );

        assertTrue(resultPopup.isDisplayed());

        driver.quit();
    }
}
