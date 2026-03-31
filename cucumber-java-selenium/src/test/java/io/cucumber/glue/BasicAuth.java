package io.cucumber.glue;

import io.cucumber.java.en.When;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.core.Context;
import io.cucumber.core.Manager;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class BasicAuth extends Context {

    public BasicAuth(Manager manager) {
        super(manager);
    }

    @When("the {string} example is opened")
    public void openExample(String example) {
        io.cucumber.pages.Home homePage = new io.cucumber.pages.Home(getDriver());
        homePage.clickLink(example);
    }

    @And("valid credentials are supplied")
    public void supplyCredentials() {
        getDriver().get("https://admin:admin@the-internet.herokuapp.com/basic_auth");
    }

    @Then("Congratulations should be displayed")
    public void verifySuccess() {
        io.cucumber.pages.BasicAuth basicAuth = new io.cucumber.pages.BasicAuth(getDriver());
        var actual = basicAuth.getSuccessMessage();
        var expected = "Congratulations! You must have the proper credentials.";
        assertEquals(expected, actual);
    }
}
