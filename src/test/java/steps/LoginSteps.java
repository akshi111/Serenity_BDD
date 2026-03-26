package steps;

import net.thucydides.core.annotations.Step;
import pages.BasePage;
import pages.HomePage;
import pages.LoginPage;

import static org.junit.Assert.assertTrue;

public class LoginSteps {

    BasePage basePage;
    LoginPage loginPage;
    HomePage homePage;

    @Step("User launches the application")
    public void user_launches_the_application() {
        basePage.openApplication();
    }

    @Step("User enters valid credentials")
    public void user_enters_valid_credentials() {
        loginPage.enterEmail(loginPage.getEmail());
        loginPage.enterPassword(loginPage.getPassword());
    }

    @Step("User clicks on login button")
    public void user_clicks_on_login_button() {
        loginPage.clickLogin();
    }

    @Step("User should be logged in successfully")
    public void user_should_be_logged_in_successfully() {
        // IMPORTANT FIX:
        // Do NOT click Log Out here. Your contact tests assume the session stays logged in.
        assertTrue(homePage.isContactsModuleVisible());
    }
}