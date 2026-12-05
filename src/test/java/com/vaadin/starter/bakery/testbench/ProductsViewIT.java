package com.vaadin.starter.bakery.testbench;

import java.util.Random;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.support.ui.ExpectedCondition;

import com.vaadin.flow.component.grid.testbench.GridElement;
import com.vaadin.flow.component.grid.testbench.GridTHTDElement;
import com.vaadin.flow.component.textfield.testbench.TextFieldElement;
import com.vaadin.starter.bakery.testbench.elements.ui.ProductsViewElement;
import com.vaadin.starter.bakery.testbench.elements.ui.StorefrontViewElement;
import com.vaadin.testing.unified.RequiresTestingTool;
import com.vaadin.testing.unified.TestingTool;
import com.vaadin.testing.unified.UnifiedPage;
import com.vaadin.testing.unified.Viewport;
import com.vaadin.testing.unified.selenium.TestBenchEscapeHatch;

@Viewport(width = 1024, height = 800)
public class ProductsViewIT extends AbstractIT<ProductsViewElement> {

	private static Random r = new Random();

	@Override
	protected ProductsViewElement openView(UnifiedPage page) {
		// Escape Hatch kept: the tests using openView stay on Selenium (Crud), where the form is how they sign in
		// Escape Hatch kept: LoginViewElement signs in through the form, which posts to Spring Security's /login
		StorefrontViewElement storefront = openLoginView(page).login("admin@vaadin.com", "admin");
		// Escape Hatch kept: the menu returns the TestBench page object the Selenium-only Crud tests go on with
		return storefront.getMenu().navigateToProducts();
	}

	@Test
	@RequiresTestingTool(TestingTool.SELENIUM)
	@DisplayName("A new product can be renamed twice and keeps its row")
	public void editProductTwice(UnifiedPage page) throws Exception {
		ProductsViewElement productsPage = openView(page);

		String uniqueName = "Unique cake name " + r.nextInt();
		String initialPrice = "98.76";
		int rowNum = createProduct(page, productsPage, uniqueName, initialPrice);
		// Escape Hatch kept: the test stays on Selenium: it opens, saves, cancels or deletes through the Crud's own edit column and editor buttons, whose events vaadin-crud fires in the browser (on Browserless they do nothing; no UnifiedCrud Wrapper)
		productsPage.openRowForEditing(rowNum);

		// Escape Hatch kept: the test stays on Selenium: it opens, saves, cancels or deletes through the Crud's own edit column and editor buttons, whose events vaadin-crud fires in the browser (on Browserless they do nothing; no UnifiedCrud Wrapper)
		Assertions.assertTrue(productsPage.getCrud().isEditorOpen());
		String newValue = "New " + uniqueName;
		// Escape Hatch kept: the test stays on Selenium: it opens, saves, cancels or deletes through the Crud's own edit column and editor buttons, whose events vaadin-crud fires in the browser (on Browserless they do nothing; no UnifiedCrud Wrapper)
		TextFieldElement nameField = productsPage.getProductName();
		nameField.setValue(newValue);

		// Escape Hatch kept: the test stays on Selenium: it opens, saves, cancels or deletes through the Crud's own edit column and editor buttons, whose events vaadin-crud fires in the browser (on Browserless they do nothing; no UnifiedCrud Wrapper)
		productsPage.getCrud().getEditorSaveButton().click();
		// Escape Hatch kept: the test stays on Selenium: it opens, saves, cancels or deletes through the Crud's own edit column and editor buttons, whose events vaadin-crud fires in the browser (on Browserless they do nothing; no UnifiedCrud Wrapper)
		Assertions.assertFalse(productsPage.getCrud().isEditorOpen());
		// Escape Hatch kept: the test stays on Selenium: it opens, saves, cancels or deletes through the Crud's own edit column and editor buttons, whose events vaadin-crud fires in the browser (on Browserless they do nothing; no UnifiedCrud Wrapper)
		GridElement grid = productsPage.getCrud().getGrid();
		Assertions.assertEquals(rowNum, grid.getCell(newValue).getRow());

		// Escape Hatch kept: the test stays on Selenium: it opens, saves, cancels or deletes through the Crud's own edit column and editor buttons, whose events vaadin-crud fires in the browser (on Browserless they do nothing; no UnifiedCrud Wrapper)
		productsPage.openRowForEditing(rowNum);
		newValue = "The " + newValue;
		// Escape Hatch kept: the test stays on Selenium: it opens, saves, cancels or deletes through the Crud's own edit column and editor buttons, whose events vaadin-crud fires in the browser (on Browserless they do nothing; no UnifiedCrud Wrapper)
		nameField = productsPage.getProductName();
		nameField.setValue(newValue);

		// Escape Hatch kept: the test stays on Selenium: it opens, saves, cancels or deletes through the Crud's own edit column and editor buttons, whose events vaadin-crud fires in the browser (on Browserless they do nothing; no UnifiedCrud Wrapper)
		productsPage.getCrud().getEditorSaveButton().click();
		// Escape Hatch kept: the test stays on Selenium: it opens, saves, cancels or deletes through the Crud's own edit column and editor buttons, whose events vaadin-crud fires in the browser (on Browserless they do nothing; no UnifiedCrud Wrapper)
		Assertions.assertFalse(productsPage.getCrud().isEditorOpen());
		Assertions.assertEquals(rowNum, grid.getCell(newValue).getRow());
	}

	@Test
	@RequiresTestingTool(TestingTool.SELENIUM)
	@DisplayName("A product's price can be edited and saved")
	public void editProduct(UnifiedPage page) throws Exception {
		TestBenchEscapeHatch testBench = TestBenchEscapeHatch.of(page);
		ProductsViewElement productsPage = openView(page);

		// Escape Hatch kept: the test stays on Selenium (Crud); a Unified form would be assertThat(page).hasPath(..) / hasPathMatching("products/\\d+")
		String url = testBench.getDriver().getCurrentUrl();

		String uniqueName = "Unique cake name " + r.nextInt();
		String initialPrice = "98.76";
		int rowIndex = createProduct(page, productsPage, uniqueName, initialPrice);

		// Escape Hatch kept: the test stays on Selenium: it opens, saves, cancels or deletes through the Crud's own edit column and editor buttons, whose events vaadin-crud fires in the browser (on Browserless they do nothing; no UnifiedCrud Wrapper)
		productsPage.openRowForEditing(rowIndex);
		// Escape Hatch kept: the test stays on Selenium (Crud); a Unified form would be assertThat(page).hasPath(..) / hasPathMatching("products/\\d+")
		Assertions.assertTrue(testBench.getDriver().getCurrentUrl().length() > url.length());

		// Escape Hatch kept: the test stays on Selenium: it opens, saves, cancels or deletes through the Crud's own edit column and editor buttons, whose events vaadin-crud fires in the browser (on Browserless they do nothing; no UnifiedCrud Wrapper)
		Assertions.assertTrue(productsPage.getCrud().isEditorOpen());

		// Escape Hatch kept: the test stays on Selenium: it opens, saves, cancels or deletes through the Crud's own edit column and editor buttons, whose events vaadin-crud fires in the browser (on Browserless they do nothing; no UnifiedCrud Wrapper)
		TextFieldElement price = productsPage.getPrice();
		Assertions.assertEquals(initialPrice, price.getValue());

		price.setValue("123.45");

		// Escape Hatch kept: the test stays on Selenium: it opens, saves, cancels or deletes through the Crud's own edit column and editor buttons, whose events vaadin-crud fires in the browser (on Browserless they do nothing; no UnifiedCrud Wrapper)
		productsPage.getCrud().getEditorSaveButton().click();

		// Escape Hatch kept: the test stays on Selenium: it opens, saves, cancels or deletes through the Crud's own edit column and editor buttons, whose events vaadin-crud fires in the browser (on Browserless they do nothing; no UnifiedCrud Wrapper)
		Assertions.assertFalse(productsPage.getCrud().isEditorOpen());

		// Escape Hatch kept: the test stays on Selenium (Crud); a Unified form would be assertThat(page).hasPath(..) / hasPathMatching("products/\\d+")
		Assertions.assertTrue(testBench.getDriver().getCurrentUrl().endsWith("products"));

		// Escape Hatch kept: the test stays on Selenium: it opens, saves, cancels or deletes through the Crud's own edit column and editor buttons, whose events vaadin-crud fires in the browser (on Browserless they do nothing; no UnifiedCrud Wrapper)
		productsPage.openRowForEditing(rowIndex);

		// Escape Hatch kept: the test stays on Selenium: it opens, saves, cancels or deletes through the Crud's own edit column and editor buttons, whose events vaadin-crud fires in the browser (on Browserless they do nothing; no UnifiedCrud Wrapper)
		price = productsPage.getPrice(); // Requery the price element.
		Assertions.assertEquals("123.45", price.getValue());

		// Return initial value
		price.setValue(initialPrice);

		// Escape Hatch kept: the test stays on Selenium: it opens, saves, cancels or deletes through the Crud's own edit column and editor buttons, whose events vaadin-crud fires in the browser (on Browserless they do nothing; no UnifiedCrud Wrapper)
		productsPage.getCrud().getEditorSaveButton().click();
		// Escape Hatch kept: the test stays on Selenium: it opens, saves, cancels or deletes through the Crud's own edit column and editor buttons, whose events vaadin-crud fires in the browser (on Browserless they do nothing; no UnifiedCrud Wrapper)
		Assertions.assertFalse(productsPage.getCrud().isEditorOpen());
	}

	@Test
	@RequiresTestingTool(TestingTool.SELENIUM)
	@DisplayName("Cancelling a changed new product asks to discard changes")
	public void testCancelConfirmationMessage(UnifiedPage page) throws Exception {
		ProductsViewElement productsPage = openView(page);

		// Escape Hatch kept: the test stays on Selenium: it opens, saves, cancels or deletes through the Crud's own edit column and editor buttons, whose events vaadin-crud fires in the browser (on Browserless they do nothing; no UnifiedCrud Wrapper)
		productsPage.getCrud().getNewItemButton().get().click();
		// Escape Hatch kept: the test stays on Selenium: it opens, saves, cancels or deletes through the Crud's own edit column and editor buttons, whose events vaadin-crud fires in the browser (on Browserless they do nothing; no UnifiedCrud Wrapper)
		Assertions.assertTrue(productsPage.getCrud().isEditorOpen());
		// Escape Hatch kept: the test stays on Selenium: it opens, saves, cancels or deletes through the Crud's own edit column and editor buttons, whose events vaadin-crud fires in the browser (on Browserless they do nothing; no UnifiedCrud Wrapper)
		productsPage.getProductName().setValue("Some name");
		// Escape Hatch kept: the test stays on Selenium: it opens, saves, cancels or deletes through the Crud's own edit column and editor buttons, whose events vaadin-crud fires in the browser (on Browserless they do nothing; no UnifiedCrud Wrapper)
		productsPage.getCrud().getEditorCancelButton().click();
		// Escape Hatch kept: the test stays on Selenium: it opens, saves, cancels or deletes through the Crud's own edit column and editor buttons, whose events vaadin-crud fires in the browser (on Browserless they do nothing; no UnifiedCrud Wrapper)
		Assertions.assertEquals(productsPage.getDiscardConfirmDialog().getHeaderText(), "Discard changes");
	}

	private int createProduct(UnifiedPage page, ProductsViewElement productsPage, String name, String price) {
		TestBenchEscapeHatch testBench = TestBenchEscapeHatch.of(page);
		// Escape Hatch kept: the test stays on Selenium: it opens, saves, cancels or deletes through the Crud's own edit column and editor buttons, whose events vaadin-crud fires in the browser (on Browserless they do nothing; no UnifiedCrud Wrapper)
		productsPage.getSearchBar().getCreateNewButton().click();

		// Escape Hatch kept: the test stays on Selenium: it opens, saves, cancels or deletes through the Crud's own edit column and editor buttons, whose events vaadin-crud fires in the browser (on Browserless they do nothing; no UnifiedCrud Wrapper)
		Assertions.assertTrue(productsPage.getCrud().isEditorOpen());

		// Escape Hatch kept: the test stays on Selenium: it opens, saves, cancels or deletes through the Crud's own edit column and editor buttons, whose events vaadin-crud fires in the browser (on Browserless they do nothing; no UnifiedCrud Wrapper)
		TextFieldElement nameField = productsPage.getProductName();
		// Escape Hatch kept: the test stays on Selenium: it opens, saves, cancels or deletes through the Crud's own edit column and editor buttons, whose events vaadin-crud fires in the browser (on Browserless they do nothing; no UnifiedCrud Wrapper)
		TextFieldElement priceField = productsPage.getPrice();

		nameField.setValue(name);
		priceField.setValue(price);

		// Escape Hatch kept: the test stays on Selenium: it opens, saves, cancels or deletes through the Crud's own edit column and editor buttons, whose events vaadin-crud fires in the browser (on Browserless they do nothing; no UnifiedCrud Wrapper)
		productsPage.getCrud().getEditorSaveButton().click();
		// Escape Hatch kept: the test stays on Selenium: it opens, saves, cancels or deletes through the Crud's own edit column and editor buttons, whose events vaadin-crud fires in the browser (on Browserless they do nothing; no UnifiedCrud Wrapper)
		Assertions.assertFalse(productsPage.getCrud().isEditorOpen());

		// Escape Hatch kept: the test stays on Selenium: it opens, saves, cancels or deletes through the Crud's own edit column and editor buttons, whose events vaadin-crud fires in the browser (on Browserless they do nothing; no UnifiedCrud Wrapper)
		// Escape Hatch kept: waits for the saved product's row; only reached on Selenium, after the Crud's Save, which Browserless can't fire
		return testBench.waitUntil((ExpectedCondition<GridTHTDElement>) wd -> productsPage.getCrud().getGrid().getCell(name)).getRow();
	}

}
