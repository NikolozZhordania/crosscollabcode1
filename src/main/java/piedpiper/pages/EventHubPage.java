package piedpiper.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class EventHubPage {

    private WebDriver driver;

    // =======================
    // Locators
    // =======================

    private By headerTitle = By.xpath("//span[normalize-space()='EventHub']");

    private By browseEventsButton = By.xpath("//a[.//span[normalize-space()='Browse Events']]");
    // Example future locators (extend later)
    // private By createEventButton = By.id("create-event");
    // private By searchInput = By.cssSelector("input[type='search']");

    // =======================

    // =======================

    public EventHubPage(WebDriver driver) {
        this.driver = driver;
    }

    // =======================
    // Page Actions / Getters
    // =======================

    public String getHeaderTitleText() {
        return driver.findElement(headerTitle).getText();
    }

    public boolean isHeaderTitleDisplayed() {
        return driver.findElement(headerTitle).isDisplayed();
    }

    // Future reusable actions
    public void clickBrowseEventsButton() {
        driver.findElement(browseEventsButton).click();
    }
    // public void clickCreateEvent() {
    //     driver.findElement(createEventButton).click();
    // }
}
