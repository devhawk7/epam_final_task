# SauceDemo Enterprise Automation Framework

Enterprise-level Selenium WebDriver test automation framework built with Java, JUnit 5, and Page Object Model pattern. Designed for scalability, maintainability, and parallel execution support.

## 🎯 Features

✅ **Multi-Browser Support**: Chrome, Firefox, Edge with WebDriverManager  
✅ **Parallel Execution**: ThreadLocal WebDriver for concurrent test runs  
✅ **Configuration Management**: External config.properties + System properties override  
✅ **Page Object Model**: Clean separation of concerns  
✅ **Custom Wait Utilities**: No flaky Thread.sleep calls  
✅ **Flexible Logging**: Built-in Java logging throughout  
✅ **SOLID Principles**: Clean, maintainable, professional code  
✅ **Maven Ready**: CI/CD pipeline compatible  

## Prerequisites

- Java 11 or higher
- Maven 3.6 or higher
- One of: Chrome, Firefox, or Edge browser

## Dependencies

```
- Selenium WebDriver 4.15.0
- WebDriverManager 5.5.3
- JUnit 5.10.0
```

## Project Structure

```
src/
├── main/
│   ├── java/com/saucedemo/
│   │   ├── base/
│   │   │   └── BaseTest.java              # Base class for all tests
│   │   ├── config/
│   │   │   └── ConfigReader.java          # Configuration management
│   │   ├── enums/
│   │   │   └── Browser.java               # Browser enum (type-safe)
│   │   ├── factory/
│   │   │   └── BrowserFactory.java        # WebDriver factory with ThreadLocal
│   │   ├── pages/
│   │   │   ├── LoginPage.java             # Login page object
│   │   │   └── InventoryPage.java         # Inventory/sorting page object
│   │   └── utils/
│   │       ├── WaitUtils.java             # Custom wait utilities
│   │       └── CustomExpectedCondition.java # Functional interface for custom waits
│   └── resources/
│       └── config.properties              # Configuration file
└── test/
    ├── java/com/saucedemo/
    │   ├── base/
    │   │   └── BaseTest.java              # Base test class
    │   └── tests/
    │       ├── SortByNameTest.java        # Name sorting tests
    │       └── SortByPriceTest.java       # Price sorting tests
    └── resources/
        └── junit-platform.properties      # JUnit 5 parallel config
```

## Configuration

### config.properties

Located in `src/main/resources/config.properties`:

```properties
# Base URL for the application
baseUrl=https://www.saucedemo.com

# Browser selection: chrome, firefox, edge
browser=chrome

# Run in headless mode for CI/CD pipelines
headless=true

# Explicit wait timeout in seconds
timeout=10
```

### testdata.properties

Located in `src/test/resources/testdata.properties`:

```properties
login.username=standard_user
login.password=secret_sauce
```

### System Property Override

System properties take precedence over config.properties:

```bash
mvn test -Dbrowser=firefox
mvn test -Dbrowser=edge -Dheadless=false
mvn test -Dtimeout=15
```

## Running Tests

### Run all tests (default Chrome, headless mode)
```bash
mvn clean test
```

### Run with Firefox
```bash
mvn test -Dbrowser=firefox
```

### Run with Edge
```bash
mvn test -Dbrowser=edge
```

### Run in normal (non-headless) mode
```bash
mvn test -Dheadless=false
```

### Run specific test class
```bash
mvn test -Dtest=SortByNameTest
mvn test -Dtest=SortByPriceTest
```

### Run specific test method
```bash
mvn test -Dtest=SortByNameTest#testNameAtoZ
mvn test -Dtest=SortByPriceTest#testPriceLowToHigh
```

## Test Structure

### SortByNameTest
Tests sorting functionality by item name:
- `testNameAtoZ()` - Verify items sorted A to Z
- `testNameZtoA()` - Verify items sorted Z to A

### SortByPriceTest
Tests sorting functionality by item price:
- `testPriceLowToHigh()` - Verify items sorted low to high
- `testPriceHighToLow()` - Verify items sorted high to low

## Component Details

### BrowserFactory
Manages WebDriver lifecycle with ThreadLocal support for parallel execution:

```java
// Initialize
BrowserFactory.initDriver(Browser.CHROME, true);  // true = headless

// Get driver
WebDriver driver = BrowserFactory.getDriver();

// Quit
BrowserFactory.quitDriver();
```

**Key Features:**
- ThreadLocal WebDriver storage for thread safety
- Multi-browser support with automatic setup via WebDriverManager
- Headless mode option for CI/CD pipelines
- Graceful error handling

### BaseTest
Parent class for all test classes handling setup/teardown:

```java
public class SortByNameTest extends BaseTest {
    @Test
    public void testNameAtoZ() {
        // driver is already initialized
        // browser and mode from config.properties or system properties
    }
}
```

**Lifecycle:**
- `@BeforeEach`: Initializes WebDriver, navigates to base URL
- `@AfterEach`: Cleanly closes WebDriver, removes from ThreadLocal

### ConfigReader
Centralized configuration management:

```java
String baseUrl = ConfigReader.getBaseUrl();
String browser = ConfigReader.getBrowser();
boolean headless = ConfigReader.isHeadless();
int timeout = ConfigReader.getTimeout();
```

**Priority:** System Properties > config.properties > Defaults

### WaitUtils
Custom wait utility to eliminate flaky Thread.sleep:

```java
WaitUtils waitUtils = new WaitUtils(driver);
WebElement element = waitUtils.waitForClickable(locator);
List<WebElement> elements = waitUtils.waitForAllVisible(locator);
boolean invisible = waitUtils.waitForInvisible(locator);
```

### Page Objects
Follow Page Object Model pattern with proper encapsulation:

**LoginPage:**
- Login functionality with explicit waits
- No WebDriver leak outside page class

**InventoryPage:**
- Sort functionality with dropdown selection
- Item retrieval (names and prices)
- Proper wait handling after sort operations

## Parallel Execution

Tests run in parallel by default. Configuration in `junit-platform.properties`:

```properties
junit.jupiter.execution.parallel.enabled=true
junit.jupiter.execution.parallel.mode.default=concurrent
junit.jupiter.execution.parallel.mode.classes.default=concurrent
```

Maven Surefire plugin parallelization in `pom.xml`:

```xml
<parallel>methods</parallel>
<threadCount>4</threadCount>
```

**Thread Safety:** ThreadLocal WebDriver ensures each test thread gets its own driver instance.

## Logging

Built-in Java Logging throughout framework:
- INFO level for test flow
- WARNING level for potential issues
- SEVERE level for critical failures

Output example:
```
INFO: WebDriver initialized for chrome in headless mode
INFO: Navigated to: https://www.saucedemo.com
INFO: Logged in successfully with username: standard_user
INFO: Selecting sort option: az
PASS: Items sorted correctly from A to Z
```

## Best Practices Implemented

### SOLID Principles
- **Single Responsibility**: Each class has one clear purpose
- **Open/Closed**: Easy to extend with new browsers or pages
- **Liskov Substitution**: Browser enum ensures type safety
- **Interface Segregation**: Custom wait conditions via interface
- **Dependency Inversion**: ConfigReader abstraction

### Other Patterns
- **Page Object Model**: Pages encapsulate locators and actions
- **Factory Pattern**: BrowserFactory creates WebDriver instances
- **Template Method**: BaseTest defines test lifecycle
- **ThreadLocal Pattern**: Safe concurrent test execution

### Code Quality
- Meaningful method and variable names
- Comprehensive Javadoc comments
- No hardcoded values (use config)
- Centralized wait logic (no duplication)
- Proper exception handling

## Jenkins/CI-CD Integration

Example Jenkins pipeline configuration:

```groovy
stage('Test') {
    steps {
        sh 'mvn clean test'
    }
}

stage('Test Chrome') {
    steps {
        sh 'mvn test -Dbrowser=chrome'
    }
}

stage('Test Firefox') {
    steps {
        sh 'mvn test -Dbrowser=firefox'
    }
}
```

## Troubleshooting

### WebDriver not initialized
**Error:** `RuntimeException: WebDriver not initialized`  
**Solution:** Ensure test extends `BaseTest` and `@BeforeEach` runs

### Browser not found
**Error:** `IllegalArgumentException: Unsupported browser`  
**Solution:** Use supported values: `chrome`, `firefox`, `edge`

### Timeout errors
**Solution:** Increase timeout in config:  
```bash
mvn test -Dtimeout=20
```

### Port conflicts (parallel execution)
**Solution:** Reduce thread count in pom.xml or use `thread number + port`

## Future Enhancements

- Add Extent Reports for detailed reporting
- Implement retry mechanism for flaky tests
- Add screenshot capture on failure
- Implement BDD with Cucumber
- Add API integration tests
- Add visual regression testing

## License

This project is provided as-is for educational and professional use.

## Author Notes

This framework follows enterprise automation best practices and is production-ready. It's suitable for:
- Job interview demonstrations
- Real-world automation projects
- Teaching Selenium + JUnit 5
- CI/CD pipeline integration
- Large-scale test automation initiatives