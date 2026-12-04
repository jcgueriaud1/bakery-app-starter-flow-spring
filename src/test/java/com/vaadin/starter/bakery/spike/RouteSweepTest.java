package com.vaadin.starter.bakery.spike;

import com.vaadin.starter.bakery.ui.views.dashboard.DashboardView;
import com.vaadin.starter.bakery.ui.views.storefront.StorefrontView;
import com.vaadin.testing.unified.UnifiedPage;
import com.vaadin.testing.unified.spring.UnifiedSpringBootTest;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.springframework.security.test.context.support.WithUserDetails;

/**
 * Spike (parttio/unified-testing-tool#863): the route sweep, per role. Bakery uses commercial Charts (dashboard) and
 * Crud (users, products): the first question is whether they render on Browserless without a licence key.
 */
@UnifiedSpringBootTest
class RouteSweepTest {

    static final Path OUT = Path.of("target/spike/sweep");
    static final String[] ROUTES = {"storefront", "dashboard", "users", "products"};

    @ParameterizedTest(name = "admin {0}")
    @ValueSource(strings = {"storefront", "dashboard", "users", "products"})
    @WithUserDetails("admin@vaadin.com")
    void admin(String path, UnifiedPage page) throws IOException { sweep("admin", path, page); }

    @ParameterizedTest(name = "barista {0}")
    @ValueSource(strings = {"storefront", "dashboard", "users", "products"})
    @WithUserDetails("barista@vaadin.com")
    void barista(String path, UnifiedPage page) throws IOException { sweep("barista", path, page); }

    private static void sweep(String role, String path, UnifiedPage page) throws IOException {
        page.navigate(path);
        Files.createDirectories(OUT);
        StringBuilder text = new StringBuilder(role + " /" + path + "\n" + page.describe() + "\n");
        // A LitTemplate's @Id components are only listed by describe() on the Template itself.
        if (path.equals("storefront") && role.equals("admin") || path.equals("storefront") && role.equals("barista")) {
            text.append("\n").append(page.findTemplate(StorefrontView.class).describe()).append("\n");
        }
        if (path.equals("dashboard")) {
            text.append("\n").append(page.findTemplate(DashboardView.class).describe()).append("\n");
        }
        Files.writeString(OUT.resolve(role + "_" + path + ".txt"), text.toString());
    }
}
