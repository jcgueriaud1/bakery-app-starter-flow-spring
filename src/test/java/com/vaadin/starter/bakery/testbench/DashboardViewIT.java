package com.vaadin.starter.bakery.testbench;

import static com.vaadin.testing.unified.assertion.UnifiedAssertions.assertThat;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.security.test.context.support.WithUserDetails;

import com.vaadin.starter.bakery.testbench.elements.ui.DashboardViewElement;
import com.vaadin.starter.bakery.testbench.elements.ui.StorefrontViewElement;
import com.vaadin.starter.bakery.ui.views.dashboard.DashboardCounterLabel;
import com.vaadin.starter.bakery.ui.views.dashboard.DashboardView;
import com.vaadin.starter.bakery.ui.views.storefront.StorefrontView;
import com.vaadin.testing.unified.RequiresTestingTool;
import com.vaadin.testing.unified.TestingTool;
import com.vaadin.testing.unified.UnifiedPage;
import com.vaadin.testing.unified.Viewport;
import com.vaadin.testing.unified.component.UnifiedLink;

public class DashboardViewIT extends AbstractIT<DashboardViewElement> {

	@Override
	protected DashboardViewElement openView(UnifiedPage page) {
		// Escape Hatch kept: only checkRowsCount uses this, which stays on Selenium (board rows), where the form is how it signs in
		// Escape Hatch kept: LoginViewElement signs in through the form, which posts to Spring Security's /login
		StorefrontViewElement storefront = openLoginView(page).login("admin@vaadin.com", "admin");
		// Escape Hatch kept: AppNavigationElement returns the TestBench DashboardViewElement checkRowsCount reads the board through
		return storefront.getMenu().navigateToDashboard();
	}

	@Test
	@RequiresTestingTool(TestingTool.SELENIUM)
	@Viewport(width = 1024, height = 800)
	@DisplayName("The dashboard's board has four rows")
	public void checkRowsCount(UnifiedPage page) throws Exception {
		DashboardViewElement dashboardPage = openView(page);
		// Escape Hatch kept: the board and its rows are plain HTML in dashboard-view's template, with no @Id; no Unified lookup enters a Template's shadow root (#617)
		Assertions.assertEquals(4, dashboardPage.getBoard().getRows().size());
	}

	@Test
	@WithUserDetails("admin@vaadin.com")
	@DisplayName("The dashboard shows four counters")
	public void checkCounters(UnifiedPage page) throws Exception {
		// given
		page.navigate(StorefrontView.class);

		// when
		page.find(UnifiedLink.class).withText("Dashboard").click();

		// then
		assertThat(page).isAt(DashboardView.class);
		assertThat(page.findTemplate(DashboardView.class).findTemplate(DashboardCounterLabel.class)).hasCount(4);
	}

}
