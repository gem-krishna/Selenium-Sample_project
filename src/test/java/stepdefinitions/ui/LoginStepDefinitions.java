package stepdefinitions.ui;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.And;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import stepdefinitions.common.CommonSteps;

import java.time.Duration;

import static org.junit.Assert.*;

public class LoginStepDefinitions {

    private WebDriver driver;
    private WebDriverWait wait;

    @Before
    public void setUp() {
        // Setup ChromeDriver - make sure chromedriver is in your PATH or use WebDriverManager
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");
        options.addArguments("--disable-blink-features=AutomationControlled");
        driver = new ChromeDriver(options);
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Given("I open the browser")
    public void iOpenTheBrowser() {
        // Browser is already opened in @Before hook
        assertNotNull("WebDriver should be initialized", driver);
    }

    @When("I navigate to {string}")
    public void iNavigateTo(String urlKey) {
        // Get the actual URL from test data map
        String url = CommonSteps.getTestData(urlKey);
        if (url == null) {
            // If not found in test data, use the value as-is (for backwards compatibility)
            url = urlKey;
        }
        driver.get(url);
    }

    @Then("the page title should be {string}")
    public void thePageTitleShouldBe(String expectedTitleKey) {
        // Get the actual expected title from test data map
        String expectedTitle = CommonSteps.getTestData(expectedTitleKey);
        if (expectedTitle == null) {
            // If not found in test data, use the value as-is (for backwards compatibility)
            expectedTitle = expectedTitleKey;
        }
        wait.until(ExpectedConditions.titleIs(expectedTitle));
        String actualTitle = driver.getTitle();
        assertEquals("Page title should match", expectedTitle, actualTitle);
    }

    @And("I enter {string} on element having id {string}")
    public void iEnterOnElementHavingId(String textKey, String elementIdKey) {
        // Get the actual text and element ID from test data map
        String text = CommonSteps.getTestData(textKey);
        if (text == null) {
            // If not found in test data, use the value as-is (for backwards compatibility)
            text = textKey;
        }

        String elementId = CommonSteps.getTestData(elementIdKey);
        if (elementId == null) {
            // If not found in test data, use the value as-is (for backwards compatibility)
            elementId = elementIdKey;
        }

        WebElement element = wait.until(ExpectedConditions.presenceOfElementLocated(By.id(elementId)));
        element.clear();
        element.sendKeys(text);
    }

    @And("I click on submit button")
    public void iClickOnSubmitButton() {
        // Assuming submit button has type="submit" or button with specific text
        WebElement submitButton = wait.until(
            ExpectedConditions.elementToBeClickable(By.cssSelector("button[type='submit']"))
        );
        ((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", submitButton);
        submitButton.click();
    }

    @Then("I should see a success message")
    public void iShouldSeeASuccessMessage() {
        // Wait for success message to appear - adjust selector based on actual page structure
        WebElement successMessage = wait.until(
            ExpectedConditions.presenceOfElementLocated(
                By.xpath("//*[contains(@class, 'success') or contains(@class, 'alert-success') or contains(text(), 'success')]")
            )
        );
        assertTrue("Success message should be displayed", successMessage.isDisplayed());
    }
}
