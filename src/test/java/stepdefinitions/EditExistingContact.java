//package stepdefinitions;
//
//import io.cucumber.java.en.When;
//import org.junit.Assert;
//
//import io.cucumber.java.en.And;
//import io.cucumber.java.en.Then;
//import pages.ContactsPage;
//
//public class EditExistingContact {
//
//    ContactsPage contactsPage;
//
//    @When("User updates a contact")
//    public void user_updates_a_contact() {
//        contactsPage = new ContactsPage(Hooks.driver);
//        contactsPage.navigateToContacts();
//        contactsPage.searchContact();
//    }
//
//    @Then("Updated contact should be displayed")
//    public void updated_contact_should_be_displayed() {
//        contactsPage.clickEditContact();
//        contactsPage.editContactDetails();
//        contactsPage.clickonSave();
//        contactsPage.contactNameIcon();
//        contactsPage.navigateToContacts();
//        Assert.assertTrue(contactsPage.validateUpdatedContactDetails());
//    }
//
///*
//	@And("User searches for the contact")
//	public void user_searches_for_the_contact() {
//		contactsPage = new ContactsPage(Hooks.driver);
//		contactsPage.searchContact();
//	}
//	@And("User clicks on Edit button for the contact")
//	public void user_clicks_on_edit_button_for_the_contact() {
//	    contactsPage.clickEditContact();
//	}
//	@And("User updates the contact details")
//	public void user_updates_the_contact_details() {
//	    contactsPage.editContactDetails();
//	}
//	@Then("Updated contact details should be displayed")
//	public void updated_contact_details_should_be_displayed() {
//	    contactsPage.contactNameIcon();
//		contactsPage.navigateToContacts();
//		Assert.assertTrue(contactsPage.validateUpdatedContactDetails());
//	}
//
//*/
//
//
//}
