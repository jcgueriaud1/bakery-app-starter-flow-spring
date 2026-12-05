package com.vaadin.starter.bakery.testbench;

import java.util.Random;

import static com.vaadin.testing.unified.assertion.UnifiedAssertions.assertThat;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.springframework.security.test.context.support.WithUserDetails;
import org.junit.jupiter.api.Test;

import com.vaadin.flow.component.textfield.testbench.EmailFieldElement;
import com.vaadin.flow.component.textfield.testbench.PasswordFieldElement;
import com.vaadin.starter.bakery.testbench.elements.ui.StorefrontViewElement;
import com.vaadin.starter.bakery.testbench.elements.ui.UsersViewElement;
import com.vaadin.testing.unified.RequiresTestingTool;
import com.vaadin.testing.unified.TestingTool;
import com.vaadin.testing.unified.UnifiedPage;
import com.vaadin.testing.unified.Viewport;
import com.vaadin.starter.bakery.ui.views.storefront.StorefrontView;
import com.vaadin.testing.unified.component.UnifiedLink;
import com.vaadin.testing.unified.component.UnifiedTabs;

import org.junit.jupiter.api.parallel.Isolated;

@Isolated
public class UsersViewIT extends AbstractIT<UsersViewElement> {

	private static Random r = new Random();

	@Override
	protected UsersViewElement openView(UnifiedPage page) {
		// Escape Hatch kept: the tests using openView stay on Selenium (Crud), where the form is how they sign in
		// Escape Hatch kept: LoginViewElement signs in through the form, which posts to Spring Security's /login
		StorefrontViewElement storefront = openLoginView(page).login("admin@vaadin.com", "admin");
		// Escape Hatch kept: the menu returns the TestBench page object the Selenium-only Crud tests go on with
		return storefront.getMenu().navigateToUsers();
	}

	@Test
	@RequiresTestingTool(TestingTool.SELENIUM)
	@Viewport(width = 1024, height = 800)
	@DisplayName("A user's password is only changed when a valid one is given")
	public void updatePassword(UnifiedPage page) throws Exception {
		UsersViewElement usersView = openView(page);

		// Escape Hatch kept: the test stays on Selenium: it opens, saves, cancels or deletes through the Crud's own edit column and editor buttons, whose events vaadin-crud fires in the browser (on Browserless they do nothing; no UnifiedCrud Wrapper)
		Assertions.assertFalse(usersView.getCrud().isEditorOpen());

		String uniqueEmail = "e" + r.nextInt() + "@vaadin.com";

		createUser(usersView, uniqueEmail, "Paul", "Irwin", "Vaadin10", "baker");

		// Escape Hatch kept: the test stays on Selenium: it opens, saves, cancels or deletes through the Crud's own edit column and editor buttons, whose events vaadin-crud fires in the browser (on Browserless they do nothing; no UnifiedCrud Wrapper)
		int rowNum = usersView.getCrud().getGrid().getCell(uniqueEmail).getRow();
		// Escape Hatch kept: the test stays on Selenium: it opens, saves, cancels or deletes through the Crud's own edit column and editor buttons, whose events vaadin-crud fires in the browser (on Browserless they do nothing; no UnifiedCrud Wrapper)
		usersView.openRowForEditing(rowNum);

		// Escape Hatch kept: the test stays on Selenium: it opens, saves, cancels or deletes through the Crud's own edit column and editor buttons, whose events vaadin-crud fires in the browser (on Browserless they do nothing; no UnifiedCrud Wrapper)
		Assertions.assertTrue(usersView.getCrud().isEditorOpen());

		// Escape Hatch kept: the test stays on Selenium: it opens, saves, cancels or deletes through the Crud's own edit column and editor buttons, whose events vaadin-crud fires in the browser (on Browserless they do nothing; no UnifiedCrud Wrapper)
		Assertions.assertTrue(usersView.getCrud().isEditorOpen());

		// When opening form the password value must be always empty
		// Escape Hatch kept: the test stays on Selenium: it opens, saves, cancels or deletes through the Crud's own edit column and editor buttons, whose events vaadin-crud fires in the browser (on Browserless they do nothing; no UnifiedCrud Wrapper)
		PasswordFieldElement password = usersView.getPasswordField();
		Assertions.assertEquals("", password.getValue());

		// Saving any field without changing password should save and close
		// Escape Hatch kept: the test stays on Selenium: it opens, saves, cancels or deletes through the Crud's own edit column and editor buttons, whose events vaadin-crud fires in the browser (on Browserless they do nothing; no UnifiedCrud Wrapper)
		EmailFieldElement emailField = usersView.getEmailField();
		String newEmail = "foo" + r.nextInt() + "@bar.com";
		emailField.setValue(newEmail);

		// Escape Hatch kept: the test stays on Selenium: it opens, saves, cancels or deletes through the Crud's own edit column and editor buttons, whose events vaadin-crud fires in the browser (on Browserless they do nothing; no UnifiedCrud Wrapper)
		usersView.getCrud().getEditorSaveButton().click();
		// Escape Hatch kept: the test stays on Selenium: it opens, saves, cancels or deletes through the Crud's own edit column and editor buttons, whose events vaadin-crud fires in the browser (on Browserless they do nothing; no UnifiedCrud Wrapper)
		Assertions.assertFalse(usersView.getCrud().isEditorOpen());

		// Invalid password prevents closing form
		// Escape Hatch kept: the test stays on Selenium: it opens, saves, cancels or deletes through the Crud's own edit column and editor buttons, whose events vaadin-crud fires in the browser (on Browserless they do nothing; no UnifiedCrud Wrapper)
		rowNum = usersView.getCrud().getGrid().getCell(newEmail).getRow();
		// Escape Hatch kept: the test stays on Selenium: it opens, saves, cancels or deletes through the Crud's own edit column and editor buttons, whose events vaadin-crud fires in the browser (on Browserless they do nothing; no UnifiedCrud Wrapper)
		usersView.openRowForEditing(rowNum);

		// Escape Hatch kept: the test stays on Selenium: it opens, saves, cancels or deletes through the Crud's own edit column and editor buttons, whose events vaadin-crud fires in the browser (on Browserless they do nothing; no UnifiedCrud Wrapper)
		emailField = usersView.getEmailField(); // Requery email field.
		// Escape Hatch kept: the test stays on Selenium: it opens, saves, cancels or deletes through the Crud's own edit column and editor buttons, whose events vaadin-crud fires in the browser (on Browserless they do nothing; no UnifiedCrud Wrapper)
		password = usersView.getPasswordField(); // Requery password field.

		emailField.setValue(uniqueEmail);
		password.setValue("123");

		// Escape Hatch kept: the test stays on Selenium: it opens, saves, cancels or deletes through the Crud's own edit column and editor buttons, whose events vaadin-crud fires in the browser (on Browserless they do nothing; no UnifiedCrud Wrapper)
		usersView.getCrud().getEditorSaveButton().click();

		// Escape Hatch kept: the test stays on Selenium: it opens, saves, cancels or deletes through the Crud's own edit column and editor buttons, whose events vaadin-crud fires in the browser (on Browserless they do nothing; no UnifiedCrud Wrapper)
		Assertions.assertTrue(usersView.getCrud().isEditorOpen());

		// Escape Hatch kept: the test stays on Selenium: it opens, saves, cancels or deletes through the Crud's own edit column and editor buttons, whose events vaadin-crud fires in the browser (on Browserless they do nothing; no UnifiedCrud Wrapper)
		password = usersView.getPasswordField(); // Requery password field.

		// Good password
		password.setValue("Abc123");
		// Escape Hatch kept: the test stays on Selenium: it opens, saves, cancels or deletes through the Crud's own edit column and editor buttons, whose events vaadin-crud fires in the browser (on Browserless they do nothing; no UnifiedCrud Wrapper)
		usersView.getCrud().getEditorSaveButton().click();
		// Escape Hatch kept: the test stays on Selenium: it opens, saves, cancels or deletes through the Crud's own edit column and editor buttons, whose events vaadin-crud fires in the browser (on Browserless they do nothing; no UnifiedCrud Wrapper)
		Assertions.assertFalse(usersView.getCrud().isEditorOpen());

		// When reopening the form password field must be empty.
		// Escape Hatch kept: the test stays on Selenium: it opens, saves, cancels or deletes through the Crud's own edit column and editor buttons, whose events vaadin-crud fires in the browser (on Browserless they do nothing; no UnifiedCrud Wrapper)
		rowNum = usersView.getCrud().getGrid().getCell(uniqueEmail).getRow();
		// Escape Hatch kept: the test stays on Selenium: it opens, saves, cancels or deletes through the Crud's own edit column and editor buttons, whose events vaadin-crud fires in the browser (on Browserless they do nothing; no UnifiedCrud Wrapper)
		usersView.openRowForEditing(rowNum);

		// Escape Hatch kept: the test stays on Selenium: it opens, saves, cancels or deletes through the Crud's own edit column and editor buttons, whose events vaadin-crud fires in the browser (on Browserless they do nothing; no UnifiedCrud Wrapper)
		password = usersView.getPasswordField(); // Requery password field.
		Assertions.assertEquals("", password.getDomProperty("value"));
	}

	private void createUser(UsersViewElement usersView, String email, String firstName, String lastName,
			String password, String role) {
		usersView.getSearchBar().getCreateNewButton().click();
		Assertions.assertTrue(usersView.getCrud().isEditorOpen());

		usersView.getEmailField().setValue(email);
		usersView.getFirstName().setValue(firstName);
		usersView.getLastName().setValue(lastName);
		usersView.getPasswordField().setValue(password);

		usersView.getRole().selectByText(role);

		usersView.getCrud().getEditorSaveButton().click();
		Assertions.assertFalse(usersView.getCrud().isEditorOpen());
	}

	@Test
	@RequiresTestingTool(TestingTool.SELENIUM)
	@Viewport(width = 1024, height = 800)
	@DisplayName("Editing a locked user leaves it in place")
	public void tryToUpdateLockedEntity(UnifiedPage unifiedPage) throws Exception {
		UsersViewElement page = openView(unifiedPage);

		// Escape Hatch kept: the test stays on Selenium: it opens, saves, cancels or deletes through the Crud's own edit column and editor buttons, whose events vaadin-crud fires in the browser (on Browserless they do nothing; no UnifiedCrud Wrapper)
		int rowNum = page.getCrud().getGrid().getCell("barista@vaadin.com").getRow();
		// Escape Hatch kept: the test stays on Selenium: it opens, saves, cancels or deletes through the Crud's own edit column and editor buttons, whose events vaadin-crud fires in the browser (on Browserless they do nothing; no UnifiedCrud Wrapper)
		page.openRowForEditing(rowNum);

		// Escape Hatch kept: the test stays on Selenium: it opens, saves, cancels or deletes through the Crud's own edit column and editor buttons, whose events vaadin-crud fires in the browser (on Browserless they do nothing; no UnifiedCrud Wrapper)
		PasswordFieldElement field = page.getPasswordField();
		field.setValue("Abc123");
		// Escape Hatch kept: the test stays on Selenium: it opens, saves, cancels or deletes through the Crud's own edit column and editor buttons, whose events vaadin-crud fires in the browser (on Browserless they do nothing; no UnifiedCrud Wrapper)
		page.getEmailField().setValue("barista123@vaadin.com");
		// Escape Hatch kept: the test stays on Selenium: it opens, saves, cancels or deletes through the Crud's own edit column and editor buttons, whose events vaadin-crud fires in the browser (on Browserless they do nothing; no UnifiedCrud Wrapper)
		page.getCrud().getEditorSaveButton().click();

		// Escape Hatch kept: the test stays on Selenium: it opens, saves, cancels or deletes through the Crud's own edit column and editor buttons, whose events vaadin-crud fires in the browser (on Browserless they do nothing; no UnifiedCrud Wrapper)
		Assertions.assertEquals(rowNum, page.getCrud().getGrid().getCell("barista@vaadin.com").getRow());
	}

	@Test
	@RequiresTestingTool(TestingTool.SELENIUM)
	@Viewport(width = 1024, height = 800)
	@DisplayName("Deleting a locked user leaves it in place")
	public void tryToDeleteLockedEntity(UnifiedPage unifiedPage) throws Exception {
		UsersViewElement page = openView(unifiedPage);

		// Escape Hatch kept: the test stays on Selenium: it opens, saves, cancels or deletes through the Crud's own edit column and editor buttons, whose events vaadin-crud fires in the browser (on Browserless they do nothing; no UnifiedCrud Wrapper)
		int rowNum = page.getCrud().getGrid().getCell("barista@vaadin.com").getRow();
		// Escape Hatch kept: the test stays on Selenium: it opens, saves, cancels or deletes through the Crud's own edit column and editor buttons, whose events vaadin-crud fires in the browser (on Browserless they do nothing; no UnifiedCrud Wrapper)
		page.openRowForEditing(rowNum);

		// Escape Hatch kept: the test stays on Selenium: it opens, saves, cancels or deletes through the Crud's own edit column and editor buttons, whose events vaadin-crud fires in the browser (on Browserless they do nothing; no UnifiedCrud Wrapper)
		Assertions.assertTrue(page.getCrud().isEditorOpen());

		// Escape Hatch kept: the test stays on Selenium: it opens, saves, cancels or deletes through the Crud's own edit column and editor buttons, whose events vaadin-crud fires in the browser (on Browserless they do nothing; no UnifiedCrud Wrapper)
		page.getCrud().getEditorDeleteButton().click();
		// Escape Hatch kept: the test stays on Selenium: it opens, saves, cancels or deletes through the Crud's own edit column and editor buttons, whose events vaadin-crud fires in the browser (on Browserless they do nothing; no UnifiedCrud Wrapper)
		page.getDeleteConfirmDialog().getConfirmButton().click();

		// Escape Hatch kept: the test stays on Selenium: it opens, saves, cancels or deletes through the Crud's own edit column and editor buttons, whose events vaadin-crud fires in the browser (on Browserless they do nothing; no UnifiedCrud Wrapper)
		Assertions.assertEquals(rowNum, page.getCrud().getGrid().getCell("barista@vaadin.com").getRow());
	}

	@Test
	@RequiresTestingTool(TestingTool.SELENIUM)
	@Viewport(width = 1024, height = 800)
	@DisplayName("Cancelling a changed new user asks to discard changes")
	public void testCancelConfirmationMessage(UnifiedPage unifiedPage) throws Exception {
		UsersViewElement page = openView(unifiedPage);
		// Escape Hatch kept: the test stays on Selenium: it opens, saves, cancels or deletes through the Crud's own edit column and editor buttons, whose events vaadin-crud fires in the browser (on Browserless they do nothing; no UnifiedCrud Wrapper)
		page.getSearchBar().getCreateNewButton().click();
		// Escape Hatch kept: the test stays on Selenium: it opens, saves, cancels or deletes through the Crud's own edit column and editor buttons, whose events vaadin-crud fires in the browser (on Browserless they do nothing; no UnifiedCrud Wrapper)
		page.getFirstName().setValue("Some name");
		// Escape Hatch kept: the test stays on Selenium: it opens, saves, cancels or deletes through the Crud's own edit column and editor buttons, whose events vaadin-crud fires in the browser (on Browserless they do nothing; no UnifiedCrud Wrapper)
		page.getCrud().getEditorCancelButton().click();

		// Escape Hatch kept: the test stays on Selenium: it opens, saves, cancels or deletes through the Crud's own edit column and editor buttons, whose events vaadin-crud fires in the browser (on Browserless they do nothing; no UnifiedCrud Wrapper)
		Assertions.assertEquals(page.getDiscardConfirmDialog().getHeaderText(), "Discard changes");
	}

	@Test
	@WithUserDetails("barista@vaadin.com")
	@DisplayName("A barista sees no Users tab and gets the not-found page at /users")
	public void accessDenied(UnifiedPage page) throws Exception {
		// given
		page.navigate(StorefrontView.class);
		assertThat(page.find(UnifiedTabs.class)).hasTabs("Storefront", "Dashboard", "Logout");

		// when
		page.navigate("users");

		// then
		assertThat(page.find(UnifiedLink.class).withText("Go to the front page.")).isVisible();
	}
}
