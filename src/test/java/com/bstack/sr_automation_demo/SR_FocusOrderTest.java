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
        String failureReason = null;
        try {
            driver.get("https://browserstack.com");

            // Enable NVDA
            ((RemoteWebDriver) driver).executeScript(
                "browserstack_executor: {\"action\": \"screenReader\", \"arguments\": {\"enable\": \"true\"}}"
            );

            List<String> spokenOrder = new ArrayList<>();

            for (int i = 0; i < 10; i++) {
                String spoken = (String) ((RemoteWebDriver) driver).executeScript(
                    "browserstack_executor: {\"action\": \"screenReaderAction\", \"arguments\": {\"command\": \"next_focusable_item\"}}"
                );
                Thread.sleep(300);
                System.out.println("Index " + i + " -> " + spoken);
                if (spoken != null && !spoken.isEmpty()) {
                    spokenOrder.add(spoken);
                }
            }

            System.out.println("=== NVDA Spoken Order (all captured) ===");
            for (int i = 0; i < spokenOrder.size(); i++) {
                System.out.println("  [" + i + "] " + spokenOrder.get(i));
            }

            // ✅ Assertion 1: NVDA must have spoken at least 5 items
            Assert.assertTrue(spokenOrder.size() >= 5,
                "Expected at least 5 focusable items to be spoken by NVDA, but got: " + spokenOrder.size());

            List<String> expected = List.of(
                "BrowserStack Logo",
                "Search",
                "Menu Toggle",
                "Get started free",
                "Talk to us"
            );

            // ✅ Assertion 2: Focus order matches expected NVDA output
            for (int i = 0; i < Math.min(expected.size(), spokenOrder.size()); i++) {
                Assert.assertTrue(
                    spokenOrder.get(i).contains(expected.get(i)),
                    "Mismatch at index " + i + ": expected '" + expected.get(i) + "', got '" + spokenOrder.get(i) + "'"
                );
            }

            // ✅ Mark session as passed on BrowserStack
            ((RemoteWebDriver) driver).executeScript(
                "browserstack_executor: {\"action\": \"setSessionStatus\", \"arguments\": {\"status\": \"passed\", \"reason\": \"NVDA focus order matches expected sequence\"}}"
            );

        } catch (AssertionError | Exception e) {
            failureReason = e.getMessage();
            // ❌ Mark session as failed on BrowserStack
            ((RemoteWebDriver) driver).executeScript(
                "browserstack_executor: {\"action\": \"setSessionStatus\", \"arguments\": {\"status\": \"failed\", \"reason\": \"" + failureReason.replace("\"", "'") + "\"}}"
            );
            throw e;
        } finally {
            ((RemoteWebDriver) driver).executeScript(
                "browserstack_executor: {\"action\": \"screenReader\", \"arguments\": {\"enable\": \"false\"}}"
            );
            driver.quit();
        }
    }

    /**
     * This test is intentionally designed to FAIL.
     * It uses wrong expected values to demonstrate what a failure looks like.
     */
    @Test
    public void captureTraversalOrder_ShouldFail() throws Exception {
        WebDriver driver = BrowserStackHelper.createWindowsDriver();
        String failureReason = null;
        try {
            driver.get("https://browserstack.com");

            ((RemoteWebDriver) driver).executeScript(
                "browserstack_executor: {\"action\": \"screenReader\", \"arguments\": {\"enable\": \"true\"}}"
            );

            List<String> spokenOrder = new ArrayList<>();

            for (int i = 0; i < 5; i++) {
                String spoken = (String) ((RemoteWebDriver) driver).executeScript(
                    "browserstack_executor: {\"action\": \"screenReaderAction\", \"arguments\": {\"command\": \"next_focusable_item\"}}"
                );
                Thread.sleep(300);
                if (spoken != null && !spoken.isEmpty()) {
                    spokenOrder.add(spoken);
                }
            }

            // ✅ Assertion 1: NVDA must have spoken at least 5 items
            Assert.assertTrue(spokenOrder.size() >= 5,
                "Expected at least 5 focusable items, but got: " + spokenOrder.size());

            // ✅ Assertion 2: No spoken item should be null or empty
            for (int i = 0; i < spokenOrder.size(); i++) {
                Assert.assertNotNull(spokenOrder.get(i),
                    "Spoken item at index " + i + " was null");
                Assert.assertFalse(spokenOrder.get(i).isEmpty(),
                    "Spoken item at index " + i + " was empty");
            }

            // ❌ Assertion 3: Wrong expected values — intentionally incorrect to cause failure
            List<String> wrongExpected = List.of(
                "Home",       // wrong: actual is "BrowserStack Logo"
                "Login",      // wrong: actual is "Search"
                "Signup",     // wrong: actual is "Menu Toggle"
                "Cart",       // wrong: actual is "Get started free"
                "Checkout"    // wrong: actual is "Talk to us"
            );

            for (int i = 0; i < Math.min(wrongExpected.size(), spokenOrder.size()); i++) {
                Assert.assertTrue(
                    spokenOrder.get(i).contains(wrongExpected.get(i)),
                    "Mismatch at index " + i + ": expected '" + wrongExpected.get(i) + "', got '" + spokenOrder.get(i) + "'"
                );
            }

            // If somehow it passes (shouldn't happen), mark passed
            ((RemoteWebDriver) driver).executeScript(
                "browserstack_executor: {\"action\": \"setSessionStatus\", \"arguments\": {\"status\": \"passed\", \"reason\": \"Test passed\"}}"
            );

        } catch (AssertionError | Exception e) {
            failureReason = e.getMessage();
            // ❌ Mark session as failed on BrowserStack
            ((RemoteWebDriver) driver).executeScript(
                "browserstack_executor: {\"action\": \"setSessionStatus\", \"arguments\": {\"status\": \"failed\", \"reason\": \"" + failureReason.replace("\"", "'") + "\"}}"
            );
            throw e;
        } finally {
            ((RemoteWebDriver) driver).executeScript(
                "browserstack_executor: {\"action\": \"screenReader\", \"arguments\": {\"enable\": \"false\"}}"
            );
            driver.quit();
        }
    }
}