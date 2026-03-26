//package stepdefinitions;
//
//import org.junit.Assert;
//
//import io.cucumber.java.en.And;
//import io.cucumber.java.en.Then;
//import pages.ContactsPage;
//
//public class ContactFieldValidationSteps {
//    ContactsPage contactsPage;
//
//    @And("User enters FirstName and LastName with more than {int} characters")
//    public void user_enters_first_name_and_last_name_with_more_than_characters(Integer int1) {
//        contactsPage = new ContactsPage(Hooks.driver);
//        contactsPage.navigateToContacts();
//        contactsPage.clickCreateButton();
//        contactsPage.enterFirstAndLastNameWithMoreThan80Characters();
//        contactsPage.clickonSave();
//
//    }
//    @Then("validate the message should be displayed")
//    public void validate_the_message_should_be_displayed() {
//        Assert.assertTrue(contactsPage.validateErrorMessageForFirstNameAndLastName());
//    }
//
//
//
//
//}
