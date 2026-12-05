package com.vaadin.starter.bakery;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import com.tngtech.archunit.core.importer.ClassFileImporter;
import com.vaadin.testing.unified.archunit.UnifiedStyleRules;

class UnifiedStyleTest {
    @Test
    @DisplayName("Every Unified UI Test follows the style rules")
    void followsTheUnifiedStyle() {
        // The spike package holds throwaway exploration code (a route sweep without @DisplayName); it is left out
        UnifiedStyleRules.ALL.check(new ClassFileImporter()
                .withImportOption(location -> !location.contains("/com/vaadin/starter/bakery/spike/"))
                .importPackages("com.vaadin.starter.bakery"));
    }
}
