package com.vaadin.starter.bakery.testbench;

import java.util.Random;

import org.junit.jupiter.api.Assertions;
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
import com.vaadin.testing.unified.selenium.TestBenchEscapeHatch;

public class ProductsViewIT extends AbstractIT<ProductsViewElement> {

	private static Random r = new Random();

	@Override
	protected ProductsViewElement openView(UnifiedPage page) {
		// TODO unified: signs in through the login form: unless this test checks the login itself, consider @WithMockUser; to keep the form, page.find(UnifiedLogin.class).login(username, password)
		// TODO unified: TestBench page object: LoginViewElement (custom element extending LoginOverlayElement): write a Wrapper or convert the page object
		StorefrontViewElement storefront = openLoginView(page).login("admin@vaadin.com", "admin");
		// TODO unified: TestBench page object: AppNavigationElement (custom element extending TabsElement): write a Wrapper or convert the page object
		return storefront.getMenu().navigateToProducts();
	}

	@Test
	@RequiresTestingTool(TestingTool.SELENIUM)
	public void editProductTwice(UnifiedPage page) throws Exception {
		setup(page);
		ProductsViewElement productsPage = openView(page);

		String uniqueName = "Unique cake name " + r.nextInt();
		String initialPrice = "98.76";
		int rowNum = createProduct(page, productsPage, uniqueName, initialPrice);
		// TODO unified: TestBench page object: ProductsViewElement (custom element extending TestBenchElement): write a Wrapper or convert the page object
		productsPage.openRowForEditing(rowNum);

		// TODO unified: TestBench page object: ProductsViewElement (custom element extending TestBenchElement): write a Wrapper or convert the page object
		Assertions.assertTrue(productsPage.getCrud().isEditorOpen());
		String newValue = "New " + uniqueName;
		// TODO unified: TestBench page object: ProductsViewElement (custom element extending TestBenchElement): write a Wrapper or convert the page object
		TextFieldElement nameField = productsPage.getProductName();
		nameField.setValue(newValue);

		// TODO unified: TestBench page object: ProductsViewElement (custom element extending TestBenchElement): write a Wrapper or convert the page object
		productsPage.getCrud().getEditorSaveButton().click();
		// TODO unified: TestBench page object: ProductsViewElement (custom element extending TestBenchElement): write a Wrapper or convert the page object
		Assertions.assertFalse(productsPage.getCrud().isEditorOpen());
		// TODO unified: TestBench page object: ProductsViewElement (custom element extending TestBenchElement): write a Wrapper or convert the page object
		GridElement grid = productsPage.getCrud().getGrid();
		Assertions.assertEquals(rowNum, grid.getCell(newValue).getRow());

		// TODO unified: TestBench page object: ProductsViewElement (custom element extending TestBenchElement): write a Wrapper or convert the page object
		productsPage.openRowForEditing(rowNum);
		newValue = "The " + newValue;
		// TODO unified: TestBench page object: ProductsViewElement (custom element extending TestBenchElement): write a Wrapper or convert the page object
		nameField = productsPage.getProductName();
		nameField.setValue(newValue);

		// TODO unified: TestBench page object: ProductsViewElement (custom element extending TestBenchElement): write a Wrapper or convert the page object
		productsPage.getCrud().getEditorSaveButton().click();
		// TODO unified: TestBench page object: ProductsViewElement (custom element extending TestBenchElement): write a Wrapper or convert the page object
		Assertions.assertFalse(productsPage.getCrud().isEditorOpen());
		Assertions.assertEquals(rowNum, grid.getCell(newValue).getRow());
	}

	@Test
	@RequiresTestingTool(TestingTool.SELENIUM)
	public void editProduct(UnifiedPage page) throws Exception {
		TestBenchEscapeHatch testBench = TestBenchEscapeHatch.of(page);
		setup(page);
		ProductsViewElement productsPage = openView(page);

		// TODO unified: TestBench Escape Hatch: getDriver()
		String url = testBench.getDriver().getCurrentUrl();

		String uniqueName = "Unique cake name " + r.nextInt();
		String initialPrice = "98.76";
		int rowIndex = createProduct(page, productsPage, uniqueName, initialPrice);

		// TODO unified: TestBench page object: ProductsViewElement (custom element extending TestBenchElement): write a Wrapper or convert the page object
		productsPage.openRowForEditing(rowIndex);
		// TODO unified: TestBench Escape Hatch: getDriver()
		Assertions.assertTrue(testBench.getDriver().getCurrentUrl().length() > url.length());

		// TODO unified: TestBench page object: ProductsViewElement (custom element extending TestBenchElement): write a Wrapper or convert the page object
		Assertions.assertTrue(productsPage.getCrud().isEditorOpen());

		// TODO unified: TestBench page object: ProductsViewElement (custom element extending TestBenchElement): write a Wrapper or convert the page object
		TextFieldElement price = productsPage.getPrice();
		Assertions.assertEquals(initialPrice, price.getValue());

		price.setValue("123.45");

		// TODO unified: TestBench page object: ProductsViewElement (custom element extending TestBenchElement): write a Wrapper or convert the page object
		productsPage.getCrud().getEditorSaveButton().click();

		// TODO unified: TestBench page object: ProductsViewElement (custom element extending TestBenchElement): write a Wrapper or convert the page object
		Assertions.assertFalse(productsPage.getCrud().isEditorOpen());

		// TODO unified: TestBench Escape Hatch: getDriver()
		Assertions.assertTrue(testBench.getDriver().getCurrentUrl().endsWith("products"));

		// TODO unified: TestBench page object: ProductsViewElement (custom element extending TestBenchElement): write a Wrapper or convert the page object
		productsPage.openRowForEditing(rowIndex);

		// TODO unified: TestBench page object: ProductsViewElement (custom element extending TestBenchElement): write a Wrapper or convert the page object
		price = productsPage.getPrice(); // Requery the price element.
		Assertions.assertEquals("123.45", price.getValue());

		// Return initial value
		price.setValue(initialPrice);

		// TODO unified: TestBench page object: ProductsViewElement (custom element extending TestBenchElement): write a Wrapper or convert the page object
		productsPage.getCrud().getEditorSaveButton().click();
		// TODO unified: TestBench page object: ProductsViewElement (custom element extending TestBenchElement): write a Wrapper or convert the page object
		Assertions.assertFalse(productsPage.getCrud().isEditorOpen());
	}

	@Test
	@RequiresTestingTool(TestingTool.SELENIUM)
	public void testCancelConfirmationMessage(UnifiedPage page) throws Exception {
		setup(page);
		ProductsViewElement productsPage = openView(page);

		// TODO unified: TestBench page object: ProductsViewElement (custom element extending TestBenchElement): write a Wrapper or convert the page object
		productsPage.getCrud().getNewItemButton().get().click();
		// TODO unified: TestBench page object: ProductsViewElement (custom element extending TestBenchElement): write a Wrapper or convert the page object
		Assertions.assertTrue(productsPage.getCrud().isEditorOpen());
		// TODO unified: TestBench page object: ProductsViewElement (custom element extending TestBenchElement): write a Wrapper or convert the page object
		productsPage.getProductName().setValue("Some name");
		// TODO unified: TestBench page object: ProductsViewElement (custom element extending TestBenchElement): write a Wrapper or convert the page object
		productsPage.getCrud().getEditorCancelButton().click();
		// TODO unified: TestBench page object: ProductsViewElement (custom element extending TestBenchElement): write a Wrapper or convert the page object
		Assertions.assertEquals(productsPage.getDiscardConfirmDialog().getHeaderText(), "Discard changes");
	}

	private int createProduct(UnifiedPage page, ProductsViewElement productsPage, String name, String price) {
		TestBenchEscapeHatch testBench = TestBenchEscapeHatch.of(page);
		// TODO unified: TestBench page object: ProductsViewElement (custom element extending TestBenchElement): write a Wrapper or convert the page object
		productsPage.getSearchBar().getCreateNewButton().click();

		// TODO unified: TestBench page object: ProductsViewElement (custom element extending TestBenchElement): write a Wrapper or convert the page object
		Assertions.assertTrue(productsPage.getCrud().isEditorOpen());

		// TODO unified: TestBench page object: ProductsViewElement (custom element extending TestBenchElement): write a Wrapper or convert the page object
		TextFieldElement nameField = productsPage.getProductName();
		// TODO unified: TestBench page object: ProductsViewElement (custom element extending TestBenchElement): write a Wrapper or convert the page object
		TextFieldElement priceField = productsPage.getPrice();

		nameField.setValue(name);
		priceField.setValue(price);

		// TODO unified: TestBench page object: ProductsViewElement (custom element extending TestBenchElement): write a Wrapper or convert the page object
		productsPage.getCrud().getEditorSaveButton().click();
		// TODO unified: TestBench page object: ProductsViewElement (custom element extending TestBenchElement): write a Wrapper or convert the page object
		Assertions.assertFalse(productsPage.getCrud().isEditorOpen());

		// TODO unified: TestBench page object: ProductsViewElement (custom element extending TestBenchElement): write a Wrapper or convert the page object
		// TODO unified: TestBench Escape Hatch: waitUntil((ExpectedCondition<GridTHTDElement>) wd -> productsPage.getCrud().getGrid().getCell(name))
		return testBench.waitUntil((ExpectedCondition<GridTHTDElement>) wd -> productsPage.getCrud().getGrid().getCell(name)).getRow();
	}

}
