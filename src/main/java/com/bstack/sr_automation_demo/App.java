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
            driver.get("browserstack.com");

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

            // Expected sequence (example)
            List<String> expected = List.of("Home", "Search", "Products", "Cart", "Checkout");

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

