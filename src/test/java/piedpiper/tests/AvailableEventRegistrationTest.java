package piedpiper.tests;

import piedpiper.pages.BrowseEventsPage;
import piedpiper.pages.EventDetailsPage;
import piedpiper.pages.EventHubPage;
import piedpiper.pages.LoginPage;
import piedpiper.base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import static piedpiper.data.Constants.*;

public class AvailableEventRegistrationTest extends BaseTest {


    private LoginPage loginPage;
    private EventHubPage eventHubPage;
    private BrowseEventsPage browseEventsPage;
    private EventDetailsPage detailsPage;

    @BeforeMethod
    public void initPages() {
        // Initialize all Page Objects once per test
        loginPage = new LoginPage(driver);
        eventHubPage = new EventHubPage(driver);
        browseEventsPage = new BrowseEventsPage(driver);
        detailsPage = new EventDetailsPage(driver);
    }

    @Test(description = "Full available event registration flow")
    public void availableEventRegistrationFlow() {
        // 1. Log in
//        loginPage.login(USER_EMAIL, USER_PASSWORD);
//
//        // 2️. Verify EventHub page
//        Assert.assertTrue(eventHubPage.isHeaderTitleDisplayed(), "EventHub title is not visible");
//        Assert.assertEquals(eventHubPage.getHeaderTitleText(), EVENT_HUB, "Incorrect EventHub page title");
//
//        // 3. Navigate to Browse Events
//        eventHubPage.clickBrowseEventsButton();
//        Assert.assertEquals(browseEventsPage.getBrowseEventsHeaderText(), BROWSE_EVENTS);
//
//        // 4. Click first available event with slots > 0
//        String registeredEvent = browseEventsPage.registerFirstAvailableEvent();
//        Assert.assertFalse(registeredEvent.isEmpty(), "No available event found to register");
//        System.out.println("Selected event: " + registeredEvent);
//
//        // 5. Verify Event Details Page loaded
//        Assert.assertTrue(detailsPage.isRegisterButtonVisible(), "Event registration page did not load correctly");
//
//        // 6. Click Register on Event Details Page
//        detailsPage.clickRegister();
//        Assert.assertEquals(detailsPage.getEventTitle(), registeredEvent);
//        // 7. Verify registration success (toast or confirmation page)
//        // Assert.assertTrue(detailsPage.isRegistrationSuccessToastVisible(), "Registration failed!");
    }
}

