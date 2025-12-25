package piedpiper.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class BrowseEventsPage {

    private WebDriver driver;
    private WebDriverWait wait;

    // Locators

    private By eventCards = By.cssSelector(".p-card-body"); // each event card
    private final By browseEventsHeader = By.xpath("//app-browse-events//h1[normalize-space()='Browse Events']");

    // relative locators inside a card
    private By eventTitle = By.xpath(".//h3[@class='m-0 text-large font-bold text-900']");
    private By slotsLeft = By.xpath(".//span[@class='p-tag-label']");
    private By registerButton = By.xpath(".//button[@type='button']");
    private By nextPageButton = By.xpath("//div[contains(@class,'pagination')]//p-button[2]/button"); // adjust if needed


    // Constructor

    public BrowseEventsPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }


    // Getter//Setter

    public String getBrowseEventsHeaderText() {
        return driver.findElement(browseEventsHeader).getText();
    }


    // Actions


    /**
     * Clicks "Register" on the first available event with slots > 0.
     * Returns the event name.
     */
    public String registerFirstAvailableEvent() {
        boolean eventFound = false;
        String registeredEventName = "";

        do {
            wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(eventCards));
            List<WebElement> cards = driver.findElements(eventCards);

            for (WebElement card : cards) {
                try {
                    // Read available slots
                    String slotsText = card.findElement(slotsLeft).getText(); // e.g., "5 slots left"
                    int slots = extractSlots(slotsText);

                    if (slots > 0) {
                        // Get event name
                        registeredEventName = card.findElement(eventTitle).getText();

                        // Click register
                        WebElement button = card.findElement(registerButton);
                        wait.until(ExpectedConditions.elementToBeClickable(button));
                        button.click();

                        return registeredEventName;
                    }
                } catch (Exception e) {
                    // skip card if anything fails
                }
            }

            // Move to next page if exists
            try {
                WebElement next = driver.findElement(nextPageButton);
                if (next.isDisplayed() && next.isEnabled()) {
                    next.click();
                    wait.until(ExpectedConditions.stalenessOf(cards.get(0))); // wait for page refresh
                } else {
                    break; // no more pages
                }
            } catch (Exception e) {
                break; // no pagination -> exit
            }

        } while (!eventFound);

        return registeredEventName; // empty if no event found
    }


    // Helper

    private int extractSlots(String slotsText) {
        // Assuming slotsText like "5 slots left"
        try {
            return Integer.parseInt(slotsText.replaceAll("[^0-9]", ""));
        } catch (Exception e) {
            return 0;
        }
    }
}

