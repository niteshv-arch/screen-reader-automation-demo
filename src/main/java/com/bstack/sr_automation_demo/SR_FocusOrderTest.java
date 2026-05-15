package com.bstack.sr_automation_demo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.Assert;
import org.testng.annotations.Test;
import java.util.ArrayList;
import java.util.List;

public class SR_FocusOrderTest {

    @Test
    public void captureTraversalOrder() throws Exception {
        WebDriver driver = BrowserStackHelper.createWindowsDriver();
        try {
            driver.get("https://browserstack.com");

            // Enable NVDA
            ((RemoteWebDriver) driver).executeScript(
                "browserstack_executor: {\"action\": \"screenReader\", \"arguments\": {\"enable\": \"true\"}}"
            );

            List<String> spokenOrder = new ArrayList<>();

            // Suppose you expect 10 focusable items in order (adjust loops as needed)
            for (int i = 0; i < 10; i++) {
                // Move to next focusable item
            	String spoken = (String) ((RemoteWebDriver) driver).executeScript(
                    "browserstack_executor: {\"action\": \"screenReaderAction\", \"arguments\": {\"command\": \"next_focusable_item\"}}"
                );
            	

                // Small wait for NVDA to speak (adjust)
                Thread.sleep(300); // 300ms — increase if needed

                System.out.println("Index " + i + " -> " + spoken);
                if (spoken != null && !spoken.isEmpty()) {
                    spokenOrder.add(spoken);
                }
            }

            // Print all captured spoken items for discovery
            System.out.println("=== NVDA Spoken Order (all captured) ===");
            for (int i = 0; i < spokenOrder.size(); i++) {
                System.out.println("  [" + i + "] " + spokenOrder.get(i));
            }

            // ✅ Assertion 1: NVDA must have spoken at least 5 items
            Assert.assertTrue(spokenOrder.size() >= 5,
                "Expected at least 5 focusable items to be spoken by NVDA, but got: " + spokenOrder.size());

            // Expected sequence based on actual NVDA output observed on browserstack.com
            List<String> expected = List.of(
                "BrowserStack Logo",        // index 0: logo link
                "Search",                   // index 1: search button
                "Menu Toggle",              // index 2: mobile menu toggle
                "Get started free",         // index 3: CTA link in main
                "Talk to us"                // index 4: Talk to us button
            );

            // Very simple contains-based matching — compare top N
            for (int i = 0; i < Math.min(expected.size(), spokenOrder.size()); i++) {
                Assert.assertTrue(
                    spokenOrder.get(i).contains(expected.get(i)),
                    "Mismatch at index " + i + ": expected to include '" + expected.get(i) + "', got '" + spokenOrder.get(i) + "'"
                );
            }

        } finally {
            // Disable NVDA
            ((RemoteWebDriver) driver).executeScript(
                "browserstack_executor: {\"action\": \"screenReader\", \"arguments\": {\"enable\": \"false\"}}"
            );
            driver.quit();
        }
    }
}