package com.bstack.sr_automation_demo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;

import java.net.URL;
import java.util.HashMap;

public class BrowserStackHelper {

    private static final String USERNAME = "";
    private static final String ACCESS_KEY = "";
    private static final String HUB_URL = "https://" + USERNAME + ":" + ACCESS_KEY + "@hub.browserstack.com/wd/hub";

    public static WebDriver createWindowsDriver() throws Exception {
        DesiredCapabilities caps = new DesiredCapabilities();

        HashMap<String, Object> bstackOptions = new HashMap<>();
        bstackOptions.put("os", "Windows");
        bstackOptions.put("osVersion", "11");
        bstackOptions.put("browserName", "Chrome");
        bstackOptions.put("browserVersion", "latest");
        bstackOptions.put("projectName", "SR Automation Demo");
        bstackOptions.put("buildName", "Focus Order Test");
        bstackOptions.put("sessionName", "captureTraversalOrder");

        caps.setCapability("bstack:options", bstackOptions);
        caps.setCapability("browserName", "Chrome");

        return new RemoteWebDriver(new URL(HUB_URL), caps);
    }
}