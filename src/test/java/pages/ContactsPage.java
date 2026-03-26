package pages;

import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.core.pages.WebElementFacade;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import utils.Excelutils;

public class ContactsPage extends PageObject {

    Excelutils excel;

    public static String FirstName;
    public static String LastName;

    @FindBy(xpath = "//a[.//span[contains(normalize-space(),'Contacts')]]")
    WebElementFacade navContacts;

    // MORE FLEXIBLE locator than exact text match
    @FindBy(xpath = "//button[contains(normalize-space(),'Create')]")
    WebElementFacade createButton;

    @FindBy(name = "first_name")
    WebElementFacade firstnameTxt;

    @FindBy(name = "last_name")
    WebElementFacade lastnameTxt;

    @FindBy(xpath = "//input[@class='search']")
    WebElementFacade searchCompany;

    @FindBy(xpath = "(//div[@role='listbox'])[2]")
    WebElementFacade companySuggestions;

    @FindBy(xpath = "//div[@name='category']")
    WebElementFacade category;

    @FindBy(xpath = "//div[@name='category']//div[@role='option']/span")
    List<WebElementFacade> categoryOptions;

    @FindBy(name = "day")
    WebElementFacade date;

    @FindBy(name = "month")
    WebElementFacade month;

    @FindBy(xpath = "//div[contains(@class,'visible')]/div/span")
    List<WebElementFacade> monthOptions;

    @FindBy(name = "year")
    WebElementFacade year;

    @FindBy(xpath = "//button[contains(text(),'Save')]")
    WebElementFacade saveBtn;

    @FindBy(xpath = "//div[@id='dashboard-toolbar']//span")
    WebElementFacade contactName;

    @FindBy(xpath = "//button[contains(@class,'red')]")
    WebElementFacade cnfrm_delete;

    @FindBy(xpath = "//span[contains(@class,'selectable')]/i")
    WebElementFacade contactNameIcon;

    @FindBy(xpath = "//div[contains(@class,'error')]//p")
    WebElementFacade errorMessageForFirstAndLastName;

    public void loadExcel(String sheetName) {
        excel = new Excelutils("src/test/resources/testData/CogmentoApplic.xlsx", sheetName);
    }

    public String getFullName(String sheetName) {
        loadExcel(sheetName);
        String firstName = excel.getCelldata(1, 0).trim();
        String lastName = excel.getCelldata(1, 1).trim();
        return firstName + " " + lastName;
    }

    public WebElement getContactRow(String fullName) {
        By rowLocator = By.xpath("//table//a[contains(normalize-space(),'" + fullName + "')]/ancestor::tr");
        return find(rowLocator).waitUntilVisible().getWrappedElement();
    }

    public void navigateToContacts() {
        By[] contactsLocators = new By[] {
                By.xpath("//a[.//span[contains(normalize-space(),'Contacts')]]"),
                By.xpath("//span[normalize-space()='Contacts']/ancestor::a[1]"),
                By.xpath("//a[contains(@href,'contacts')]")
        };

        boolean clicked = false;

        for (By locator : contactsLocators) {
            try {
                find(locator).waitUntilVisible();
                find(locator).waitUntilClickable().click();
                clicked = true;
                break;
            } catch (Exception ignored) {
                // try next locator
            }
        }

        if (!clicked) {
            throw new RuntimeException("Could not navigate to Contacts module (all locators failed).");
        }

        WebDriverWait wait = new WebDriverWait(getDriver(), Duration.ofSeconds(30));

        // Wait for something that proves Contacts screen is ready
        wait.until(ExpectedConditions.or(
                ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[contains(normalize-space(),'Create')]")),
                ExpectedConditions.visibilityOfElementLocated(By.xpath("//table")),
                ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@id='dashboard-toolbar']//span"))
        ));
    }

    public void clickCreateButton() {
        createButton.waitUntilClickable().click();
    }

    public void enterFirstName(String f_name) {
        firstnameTxt.waitUntilVisible().type(f_name);
    }

    public void enterLastName(String l_name) {
        lastnameTxt.waitUntilVisible().type(l_name);
    }

    public void selectOrAddComapny(String companyName) {
        searchCompany.waitUntilVisible().clear();
        searchCompany.type(companyName);
        companySuggestions.waitUntilVisible().click();
    }

    public void selectCategoryFromDorpdown(String category_Option) {
        category.waitUntilClickable().click();
        for (WebElement option : categoryOptions) {
            if (option.getText().trim().equalsIgnoreCase(category_Option)) {
                option.click();
                break;
            }
        }
    }

    public void date(String Date) {
        date.waitUntilVisible().type(Date);
    }

    public void month(String mnth) {
        month.waitUntilClickable().click();
        for (WebElement Month : monthOptions) {
            if (Month.getText().trim().equalsIgnoreCase(mnth)) {
                Month.click();
                break;
            }
        }
    }

    public void year(String Year) {
        year.waitUntilVisible().type(Year);
    }

    public void clickonSave() {
        saveBtn.waitUntilClickable().click();
    }

    public void createNewContacts() {
        loadExcel("Sheet1");
        FirstName = excel.getCelldata(1, 0);
        LastName = excel.getCelldata(1, 1);
        String Company = excel.getCelldata(1, 2);
        String Category = excel.getCelldata(1, 3);

        enterFirstName(FirstName);
        enterLastName(LastName);
        selectOrAddComapny(Company);
        selectCategoryFromDorpdown(Category);
        date("12");
        month("December");
        year("1997");
    }

    public boolean verifyName() {
        String expectedName = FirstName + " " + LastName;
        contactName.waitUntilVisible();
        String actualName = contactName.getText().trim();
        return actualName.equalsIgnoreCase(expectedName);
    }

    public boolean validateNameInContactsPage() {
        String fullName = getFullName("Sheet1");
        try {
            getContactRow(fullName);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public void deleteContactByName() {
        String fullName = getFullName("Sheet1");
        WebElement row = getContactRow(fullName);
        WebElement deleteButton = row.findElement(By.xpath(".//i[contains(@class,'trash')]"));
        deleteButton.click();

        try {
            cnfrm_delete.waitUntilVisible().click();
        } catch (Exception e) {
            // optional: handle no confirmation
        }
    }

    public void searchContact() {
        String fullName = getFullName("Sheet2");
        WebElement row = getContactRow(fullName);

        if (row.isDisplayed()) {
            System.out.println("Contact found in the Contacts table");
        } else {
            System.out.println("Contact not found");
        }
    }

    public void clickEditContact() {
        String fullName = getFullName("Sheet2");
        WebElement row = getContactRow(fullName);
        WebElement editButton = row.findElement(By.xpath(".//i[contains(@class,'edit')]"));
        editButton.click();
    }

    public void editContactDetails() {
        loadExcel("Sheet2");
        String company = excel.getCelldata(1, 2);
        String categoryValue = excel.getCelldata(1, 3);

        searchCompany.waitUntilVisible().clear();
        selectOrAddComapny(company);
        selectCategoryFromDorpdown(categoryValue);
    }

    public boolean validateUpdatedContactDetails() {
        loadExcel("Sheet2");
        String expectedCategory = excel.getCelldata(1, 3).trim();
        String fullName = getFullName("Sheet2");

        WebElement row = getContactRow(fullName);
        String actualCategory = row.findElement(By.xpath(".//td[4]")).getText().trim();

        return actualCategory.equalsIgnoreCase(expectedCategory);
    }

    public String generateRandomString(int length) {
        String characters = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz";
        StringBuilder randomString = new StringBuilder();
        for (int i = 0; i < length; i++) {
            int index = (int) (Math.random() * characters.length());
            randomString.append(characters.charAt(index));
        }
        return randomString.toString();
    }

    public void enterFirstAndLastNameWithMoreThan80Characters() {
        String longFirstName = generateRandomString(81);
        String longLastName = generateRandomString(81);
        enterFirstName(longFirstName);
        enterLastName(longLastName);
    }

//    public boolean validateErrorMessageForFirstNameAndLastName() {
//        errorMessageForFirstAndLastName.waitUntilVisible();
//        return errorMessageForFirstAndLastName.isDisplayed();
//    }
public boolean validateErrorMessageForFirstNameAndLastName() {
    try {
        errorMessageForFirstAndLastName.waitUntilVisible();
        return errorMessageForFirstAndLastName.isDisplayed();
    } catch (Exception e) {
        return false;
    }
}
}