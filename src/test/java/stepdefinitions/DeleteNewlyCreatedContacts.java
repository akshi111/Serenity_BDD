//package stepdefinitions;
//
//import io.cucumber.java.en.When;
//import org.junit.Assert;
//
//import io.cucumber.java.en.And;
//import io.cucumber.java.en.Then;
//import pages.ContactsPage;
//
//public class DeleteNewlyCreatedContacts {
//
//    ContactsPage contactsPage;
//    @When("User deletes the contact")
//    public void user_deletes_the_contact() {
//        contactsPage = new ContactsPage(Hooks.driver);
//        contactsPage.navigateToContacts();
//        Assert.assertTrue(contactsPage.validateNameInContactsPage());
//        contactsPage.deleteContactByName();
//    }
//
//    @Then("Contact should not be displayed")
//    public void contact_should_not_be_displayed() {
//        Assert.assertFalse(contactsPage.validateNameInContactsPage());
//    }
///*
//	@And("User searches for the created contact")
//	public void user_searches_for_the_created_contact() {
//		contactsPage = new ContactsPage(Hooks.driver);
//		Assert.assertTrue(contactsPage.validateNameInContactsPage());
//	}
//
//	@Then("User deletes the created contact")
//	public void user_deletes_the_created_contact() {
//		contactsPage.deleteContactByName();
//	}
//
//	@Then("Contact should not be displayed in Contacts page")
//	public void contact_should_not_be_displayed_in_contacts_page() {
//		Assert.assertFalse(contactsPage.validateNameInContactsPage());
//	}
//	*/
//
//}
