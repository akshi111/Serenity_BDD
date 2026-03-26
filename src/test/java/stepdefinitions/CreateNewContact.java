package stepdefinitions;

import net.thucydides.core.annotations.Steps;
import steps.ContactSteps;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class CreateNewContact {

    @Steps
    ContactSteps contactSteps;

    // ================= CREATE =================

    @When("User creates a new contact")
    public void user_creates_a_new_contact() {
        contactSteps.create_new_contact();
    }

    @Then("Contact should be displayed in Contacts page")
    public void contact_should_be_displayed_in_contacts_page() {
        contactSteps.verify_contact_displayed();
    }

    // ================= DELETE =================

    @When("User deletes the contact")
    public void user_deletes_the_contact() {
        contactSteps.delete_contact();
    }

    @Then("Contact should not be displayed")
    public void contact_should_not_be_displayed() {
        contactSteps.verify_contact_not_displayed();
    }

    // ================= EDIT =================

    @When("User updates a contact")
    public void user_updates_a_contact() {
        contactSteps.update_contact();
    }

    @Then("Updated contact should be displayed")
    public void updated_contact_should_be_displayed() {
        contactSteps.verify_updated_contact();
    }

    // ================= VALIDATION =================

    @When("User enters FirstName and LastName with more than 81 characters")
    public void user_enters_long_names() {
        contactSteps.enter_long_names();
    }

    @Then("validate the message should be displayed")
    public void validate_message_should_be_displayed() {
        contactSteps.validate_error_message();
    }
}