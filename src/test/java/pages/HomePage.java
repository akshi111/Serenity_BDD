package pages;

import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.core.pages.WebElementFacade;
import org.openqa.selenium.support.FindBy;

import java.util.List;

public class HomePage extends PageObject {

    @FindBy(css = "i.settings.icon")
    WebElementFacade settingsIcon;

    @FindBy(xpath = "//div[contains(@class,'menu transition visible')]/a")
    List<WebElementFacade> settingsOptions;

    // Logged-in indicator: Contacts module/link in left navigation/dashboard
    @FindBy(xpath = "//a[.//span[contains(normalize-space(),'Contacts')]]")
    WebElementFacade contactsNav;

    public void clickSettingsIcon() {
        settingsIcon.waitUntilVisible();
        settingsIcon.waitUntilClickable().click();
    }

    public boolean clickSettingsMenu(String optionName) {
        for (WebElementFacade option : settingsOptions) {
            if (option.getText().trim().equalsIgnoreCase(optionName)) {
                option.click();
                return true;
            }
        }
        return false;
    }

    public boolean isContactsModuleVisible() {
        contactsNav.waitUntilVisible();
        return contactsNav.isDisplayed();
    }
}