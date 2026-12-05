package com.vaadin.starter.bakery.testbench;

import java.util.Random;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import com.vaadin.flow.component.button.testbench.ButtonElement;
import com.vaadin.flow.component.notification.testbench.NotificationElement;
import com.vaadin.flow.component.textfield.testbench.TextFieldElement;
import com.vaadin.starter.bakery.testbench.elements.components.OrderCardElement;
import com.vaadin.starter.bakery.testbench.elements.ui.OrderItemEditorElement;
import com.vaadin.starter.bakery.testbench.elements.ui.StorefrontViewElement;
import com.vaadin.starter.bakery.testbench.elements.ui.StorefrontViewElement.OrderEditorElement;
import com.vaadin.starter.bakery.testbench.elements.ui.UsersViewElement;
import com.vaadin.testing.unified.RequiresTestingTool;
import com.vaadin.testing.unified.TestingTool;
import com.vaadin.testing.unified.UnifiedPage;
import com.vaadin.testing.unified.Viewport;
import com.vaadin.testing.unified.selenium.TestBenchEscapeHatch;

@Viewport(width = 1024, height = 800)
public class StorefrontViewIT extends AbstractIT<StorefrontViewElement> {

	@Override
	protected StorefrontViewElement openView(UnifiedPage page) {
		// Escape Hatch kept: every test of this class stays on Selenium (order cards), where the form is how it signs in
		// Escape Hatch kept: LoginViewElement signs in through the form, which posts to Spring Security's /login
		return openLoginView(page).login("admin@vaadin.com", "admin");
	}

	@Test
	@Disabled
	@RequiresTestingTool(TestingTool.SELENIUM)
	@DisplayName("Adding one item to an order updates its card")
	public void editOrder(UnifiedPage page) throws Exception {
		TestBenchEscapeHatch testBench = TestBenchEscapeHatch.of(page);
		StorefrontViewElement storefrontPage = openView(page);

		int orderIndex = 1;

		OrderCardElement order = storefrontPage.getOrderCard(orderIndex);
		Assertions.assertNotNull(order);
		// Escape Hatch kept: an order card is drawn by the grid's LitRenderer (OrderCard.getTemplate()), whose markup and cardClick function exist only in a browser
		int initialCount = Integer.parseInt(order.getGoodsCount(0));

		// Escape Hatch kept: an order card is drawn by the grid's LitRenderer (OrderCard.getTemplate()), whose markup and cardClick function exist only in a browser
		order.click();
		ButtonElement editBtn = storefrontPage.getOrderDetails().getEditButton();
		editBtn.click();
		// Escape Hatch kept: the test is @Disabled and stays on Selenium (order cards); a Unified form would be assertThat(page).hasPathMatching("storefront/\\d+/edit")
		testBench.waitUntil(driver -> driver.getCurrentUrl().matches("^(.+)\\/(storefront)\\/[0-9]+\\/(edit)$"));

		OrderEditorElement orderEditor = storefrontPage.getOrderEditor();
		orderEditor.getOrderItemEditor(0).clickAmountFieldPlus();

		orderEditor.review();
		storefrontPage.getOrderDetails().getSaveButton().click();

		// Escape Hatch kept: the test is @Disabled and stays on Selenium (order cards); a Unified form would be assertThat(page.find(UnifiedNotification.class)).hasTextContaining("was updated")
		NotificationElement notification = testBench.$(NotificationElement.class).last();
		Assertions.assertTrue(notification.getText().contains("was updated"));

		order = storefrontPage.getOrderCard(orderIndex);
		Assertions.assertNotNull(order);
		// Escape Hatch kept: an order card is drawn by the grid's LitRenderer (OrderCard.getTemplate()), whose markup and cardClick function exist only in a browser
		int currentCount = Integer.parseInt(order.getGoodsCount(0));
		Assertions.assertEquals(initialCount + 1, currentCount);

	}

	@Test
	@RequiresTestingTool(TestingTool.SELENIUM)
	@DisplayName("The new order and order details dialogs open and close, also after visiting Users")
	public void testDialogs(UnifiedPage page) throws Exception {
		StorefrontViewElement storefrontPage = openView(page);
		openAllDialogs(storefrontPage);

		// Escape Hatch kept: the test stays on Selenium (order cards in openAllDialogs), and the menu returns the TestBench page objects it goes on with
		UsersViewElement usersPage = storefrontPage.getMenu().navigateToUsers();
		// Escape Hatch kept: the test stays on Selenium (order cards in openAllDialogs), and the menu returns the TestBench page objects it goes on with
		storefrontPage = usersPage.getMenu().navigateToStorefront();

		openAllDialogs(storefrontPage);
	}

	private void openAllDialogs(StorefrontViewElement storefrontPage) {
		storefrontPage.getSearchBar().getCreateNewButton().click();
		Assertions.assertTrue(storefrontPage.getDialog().get().isOpen());
		storefrontPage.getOrderEditor().cancel();
		Assertions.assertFalse(storefrontPage.getDialog().get().isOpen());

		storefrontPage.getSearchBar().getCreateNewButton().click();
		Assertions.assertTrue(storefrontPage.getDialog().get().isOpen());

		storefrontPage.getOrderEditor().cancel();
		Assertions.assertFalse(storefrontPage.getDialog().get().isOpen());

		OrderCardElement order = storefrontPage.getOrderCard(0);
		Assertions.assertNotNull(order);
		order.click();

		Assertions.assertTrue(storefrontPage.getOrderDetails().isDisplayed());

		storefrontPage.getOrderDetails().getCancelButton().click();
		Assertions.assertFalse(storefrontPage.getDialog().get().isOpen());
	}

	@Test
	@RequiresTestingTool(TestingTool.SELENIUM)
	@DisplayName("The order editor's text fields show length and required errors")
	public void testTextFieldValidation(UnifiedPage page) throws Exception {
		StorefrontViewElement storefrontPage = openView(page);

		int orderIndex = new Random().nextInt(10);

		OrderCardElement order = storefrontPage.getOrderCard(orderIndex);
		Assertions.assertNotNull(order);
		// Escape Hatch kept: an order card is drawn by the grid's LitRenderer (OrderCard.getTemplate()), whose markup and cardClick function exist only in a browser
		order.click();

		ButtonElement editBtn = storefrontPage.getOrderDetails().getEditButton();
		editBtn.click();

		OrderEditorElement orderEditor = storefrontPage.getOrderEditor();
		TextFieldElement customerNameField = orderEditor.getCustomerNameField();
		testFieldOverflow(customerNameField);
		testClearRequiredField(customerNameField);
		testFieldOverflow(orderEditor.getCustomerDetailsField());

		OrderItemEditorElement firstOrderItemEditor = orderEditor.getOrderItemEditor(0);
		testFieldOverflow(firstOrderItemEditor.getCommentField());
	}

	private void testFieldOverflow(TextFieldElement textFieldElement) {
		textFieldElement.setValue(IntStream.range(0, 256).mapToObj(i -> "A").collect(Collectors.joining()));
		String msg = getErrorMessage(textFieldElement);
		Assertions.assertTrue(msg.matches("(maximum length is 255 characters|size must be between 0 and 255)"));
	}

	private void testClearRequiredField(TextFieldElement textFieldElement) {
		textFieldElement.setValue("");
		Assertions.assertEquals("must not be blank", getErrorMessage(textFieldElement));
	}

	private String getErrorMessage(TextFieldElement textFieldElement) {
		return textFieldElement.getPropertyString("errorMessage");
	}
}
