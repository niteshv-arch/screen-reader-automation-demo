# Screen Reader Automation Demo

### BrowserStack Automate + NVDA + Java + TestNG

A production-style accessibility automation framework built using Java, Maven, Selenium, and TestNG that validates **screen reader focus traversal** on real Windows browsers using **NVDA** running on [BrowserStack Automate](https://www.browserstack.com/automate?utm_source=chatgpt.com).

This project demonstrates how accessibility testing can be integrated into automated QA workflows by validating what a real screen reader announces during keyboard navigation.

SAMPLE_BUILD_URL : https://automate.browserstack.com/projects/SR+Automation+Demo/builds/Focus+Order+Test/5?tab=sessions&bls_state=active%7CActive&bls_projects=2481021%7CSR%2520Automation%2520Demo

---

# Table of Contents

1. [Overview](#overview)
2. [Why This Matters](#why-this-matters)
3. [Key Features](#key-features)
4. [Project Architecture](#project-architecture)
5. [Tech Stack](#tech-stack)
6. [Prerequisites](#prerequisites)
7. [Getting Started](#getting-started)
8. [Configuration](#configuration)
9. [Running the Tests](#running-the-tests)
10. [Test Scenarios](#test-scenarios)
11. [Sample NVDA Output](#sample-nvda-output)
12. [BrowserStack Integration](#browserstack-integration)
13. [Session Status Reporting](#session-status-reporting)
14. [Viewing Results in BrowserStack](#viewing-results-in-browserstack)
15. [Extending the Framework](#extending-the-framework)
16. [Troubleshooting](#troubleshooting)
17. [Dependencies](#dependencies)
18. [Future Improvements](#future-improvements)

---

# Overview

This framework automates **screen reader accessibility validation** by executing keyboard-based navigation flows on real cloud browsers and capturing spoken output from the NVDA screen reader.

The automation flow:

1. Launches a real **Windows 11 + Chrome** session on BrowserStack
2. Enables the **NVDA screen reader**
3. Simulates keyboard traversal using the `Tab` key
4. Captures the exact spoken feedback from NVDA
5. Validates focus order and accessibility labels
6. Reports detailed pass/fail status back to BrowserStack

The framework is especially useful for validating:

* Keyboard navigation
* Focus order consistency
* Accessible naming
* Landmark announcements
* Regression detection after UI changes

---

# Why This Matters

Accessibility issues are often invisible in traditional UI automation.

A page may appear visually correct while still being unusable for screen reader users due to:

* Incorrect focus order
* Missing accessible labels
* Skipped interactive elements
* Poor semantic structure
* Broken keyboard navigation

This framework helps teams catch those issues early by validating the actual assistive technology experience.

It bridges the gap between:

* Functional automation
* Accessibility compliance
* Real user experience validation

---

# Key Features

## Accessibility Validation

* Verifies screen reader announcements
* Validates focus traversal sequence
* Detects accessibility regressions

## Real Device Cloud Execution

* Executes on real Windows machines
* Uses real Chrome browsers
* Runs entirely on BrowserStack infrastructure

## NVDA Integration

* Enables/disables NVDA dynamically
* Captures actual spoken output
* Supports keyboard-only interaction testing

## Rich Reporting

* BrowserStack session status updates
* Human-readable failure reasons
* Video recordings and execution logs

## CI/CD Friendly

* Maven-based execution
* Easy integration into Jenkins/GitHub Actions
* TestNG support for parallelization and reporting

---

# Project Architecture

```text
screen-reader-automation/
├── pom.xml
├── README.md
└── src/
    ├── main/java/com/bstack/sr_automation_demo/
    │   ├── BrowserStackHelper.java
    │   └── SR_FocusOrderTest.java        (legacy reference copy)
    │
    └── test/java/com/bstack/sr_automation_demo/
        └── SR_FocusOrderTest.java        ✅ Active test class
```

## Component Breakdown

| Component                 | Responsibility                                   |
| ------------------------- | ------------------------------------------------ |
| `BrowserStackHelper.java` | Creates and manages remote BrowserStack sessions |
| `SR_FocusOrderTest.java`  | Contains screen reader automation tests          |
| `pom.xml`                 | Maven dependencies and build configuration       |

> Maven Surefire only executes tests under `src/test/java`.

---

# Tech Stack

| Technology            | Purpose                 |
| --------------------- | ----------------------- |
| Java 11+              | Programming language    |
| Selenium 4            | Browser automation      |
| TestNG                | Test framework          |
| Maven                 | Dependency management   |
| NVDA                  | Screen reader engine    |
| BrowserStack Automate | Cloud browser execution |

---

# Prerequisites

Before running the framework, ensure the following are installed:

| Requirement          | Minimum Version  |
| -------------------- | ---------------- |
| Java JDK             | 11+              |
| Maven                | 3.6+             |
| BrowserStack Account | Automate Enabled |

Verify installations:

```bash
java -version
mvn -version
```

## macOS Users

If you encounter:

```bash
Unable to locate a Java Runtime
```

Install Java using Homebrew:

```bash
brew install openjdk@11
```

---

# Getting Started

## 1. Clone the Repository

```bash
git clone "https://github.com/niteshv-arch/screen-reader-automation-demo.git"
cd screen-reader-automation
```

---

## 2. Install Dependencies

```bash
mvn clean install -DskipTests
```

This downloads all required Maven dependencies locally.

---

# Configuration

Open:

```text
src/main/java/com/bstack/sr_automation_demo/BrowserStackHelper.java
```

Update BrowserStack credentials:

```java
private static final String USERNAME = "your_browserstack_username";
private static final String ACCESS_KEY = "your_browserstack_access_key";
```

You can find these credentials from:

[BrowserStack Automate Dashboard](https://automate.browserstack.com)

---

## Recommended: Use Environment Variables

Avoid hardcoding credentials in shared repositories.

### Java

```java
private static final String USERNAME = System.getenv("BROWSERSTACK_USERNAME");
private static final String ACCESS_KEY = System.getenv("BROWSERSTACK_ACCESS_KEY");
```

### Terminal

```bash
export BROWSERSTACK_USERNAME=your_username
export BROWSERSTACK_ACCESS_KEY=your_access_key
```

---

# Running the Tests

## Run Entire Test Suite

```bash
mvn test
```

---

## Run Only the Passing Test

```bash
mvn test -Dtest=SR_FocusOrderTest#captureTraversalOrder
```

---

## Run Only the Intentional Failure Test

```bash
mvn test -Dtest=SR_FocusOrderTest#captureTraversalOrder_ShouldFail
```

---

## Run Full Test Class

```bash
mvn test -Dtest=SR_FocusOrderTest
```

---

# Test Scenarios

## 1. `captureTraversalOrder` ✅

### Objective

Validate that NVDA announces elements in the correct order on:

[BrowserStack Homepage](https://www.browserstack.com)

### Validation Flow

1. Launch Windows 11 + Chrome
2. Enable NVDA
3. Navigate using keyboard traversal
4. Capture spoken announcements
5. Compare against expected accessibility sequence
6. Report results to BrowserStack

### Assertions

| Assertion              | Description                                    |
| ---------------------- | ---------------------------------------------- |
| Minimum focus items    | Ensures NVDA captured enough elements          |
| Focus order validation | Ensures spoken sequence matches expected order |

### Expected Focus Sequence

| Index | Expected Keyword  |
| ----- | ----------------- |
| 0     | BrowserStack Logo |
| 1     | Search            |
| 2     | Menu Toggle       |
| 3     | Get started free  |
| 4     | Talk to us        |

---

## 2. `captureTraversalOrder_ShouldFail` ❌

### Objective

Demonstrate failure handling and BrowserStack reporting.

This test intentionally uses incorrect expected values to showcase:

* Assertion failures
* Dashboard reporting
* Human-readable error messages
* Accessibility regression visibility

### Example Failure

```text
Mismatch at index 0:
expected 'Home'
got 'BrowserStack Logo'
```

---

# Sample NVDA Output

Captured from a real BrowserStack Windows 11 session:

```text
[0] banner landmark clickable Main Navigation navigation landmark BrowserStack Logo graphic link BrowserStack Logo

[1] Search button

[2] Menu Toggle button

[3] main landmark Get started free link

[4] Talk to us button

[5] Test your websites and mobile apps tab control

[6] Explore our popular products ... Live - Manual cross browser testing link

[7] Automate - Browser automation grid link

[8] Percy - Automated visual testing & review link

[9] Accessibility Testing - Test WCAG & ADA compliance link
```

> NVDA includes landmark context such as `banner landmark` and `main landmark` to help visually impaired users understand page structure.

---

# BrowserStack Integration

## Remote Driver Setup

The framework connects to BrowserStack using Selenium RemoteWebDriver.

### Example Configuration

```java
HUB_URL = "https://USERNAME:ACCESS_KEY@hub.browserstack.com/wd/hub"
```

### Session Capabilities

| Capability      | Value              |
| --------------- | ------------------ |
| OS              | Windows            |
| OS Version      | 11                 |
| Browser         | Chrome             |
| Browser Version | latest             |
| Project Name    | SR Automation Demo |
| Build Name      | Focus Order Test   |

---

# NVDA Commands Used

## Enable NVDA

```java
driver.executeScript(
    "browserstack_executor: {\"action\": \"screenReader\", \"arguments\": {\"enable\": \"true\"}}"
);
```

---

## Move to Next Focusable Element

```java
driver.executeScript(
    "browserstack_executor: {\"action\": \"screenReaderAction\", \"arguments\": {\"command\": \"next_focusable_item\"}}"
);
```

---

## Disable NVDA

```java
driver.executeScript(
    "browserstack_executor: {\"action\": \"screenReader\", \"arguments\": {\"enable\": \"false\"}}"
);
```

---

# Session Status Reporting

The framework explicitly updates BrowserStack session status.

## Mark Session as Passed

```java
driver.executeScript(
  "browserstack_executor: {\"action\": \"setSessionStatus\", " +
  "\"arguments\": {\"status\": \"passed\", " +
  "\"reason\": \"NVDA focus order matches expected sequence\"}}"
);
```

---

## Mark Session as Failed

```java
driver.executeScript(
  "browserstack_executor: {\"action\": \"setSessionStatus\", " +
  "\"arguments\": {\"status\": \"failed\", " +
  "\"reason\": \"" + failureReason + "\"}}"
);
```

This ensures dashboard results remain meaningful and actionable.

---

# Viewing Results in BrowserStack

Access execution results from:

[BrowserStack Automate Dashboard](https://automate.browserstack.com)

Navigate to:

```text
Projects → SR Automation Demo → Focus Order Test
```

Each session includes:

* Video recordings
* Execution logs
* NVDA output
* Screenshots
* Pass/fail reason
* Device/browser metadata

---

# Extending the Framework

## Add a New Test

Create a new TestNG method inside:

```text
src/test/java/com/bstack/sr_automation_demo/SR_FocusOrderTest.java
```

### Typical Workflow

1. Navigate to a new website
2. Capture raw NVDA output
3. Identify expected traversal order
4. Add assertions
5. Push results to BrowserStack

---

## Example Skeleton

```java
@Test
public void testYourPage() throws Exception {

    WebDriver driver = BrowserStackHelper.createWindowsDriver();

    try {

        driver.get("https://your-website.com");

        // Enable NVDA

        // Capture spoken focus order

        // Add assertions

    } finally {

        // Disable NVDA
        // Quit driver
    }
}
```

---

# Troubleshooting

| Problem                             | Possible Cause                   | Resolution                   |
| ----------------------------------- | -------------------------------- | ---------------------------- |
| Unable to locate Java runtime       | Java missing from PATH           | Install JDK 11+              |
| Invalid BrowserStack credentials    | Incorrect username/access key    | Verify credentials           |
| Duplicate `SR_FocusOrderTest` class | Legacy copy exists in `src/main` | Remove or ignore legacy file |
| NVDA output returns null            | Page not fully loaded            | Add waits before traversal   |
| Focus order assertions failing      | UI updated                       | Re-capture NVDA output       |
| Selenium deprecation warnings       | Using `DesiredCapabilities`      | Migrate to `Options` classes |

---

# Dependencies

| Dependency            | Version |
| --------------------- | ------- |
| selenium-java         | 4.14.0  |
| testng                | 7.8.0   |
| jackson-databind      | 2.15.2  |
| maven-surefire-plugin | 3.1.2   |

---

# Future Improvements

Potential enhancements for the framework:

* Cross-browser screen reader validation
* JAWS integration support
* VoiceOver testing support
* Accessibility snapshot comparison
* CI/CD pipeline integration examples
* Parallel execution support
* HTML accessibility reporting
* WCAG rule validation integration

---

# Quick Commands

```bash
# Run all tests
mvn test

# Run only passing test
mvn test -Dtest=SR_FocusOrderTest#captureTraversalOrder

# Run only failure test
mvn test -Dtest=SR_FocusOrderTest#captureTraversalOrder_ShouldFail

# Open BrowserStack dashboard
open https://automate.browserstack.com
```

---

# Conclusion

This project demonstrates how modern accessibility testing can go beyond static scanners by validating the actual assistive technology experience.

By combining:

* Selenium
* BrowserStack Automate
* NVDA
* TestNG

the framework enables scalable, cloud-based accessibility validation that can be integrated directly into automated QA pipelines.

---


### Built with Java + Selenium + NVDA + BrowserStack Automate 🚀
