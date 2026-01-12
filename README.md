# Automation Testing Framework

This is a comprehensive Java-based automation testing framework using Selenium WebDriver, TestNG, and Cucumber with the Page Object Model (POM) pattern.

## Project Structure

```
AutomationFramework/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/automation/
│   │   │       ├── pages/          # Page Object Model classes
│   │   │       └── utils/          # Utility and helper classes
│   │   └── resources/
│   │       └── log4j2.xml          # Logging configuration
│   └── test/
│       ├── java/
│       │   └── com/automation/
│       │       ├── stepdefinitions/  # Cucumber step definitions
│       │       └── runners/          # Test runner classes
│       └── resources/
│           └── features/            # Cucumber feature files
├── pom.xml                          # Maven configuration
└── README.md
```

## Technologies Used

- **Selenium WebDriver 4.15.0** - Web browser automation
- **TestNG 7.8.1** - Testing framework
- **Cucumber 7.14.0** - BDD framework
- **Maven** - Build and dependency management
- **WebDriverManager 5.6.3** - Automatic WebDriver management
- **Log4j 2.21.1** - Logging

## Setup Instructions

### Prerequisites
- Java 11 or higher
- Maven 3.6+
- Google Chrome browser (for the sample test)

### Installation

1. Navigate to the project directory:
```bash
cd AutomationFramework
```

2. Install Maven dependencies:
```bash
mvn clean install
```

3. Run the tests:
```bash
mvn test
```

## Project Components

### 1. Page Object Model (POM)
- **GoogleHomePage.java** - Contains locators and methods for Google homepage interactions

### 2. Utilities
- **WebDriverFactory.java** - Factory class to create and manage WebDriver instances

### 3. Step Definitions
- **GoogleSearchSteps.java** - Step definitions for Cucumber scenarios

### 4. Test Runner
- **GoogleTestRunner.java** - Cucumber test runner integrated with TestNG

### 5. Feature Files
- **GoogleSearch.feature** - BDD scenarios written in Gherkin language

## Running Tests

### Run all tests:
```bash
mvn test
```

### Run specific test runner:
```bash
mvn test -Dtest=GoogleTestRunner
```

## Test Reports

After test execution, reports are generated in:
- HTML Report: `target/cucumber-reports.html`
- JSON Report: `target/cucumber-reports.json`

## Logs

Application logs are generated in:
- Console output
- File logs: `logs/automation.log`

## Features

✓ Page Object Model pattern implementation
✓ Cucumber BDD scenarios
✓ TestNG integration
✓ WebDriver automatic management
✓ Logging with Log4j
✓ Easy browser switching (Chrome/Firefox)
✓ Explicit waits for element visibility
✓ Maven build automation

## Sample Test Scenario

The included sample test scenario demonstrates:
1. Navigating to Google homepage
2. Verifying page title contains "Google"
3. Checking if search box is visible

## Future Enhancements

- Add more page objects for different functionalities
- Implement parallel test execution
- Add screenshot capture on test failures
- Create custom annotations for test classification
- Add API testing capabilities
- Implement extent reports for better visualization

---

For more information on Cucumber and Selenium, visit:
- [Selenium Documentation](https://www.selenium.dev/documentation/)
- [Cucumber Documentation](https://cucumber.io/docs/cucumber/)
- [TestNG Documentation](https://testng.org/doc/)
