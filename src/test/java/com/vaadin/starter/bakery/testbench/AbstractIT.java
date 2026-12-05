package com.vaadin.starter.bakery.testbench;

import org.openqa.selenium.WebDriver;

import com.vaadin.starter.bakery.testbench.elements.ui.LoginViewElement;
import com.vaadin.starter.bakery.ui.utils.BakeryConst;
import com.vaadin.testbench.IPAddress;
import com.vaadin.testbench.TestBenchDriverProxy;
import com.vaadin.testbench.TestBenchElement;
import com.vaadin.testing.unified.UnifiedPage;
import com.vaadin.testing.unified.Viewport;
import com.vaadin.testing.unified.selenium.TestBenchEscapeHatch;
import com.vaadin.testing.unified.spring.UnifiedSpringBootTest;

// TODO unified: the tests ran against a server started outside the test; they now start the app themselves, on a random port and with its test configuration (@UnifiedSpringBootTest); the build's spring-boot:start/stop executions can be removed (recipe option springBootTest)
// TODO unified: was a window size: the viewport is now exactly 1024 × 800, about 143 px taller than before on Chrome
@UnifiedSpringBootTest
@Viewport(width = 1024, height = 800)
public abstract class AbstractIT<E extends TestBenchElement> {
	// TODO unified: a local application URL with a fixed port: the app now runs on a random port (@UnifiedSpringBootTest), so navigation through this URL reaches the server the build starts, not the app the test starts; use page.navigate("<path>")
	public String APP_URL = "http://localhost:8080/";

	static {
		// Let notifications persist longer during tests
		BakeryConst.NOTIFICATION_DURATION = 10000;
	}

	void setup(UnifiedPage page) throws Exception {
		TestBenchEscapeHatch testBench = TestBenchEscapeHatch.of(page);
                // TODO unified: TestBench Escape Hatch: getRunLocallyBrowser()
                if (testBench.getRunLocallyBrowser() == null) {
			APP_URL = "http://" + IPAddress.findSiteLocalAddress() + ":8080/";
		}
	}

	public TestBenchDriverProxy getDriver(UnifiedPage page) {
		TestBenchEscapeHatch testBench = TestBenchEscapeHatch.of(page);
		// TODO unified: TestBench Escape Hatch: super.getDriver()
		return (TestBenchDriverProxy) testBench.getDriver();
	}

	protected LoginViewElement openLoginView(UnifiedPage page) {
		TestBenchEscapeHatch testBench = TestBenchEscapeHatch.of(page);
		// TODO unified: TestBench Escape Hatch: getDriver()
		return openLoginView(page, testBench.getDriver(), APP_URL);
	}

	protected LoginViewElement openLoginView(UnifiedPage page, WebDriver driver, String url) {
		TestBenchEscapeHatch testBench = TestBenchEscapeHatch.of(page);
		// TODO unified: navigation to url: not a local application URL the recipe can read; use page.navigate("<path>")
		driver.get(url);
		// TODO unified: TestBench Escape Hatch: $(LoginViewElement.class)
		return testBench.$(LoginViewElement.class).waitForFirst();
	}

	protected abstract E openView(UnifiedPage page);

}
