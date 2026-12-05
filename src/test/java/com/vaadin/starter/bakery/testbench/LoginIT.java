package com.vaadin.starter.bakery.testbench;

import static com.vaadin.testing.unified.assertion.UnifiedAssertions.assertThat;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.security.test.context.support.WithUserDetails;

import com.vaadin.starter.bakery.testbench.elements.ui.DashboardViewElement;
import com.vaadin.starter.bakery.testbench.elements.ui.LoginViewElement;
import com.vaadin.starter.bakery.testbench.elements.ui.StorefrontViewElement;
import com.vaadin.starter.bakery.ui.views.storefront.StorefrontView;
import com.vaadin.testing.unified.RequiresTestingTool;
import com.vaadin.testing.unified.TestingTool;
import com.vaadin.testing.unified.UnifiedPage;
import com.vaadin.testing.unified.Viewport;
import com.vaadin.testing.unified.component.UnifiedLogin;
import com.vaadin.testing.unified.selenium.TestBenchEscapeHatch;

public class LoginIT extends AbstractIT<LoginViewElement> {

	@Test
	@RequiresTestingTool(TestingTool.SELENIUM)
	@Viewport(width = 1024, height = 800)
	@DisplayName("The login form asks for an Email and signs a barista in")
	public void loginWorks(UnifiedPage page) throws Exception {
		LoginViewElement loginView = openLoginView(page);
		// Escape Hatch kept: UnifiedLogin can't read the username field's label, and the form posts to Spring Security's /login, which Browserless can't submit
		Assertions.assertEquals("Email", loginView.getUsernameLabel());
		// Escape Hatch kept: the form posts to Spring Security's /login, which Browserless can't submit (this test checks the login itself)
		loginView.login("barista@vaadin.com", "barista");
	}

	@Test
	@RequiresTestingTool(TestingTool.SELENIUM)
	@Viewport(width = 1024, height = 800)
	@DisplayName("Logging out returns the user to the login page")
	public void logout(UnifiedPage page) throws Exception {
		TestBenchEscapeHatch testBench = TestBenchEscapeHatch.of(page);
		LoginViewElement loginView = openLoginView(page);
		// Escape Hatch kept: the test stays on Selenium (logout below), where the form is how it signs in
		// Escape Hatch kept: LoginViewElement signs in through the form, which posts to Spring Security's /login
		StorefrontViewElement storefront = loginView.login("barista@vaadin.com", "barista");
		// Escape Hatch kept: logout is Spring Security's session logout plus a page reload; on Browserless the @WithUserDetails user stays signed in and the page stays at "" instead of reaching /login
		storefront.getMenu().logout();
		// Escape Hatch kept: checks the URL after the browser followed Spring Security's redirect, which only a real browser does
		Assertions.assertTrue(testBench.getDriver().getCurrentUrl().endsWith("login"));
	}

	@Test
	@RequiresTestingTool(TestingTool.SELENIUM)
	@Viewport(width = 1024, height = 800)
	@DisplayName("Signing in after opening the dashboard lands on the dashboard")
	public void loginToNotDefaultUrl(UnifiedPage page) throws Exception {
		LoginViewElement loginView = openLoginView(page, "dashboard");
		// Escape Hatch kept: this test checks the login itself (back to the requested URL), and the form posts to Spring Security's /login, which Browserless can't submit
		// Escape Hatch kept: LoginViewElement signs in through the form, which posts to Spring Security's /login
		DashboardViewElement dashboard = loginView.login("admin@vaadin.com", "admin", DashboardViewElement.class);
		Assertions.assertNotNull(dashboard);
	}

	@Test
	@WithUserDetails("admin@vaadin.com")
	@DisplayName("A signed-in user opening the login page is forwarded to the storefront")
	public void openLoginAfterLoggedIn(UnifiedPage page) throws Exception {
		// Navigating to /login after user is logged in will forward to storefront view
		page.navigate("login");
		assertThat(page).isAt(StorefrontView.class);
		assertThat(page.find(UnifiedLogin.class)).doesNotExist();
	}

	@Override
	protected LoginViewElement openView(UnifiedPage page) {
		return openLoginView(page);
	}

}
