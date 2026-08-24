# OpenEMR Automation Framework

A comprehensive test automation framework for OpenEMR application using Serenity BDD, Cucumber, and Selenium WebDriver.

## Project Structure

```
openemr-automation/
├── pom.xml                              # Maven configuration
├── serenity.properties                  # Serenity BDD configuration
├── src/test/
│   ├── java/com/openemr/
│   │   ├── pages/                       # Page Object Model classes
│   │   │   ├── BasePage.java
│   │   │   ├── LoginPage.java
│   │   │   └── DashboardPage.java
│   │   ├── steps/                       # Step Definition classes
│   │   │   ├── LoginSteps.java
│   │   │   └── DashboardSteps.java
│   │   ├── runners/                     # Test Runner classes
│   │   │   ├── TestRunner.java
│   │   │   └── AllTestsRunner.java
│   │   └── utils/                       # Utility classes
│   │       ├── ConfigManager.java
│   │       ├── WebDriverUtils.java
│   │       ├── TestDataUtils.java
│   │       └── Hooks.java
│   └── resources/features/              # Cucumber Feature files
│       ├── login.feature
│       └── dashboard.feature
└── target/                              # Build output and reports
```

## Prerequisites

- Java 11 or higher
- Maven 3.6 or higher
- Chrome browser (or Firefox/Edge if configured)

## Setup Instructions

1. **Clone or create the project structure**
   ```bash
   # Navigate to the project directory
   cd openemr-automation
   ```

2. **Install dependencies**
   ```bash
   mvn clean compile
   ```

3. **Verify WebDriver setup**
   ```bash
   mvn test-compile
   ```

## Running Tests

### Run all tests
```bash
mvn clean test
```

### Run specific test suite
```bash
# Run only smoke tests
mvn clean test -Dcucumber.filter.tags="@smoke"

# Run only login tests
mvn clean test -Dcucumber.filter.tags="@login"

# Run negative test cases
mvn clean test -Dcucumber.filter.tags="@negative"
```

### Run tests with specific browser
```bash
# Run with Chrome (default)
mvn clean test -Dwebdriver.driver=chrome

# Run with Firefox
mvn clean test -Dwebdriver.driver=firefox

# Run with Edge
mvn clean test -Dwebdriver.driver=edge
```

### Run tests with custom credentials
```bash
mvn clean test -Dtest.username=your_username -Dtest.password=your_password
```

### Run tests in headless mode
Edit `WebDriverUtils.java` and uncomment the headless options, then:
```bash
mvn clean test
```

## Generate Reports

After running tests, generate Serenity reports:
```bash
# Generate reports (includes both full and single page)
mvn serenity:aggregate
```

Reports will be available at:
- Full report: `target/site/serenity/index.html`
- Single page report: `target/site/serenity/OpenEMR-Test-Report.html`

## Configuration

### Environment Configuration
Edit `serenity.properties` to modify:
- Browser settings
- Application URL
- Timeout values
- Default credentials
- Reporting options

### Test Data Configuration
- Valid credentials: admin/pass (configurable)
- Base URL: https://demo.openemr.io/openemr/interface/login/login.php?site=default
- Environment: demo

## Features Implemented

### Login Functionality
- ✅ Successful login with valid credentials
- ✅ Login with invalid username
- ✅ Login with invalid password
- ✅ Login with empty credentials
- ✅ Form clearing functionality
- ✅ URL validation after login

### Dashboard Navigation
- ✅ Dashboard visibility validation
- ✅ Navigation to Calendar module
- ✅ Navigation to Patient module
- ✅ Navigation to Reports module
- ✅ Logout functionality

## Test Tags

- `@smoke` - Critical test scenarios
- `@login` - Login-related scenarios
- `@dashboard` - Dashboard functionality
- `@navigation` - Navigation scenarios
- `@negative` - Negative test cases
- `@logout` - Logout functionality

## Troubleshooting

### Common Issues

1. **WebDriver not found**
   - Solution: WebDriverManager handles this automatically

2. **Browser crashes**
   - Check Chrome version compatibility
   - Verify system resources
   - Try running in headless mode

3. **Timeout issues**
   - Increase timeout values in `serenity.properties`
   - Check network connectivity to demo.openemr.io

4. **SSL Certificate issues**
   - Add Chrome options: `--ignore-ssl-errors --ignore-certificate-errors`

### Debug Mode
Enable verbose logging by setting in `serenity.properties`:
```properties
serenity.logging=VERBOSE
serenity.verbose.steps=true
```

## Extending the Framework

### Adding New Page Objects
1. Create new page class extending `BasePage`
2. Add locators using `@FindBy` annotations
3. Implement action methods with `@Step` annotations

### Adding New Step Definitions
1. Create step definition class
2. Inject page objects using `@Steps`
3. Implement step methods with Cucumber annotations

### Adding New Feature Files
1. Create `.feature` file in `src/test/resources/features/`
2. Write scenarios using Gherkin syntax
3. Use existing or create new step definitions

## Test Results

Test results and reports are generated in:
- `target/site/serenity/index.html` - Full Serenity BDD reports
- `target/site/serenity/OpenEMR-Test-Report.html` - Single page summary report
- `target/cucumber-reports/` - Cucumber reports
- Console output during test execution
