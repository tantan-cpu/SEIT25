package io.cucumber.glue;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.core.Context;
import io.cucumber.core.Manager;
import java.util.Arrays;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class Home extends Context {

    public Home(Manager manager) {
        super(manager);
    }

    @Given("an example Home Page step")
    public void exampleHomePageStep() {
        System.out.println("printing shared stash :" + getTestStash().toString());
    }

    @And("the user is on the homepage")
    public void userIsOnHomepage() {
    }

    @Then("the homepage displays expected links")
    public void verifyLinks() {
        io.cucumber.pages.Home homePage = new io.cucumber.pages.Home(getDriver());
        List<String> actual = homePage.getLinkTexts();
        List<String> expected = Arrays.asList(
                "A/B Testing",
                "Add/Remove Elements",
                "Basic Auth",
                "Broken Images",
                "Challenging DOM",
                "Context Menu",
                "Digest Authentication",
                "Disappearing Elements",
                "Drag and Drop",
                "Dropdown",
                "Dynamic Content",
                "Dynamic Controls",
                "Dynamic Loading",
                "Entry Ad",
                "Exit Intent",
                "File Download",
                "File Upload",
                "Floating Menu",
                "Forgot Password",
                "Form Authentication",
                "Geolocation",
                "Horizontal Slider",
                "Infinite Scroll",
                "Inputs",
                "JavaScript Alerts",
                "JavaScript onload event error",
                "Key Presses",
                "Large & Deep DOM",
                "Multiple Windows",
                "Nested Frames",
                "Notification Messages",
                "Redirect Link",
                "Secure File Download",
                "Shadow DOM",
                "Shifting Content",
                "Slow Resources",
                "Sortable Data Tables",
                "Status Codes",
                "Typos",
                "WYSIWYG Editor"
        );
        assertTrue(actual.containsAll(expected));
    }
}