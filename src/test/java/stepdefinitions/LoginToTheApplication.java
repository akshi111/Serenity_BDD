package stepdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.thucydides.core.annotations.Steps;
import steps.LoginSteps;

public class LoginToTheApplication {

    @Steps
    LoginSteps loginSteps;

    @Given("User launches the application")
    public void user_launches_the_application() {
        loginSteps.user_launches_the_application();
    }

    @When("User enters valid credentials")
    public void user_enters_valid_credentials() {
        loginSteps.user_enters_valid_credentials();
    }

    @When("User clicks on login button")
    public void user_clicks_on_login_button() {
        loginSteps.user_clicks_on_login_button();
    }

    @Then("User should be logged in successfully")
    public void user_should_be_logged_in_successfully() {
        loginSteps.user_should_be_logged_in_successfully();
    }
}