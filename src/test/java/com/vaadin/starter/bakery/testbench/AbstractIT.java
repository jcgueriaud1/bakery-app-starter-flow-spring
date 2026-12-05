package com.vaadin.starter.bakery.testbench;

import static com.vaadin.testing.unified.assertion.UnifiedAssertions.assertThat;

import com.vaadin.starter.bakery.testbench.elements.ui.LoginViewElement;
import com.vaadin.starter.bakery.ui.utils.BakeryConst;
import com.vaadin.testbench.TestBenchElement;
import com.vaadin.testing.unified.UnifiedPage;
import com.vaadin.testing.unified.component.UnifiedLogin;
import com.vaadin.testing.unified.selenium.TestBenchEscapeHatch;
import com.vaadin.testing.unified.spring.UnifiedSpringBootTest;

@UnifiedSpringBootTest
public abstract class AbstractIT<E extends TestBenchElement> {

	static {
		// Let notifications persist longer during tests
		BakeryConst.NOTIFICATION_DURATION = 10000;
	}

	/** Opens the login form at the application's root; only for the tests kept on Selenium. */
	protected LoginViewElement openLoginView(UnifiedPage page) {
		return openLoginView(page, "");
	}

	/** Opens a path of the application, where the login form shows; only for the tests kept on Selenium. */
	protected LoginViewElement openLoginView(UnifiedPage page, String path) {
		page.navigate(path);
		assertThat(page.find(UnifiedLogin.class)).isOpen();
		// Escape Hatch kept: LoginViewElement is the TestBench page object the Selenium-only tests sign in with
		return TestBenchEscapeHatch.of(page).$(LoginViewElement.class).first();
	}

	protected abstract E openView(UnifiedPage page);

}
