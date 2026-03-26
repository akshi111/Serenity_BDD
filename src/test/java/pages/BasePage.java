package pages;

import net.serenitybdd.core.pages.PageObject;
import net.thucydides.core.util.EnvironmentVariables;

import javax.inject.Inject;

public class BasePage extends PageObject {

    @Inject
    EnvironmentVariables environmentVariables;

    public String getEmail() {
        return environmentVariables.getProperty("app.email");
    }

    public String getPassword() {
        return environmentVariables.getProperty("app.password");
    }

    public void openApplication() {
        open(); // opens webdriver.base.url from serenity.properties
        getDriver().manage().window().maximize();
    }
}