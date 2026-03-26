package steps;

import net.thucydides.core.annotations.Step;
import pages.ContactsPage;

import static org.junit.Assert.*;

public class ContactSteps {

    ContactsPage contactsPage;

    // ================= CREATE =================

    @Step("User creates a new contact")
    public void create_new_contact() {
        contactsPage.navigateToContacts();
        contactsPage.clickCreateButton();
        contactsPage.createNewContacts();
        contactsPage.clickonSave();
    }

    @Step("Verify contact is displayed")
    public void verify_contact_displayed() {
        contactsPage.navigateToContacts();
        assertTrue(contactsPage.validateNameInContactsPage());
    }

    // ================= DELETE =================

    @Step("User deletes contact")
    public void delete_contact() {
        contactsPage.navigateToContacts();
        contactsPage.deleteContactByName();
    }

    @Step("Verify contact is NOT displayed")
    public void verify_contact_not_displayed() {
        assertFalse(contactsPage.validateNameInContactsPage());
    }

    // ================= EDIT =================

    @Step("User updates contact")
    public void update_contact() {
        contactsPage.navigateToContacts();
        contactsPage.clickEditContact();
        contactsPage.editContactDetails();
        contactsPage.clickonSave();
    }

    @Step("Verify updated contact details")
    public void verify_updated_contact() {
        contactsPage.navigateToContacts();
        assertTrue(contactsPage.validateUpdatedContactDetails());
    }

    // ================= VALIDATION =================

    @Step("Enter long first and last name")
    public void enter_long_names() {
        contactsPage.navigateToContacts();
        contactsPage.clickCreateButton();
        contactsPage.enterFirstAndLastNameWithMoreThan80Characters();
        contactsPage.clickonSave();
    }

    @Step("Validate error message")
    public void validate_error_message() {
        assertTrue(contactsPage.validateErrorMessageForFirstNameAndLastName());
    }
}