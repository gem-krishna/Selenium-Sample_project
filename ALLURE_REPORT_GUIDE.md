# Allure Reporting Setup

This project is configured with Allure reporting for both UI (Selenium) and API (RestAssured) tests using Cucumber.

## What's Configured

### Dependencies Added:
- `allure-cucumber7-jvm` - Integrates Allure with Cucumber 7
- `allure-rest-assured` - Provides API test reporting
- `aspectjweaver` - Required for Allure to work with JUnit

### Plugins Configured:
- `maven-surefire-plugin` - Configured with Allure results directory and AspectJ agent
- `allure-maven` - Maven plugin for generating Allure reports

### Test Runner Updated:
- Added `io.qameta.allure.cucumber7jvm.AllureCucumber7Jvm` plugin to Cucumber options

## How to Use Allure Reports

### 1. Run Your Tests
```bash
mvn clean test
```

This will:
- Execute all tests
- Generate Allure results in `target/allure-results/`
- Also generate standard Cucumber HTML/JSON reports

### 2. Generate and View Allure Report

**Option A: Generate HTML report**
```bash
mvn allure:report
```
The report will be generated at: `target/site/allure-maven-plugin/index.html`

**Option B: Generate and serve report (recommended)**
```bash
mvn allure:serve
```
This will:
- Generate the report
- Start a local web server
- Automatically open the report in your default browser

### 3. Install Allure Command Line (Optional)

For better control and features, install Allure CLI:

**Using Scoop (Windows):**
```bash
scoop install allure
```

**Using npm:**
```bash
npm install -g allure-commandline
```

Then you can use:
```bash
# Generate report
allure generate target/allure-results -o target/allure-report --clean

# Serve report
allure serve target/allure-results
```

## Allure Features

### What You'll See in the Report:
- **Overview Dashboard** - Test execution statistics
- **Suites** - Tests organized by feature files
- **Graphs** - Visual representation of test results
- **Timeline** - Test execution timeline
- **Behaviors** - Tests organized by BDD stories and features
- **Packages** - Tests organized by package structure
- **Categories** - Failed tests categorized by error type

### Adding More Information to Reports

You can enhance your step definitions with Allure annotations:

```java
import io.qameta.allure.*;

@Epic("User Management")
@Feature("Login")
@Story("User Login")
@Severity(SeverityLevel.CRITICAL)
public class LoginStepDefinitions {
    
    @Step("User enters username {0}")
    public void enterUsername(String username) {
        // implementation
    }
    
    @Attachment(value = "Screenshot", type = "image/png")
    public byte[] saveScreenshot() {
        // return screenshot bytes
    }
}
```

### Adding Screenshots on Failure

Add this to your hooks (create if not exists):

```java
import io.cucumber.java.After;
import io.cucumber.java.Scenario;
import io.qameta.allure.Allure;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.ByteArrayInputStream;

public class Hooks {
    private WebDriver driver;
    
    @After
    public void tearDown(Scenario scenario) {
        if (scenario.isFailed() && driver != null) {
            byte[] screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
            Allure.addAttachment("Failed Screenshot", "image/png", 
                new ByteArrayInputStream(screenshot), "png");
        }
    }
}
```

## Report Customization

The `allure.properties` file in `src/test/resources/` allows customization:
- Change results directory
- Configure issue tracker links
- Configure test management system links

## Continuous Integration

In CI/CD pipelines:
1. Run tests: `mvn clean test`
2. Store `target/allure-results/` as artifacts
3. Use Allure plugin (if available) to publish reports
4. Or generate static report: `mvn allure:report` and publish `target/site/allure-maven-plugin/`

## Troubleshooting

### Issue: Report is empty
- Ensure tests ran successfully
- Check `target/allure-results/` has JSON files
- Verify the Allure plugin is in TestRunner.java

### Issue: AspectJ weaver not found
- Run `mvn clean install` to download dependencies
- Check your Maven local repository

### Issue: Old test results showing
- Clean results: `mvn clean`
- Or manually delete `target/allure-results/`

## Resources
- [Allure Documentation](https://docs.qameta.io/allure/)
- [Allure Cucumber JVM](https://docs.qameta.io/allure/#_cucumber_jvm)
- [Allure REST Assured](https://docs.qameta.io/allure/#_rest_assured)

