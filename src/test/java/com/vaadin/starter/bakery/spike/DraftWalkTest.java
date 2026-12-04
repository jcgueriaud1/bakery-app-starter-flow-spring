package com.vaadin.starter.bakery.spike;

import static com.vaadin.testing.unified.assertion.UnifiedAssertions.assertThat;

import com.vaadin.starter.bakery.ui.components.SearchBar;
import com.vaadin.starter.bakery.ui.views.orderedit.OrderEditor;
import com.vaadin.starter.bakery.ui.views.storefront.StorefrontView;
import com.vaadin.testing.unified.UnifiedPage;
import com.vaadin.testing.unified.component.UnifiedButton;
import com.vaadin.testing.unified.component.UnifiedConfirmDialog;
import com.vaadin.testing.unified.component.UnifiedGrid;
import com.vaadin.testing.unified.component.UnifiedLink;
import com.vaadin.testing.unified.component.UnifiedPasswordField;
import com.vaadin.testing.unified.component.UnifiedTextField;
import com.vaadin.testing.unified.spring.UnifiedSpringBootTest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.security.test.context.support.WithUserDetails;
import org.springframework.test.annotation.DirtiesContext;

/** Spike (parttio/unified-testing-tool#863): candidate flows, walked once so the draft spec is printed text. */
@UnifiedSpringBootTest
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
class DraftWalkTest {

    @Test
    @WithUserDetails("barista@vaadin.com")
    @DisplayName("A barista opening Users is refused")
    void baristaRefused(UnifiedPage page) {
        page.navigate("users");
        assertThat(page.find(UnifiedLink.class).withText("Go to the front page.")).exists();
        assertThat(page.find(UnifiedLink.class).withText("Users")).doesNotExist();
    }

    @Test
    @WithUserDetails("admin@vaadin.com")
    @DisplayName("An admin sees the users")
    void adminListsUsers(UnifiedPage page) {
        page.navigate("users");
        assertThat(page.find(UnifiedGrid.class).row().withCellText("Email", "barista@vaadin.com")).exists();
    }

    @Test
    @WithUserDetails("admin@vaadin.com")
    @DisplayName("A new user's weak password is refused with a message")
    void passwordRule(UnifiedPage page) {
        page.navigate("users");
        page.findTemplate(SearchBar.class).find(UnifiedButton.class).withId("action").click();
        page.find(UnifiedPasswordField.class).withLabel("Password").setValue("abc");
        assertThat(page.find(UnifiedPasswordField.class).withLabel("Password"))
                .isInvalid()
                .hasErrorMessage("need 6 or more chars, mixing digits, lowercase and uppercase letters");
    }

    @Test
    @WithUserDetails("barista@vaadin.com")
    @DisplayName("A new order can be sent to review once the customer is filled in")
    void reviewEnabled(UnifiedPage page) {
        page.navigate("storefront");
        page.findTemplate(StorefrontView.class).findTemplate(SearchBar.class).find(UnifiedButton.class).withId("action").click();
        var editor = page.findTemplate(StorefrontView.class).findTemplate(OrderEditor.class);
        editor.find(UnifiedTextField.class).withId("customerName").setValue("Ada Lovelace");
        editor.find(UnifiedTextField.class).withId("customerNumber").setValue("555-0100");
        assertThat(editor.find(UnifiedButton.class).withId("review")).isEnabled();
    }

    @Test
    @WithUserDetails("barista@vaadin.com")
    @DisplayName("Cancelling a started order asks to discard it")
    void discardConfirm(UnifiedPage page) {
        page.navigate("storefront");
        page.findTemplate(StorefrontView.class).findTemplate(SearchBar.class).find(UnifiedButton.class).withId("action").click();
        var editor = page.findTemplate(StorefrontView.class).findTemplate(OrderEditor.class);
        editor.find(UnifiedTextField.class).withId("customerName").setValue("Ada Lovelace");
        editor.find(UnifiedButton.class).withId("cancel").click();
        assertThat(page.findTemplate(StorefrontView.class).find(UnifiedConfirmDialog.class)).isOpen();
    }

    @Test
    @WithUserDetails("barista@vaadin.com")
    @DisplayName("Searching the storefront narrows the orders")
    void search(UnifiedPage page) {
        page.navigate("storefront");
        var store = page.findTemplate(StorefrontView.class);
        store.findTemplate(SearchBar.class).find(UnifiedTextField.class).withId("field").setValue("Ada");
        assertThat(store.find(UnifiedGrid.class).withId("grid")).isEmpty();
    }
}
