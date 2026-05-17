# SauceDemo QA Automation Framework

> A Java-based test automation framework built with Selenium WebDriver, Cucumber (BDD), TestNG, and Maven — targeting a real e-commerce demo application.

---

## Project Purpose

This project demonstrates a production-quality QA automation framework built as part of a portfolio for an **Automation Developer internship**. It covers end-to-end UI test automation for a real web application using industry-standard tools and design patterns.

The application under test is **[SauceDemo](https://www.saucedemo.com/)** — a demo e-commerce site maintained by Sauce Labs specifically for testing practice.

---

## Tools & Technologies

| Tool / Library          | Version  | Purpose                                          |
|-------------------------|----------|--------------------------------------------------|
| Java                    | 11       | Primary programming language                     |
| Selenium WebDriver      | 4.18     | Browser automation                               |
| TestNG                  | 7.9      | Test runner and assertions                       |
| Cucumber                | 7.15     | BDD framework (Gherkin feature files)            |
| Maven                   | 3.x      | Build tool and dependency management             |
| WebDriverManager        | 5.8      | Automatic browser driver setup                   |
| ExtentReports           | 5.1      | HTML test reports with screenshots               |
| GitHub Actions          | —        | CI/CD pipeline (runs on every push/PR)           |

---
## Automated UI Test Execution

The framework automatically performs login, cart, checkout, and logout flows using Selenium WebDriver.

![Automation Demo](assets/automation-demo.gif)

--- 

## Project Structure

```
saucedemo-qa-framework/
├── .github/
│   └── workflows/
│       └── qa-tests.yml              # GitHub Actions CI pipeline
├── src/
│   ├── main/java/utils/
│   │   ├── ConfigReader.java         # Reads config.properties
│   │   ├── DriverManager.java        # WebDriver lifecycle (ThreadLocal)
│   │   ├── WaitUtils.java            # Explicit wait helpers
│   │   └── ScreenshotUtils.java      # Screenshot capture on failure
│   └── test/
│       ├── java/
│       │   ├── pages/
│       │   │   ├── BasePage.java     # Parent page object (PageFactory)
│       │   │   ├── LoginPage.java
│       │   │   ├── InventoryPage.java
│       │   │   ├── CartPage.java
│       │   │   └── CheckoutPage.java
│       │   ├── steps/
│       │   │   ├── Hooks.java        # @Before / @After (setup, teardown, screenshots)
│       │   │   ├── LoginSteps.java
│       │   │   ├── CartSteps.java
│       │   │   ├── CheckoutSteps.java
│       │   │   └── LogoutSteps.java
│       │   └── runners/
│       │       └── CucumberRunner.java  # TestNG + Cucumber entry point
│       └── resources/
│           ├── features/
│           │   ├── login.feature
│           │   ├── cart.feature
│           │   ├── checkout.feature
│           │   └── logout.feature
│           ├── config.properties     # Browser, URLs, credentials, timeouts
│           ├── extent.properties     # ExtentReports output path
│           └── extent-config.xml     # ExtentReports styling
├── testng.xml                        # TestNG suite definition
└── pom.xml                           # Maven dependencies and build config
```

---

## Test Scenarios Covered

### Login (`login.feature`)
| Tag        | Scenario                                         |
|------------|--------------------------------------------------|
| `@smoke`   | Successful login with valid credentials          |
| `@negative`| Failed login with invalid credentials            |
| `@negative`| Failed login with empty credentials              |
| `@negative`| Locked-out user cannot log in                   |

### Shopping Cart (`cart.feature`)
| Tag      | Scenario                                           |
|----------|----------------------------------------------------|
| `@smoke` | Add a single product to the cart                   |
|          | Add multiple products to the cart                  |
| `@smoke` | Remove a product from the cart (inventory page)    |
|          | Remove a product from the cart page                |

### Checkout (`checkout.feature`)
| Tag        | Scenario                                         |
|------------|--------------------------------------------------|
| `@smoke`   | Successful checkout with valid customer info     |
| `@negative`| Checkout fails when customer info is missing     |

### Logout (`logout.feature`)
| Tag      | Scenario                       |
|----------|-------------------------------|
| `@smoke` | User logs out successfully     |

---

## How to Run Locally

### Prerequisites
- Java 11+
- Maven 3.6+
- Google Chrome installed (WebDriverManager downloads the driver automatically)

### Run all tests
```bash
mvn test
```

### Run only smoke tests
```bash
mvn test -Dcucumber.filter.tags="@smoke"
```

### Run in headless mode (no browser window)
```bash
mvn test -Dheadless=true
```

### Run with Firefox instead of Chrome
```bash
mvn test -Dbrowser=firefox
```

### View the HTML report
After running tests, open:
```
test-output/ExtentReport.html
```

---

## CI/CD with GitHub Actions

The pipeline is defined in `.github/workflows/qa-tests.yml` and triggers automatically on:
- Every **push** to `main` or `develop`
- Every **pull request** targeting `main` or `develop`
- Manual trigger from the GitHub Actions UI

### What the pipeline does
1. Checks out the code
2. Sets up Java 11 (Temurin) with Maven cache
3. Installs Google Chrome on the Ubuntu runner
4. Runs `mvn test -Dheadless=true`
5. Uploads `ExtentReport.html`, `cucumber-report.html`, and screenshots as downloadable artifacts (kept for 14 days)

## CI/CD Pipeline

Automated GitHub Actions workflow running Selenium test suites on every push and pull request.

![GitHub Actions Pipeline](assets/github-actions-success.png)
---

## Design Patterns

- **Page Object Model (POM)** — each page is a class; tests never touch locators directly
- **ThreadLocal WebDriver** — safe for parallel execution if needed
- **Config-driven** — browser, URL, credentials, and timeouts live in `config.properties`; any value can be overridden via Maven `-D` flags
- **BDD with Cucumber** — scenarios written in plain English (Gherkin), readable by non-technical stakeholders

---

## Future Improvements

- **Phase 2: API testing** with RestAssured against [Fake Store API](https://fakestoreapi.com/)
- **Parallel execution** by enabling parallel mode in `testng.xml`
- **Data-driven testing** using Cucumber `Examples` tables with multiple credential sets
- **Cross-browser matrix** in GitHub Actions (Chrome, Firefox, Edge)
- **Allure Reports** integration for richer dashboards
- **Retry mechanism** for flaky tests using TestNG's `IRetryAnalyzer`

