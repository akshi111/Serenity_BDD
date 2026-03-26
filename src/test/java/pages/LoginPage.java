package pages;

import net.serenitybdd.core.pages.WebElementFacade;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage {

    @FindBy(name = "email")
    WebElementFacade emailField;

    @FindBy(name = "password")
    WebElementFacade passwordField;

    @FindBy(xpath = "//div[text()='Login']")
    WebElementFacade loginButton;

    public void enterEmail(String email) {
        emailField.waitUntilVisible().type(email);
    }

    public void enterPassword(String password) {
        passwordField.waitUntilVisible().type(password);
    }

    public void clickLogin() {
        loginButton.waitUntilClickable().click();
    }
}