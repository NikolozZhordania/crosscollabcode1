package piedpiper.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class EventDetailsPage {

    private WebDriver driver;
    private WebDriverWait wait;

    // Locators

    // Event title on the registration page
    private By eventTitle = By.xpath("//h2[contains(@class,'text-3xl') and contains(@class,'font-bold')]");

    // Register button inside event card
    private By registerButton = By.xpath("//p-card//p-button/button");

    // Span inside button (used for asserting page loaded correctly)
    private By registerButtonSpan = By.xpath("//p-card//p-button/button/span[2]");

    private By statusDisplay = By.xpath("//span[normalize-space()='Registered']");


    // Constructor
    public EventDetailsPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }


    // Page Actions

    // Get the event title text
    public String getEventTitle() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(eventTitle));
        return driver.findElement(eventTitle).getText();
    }

    public String getStatusDisplay(){
        wait.until(ExpectedConditions.visibilityOfElementLocated(statusDisplay));
        return driver.findElement(statusDisplay).getText();
    }

    // Click the register button
    public void clickRegister() {
        wait.until(ExpectedConditions.elementToBeClickable(registerButton)).click();
    }

    // Assert the register button span is displayed (to verify page loaded)
    public boolean isRegisterButtonVisible() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(registerButtonSpan)).isDisplayed();
    }
}

