# OpenEMR Automation Framework - Quick Start Guide

## 🚀 Quick Test Execution

### 1. Run Smoke Tests (Recommended First Run)
```bash
# Navigate to project directory
cd /Users/abdulmajt/openemr-automation

# Run smoke tests with Chrome browser
mvn clean test -Dcucumber.filter.tags="@smoke"

# Generate and view reports
mvn serenity:aggregate
open target/site/serenity/index.html
```

### 2. Use the Convenience Script
```bash
# Make script executable (first time only)
chmod +x run_tests.sh

# Run smoke tests
./run_tests.sh smoke

# Run all login tests
./run_tests.sh login

# Run all tests
./run_tests.sh all
```

### 3. Run Tests with Different Browsers
```bash
# Chrome (default)
mvn clean test

# Firefox
mvn clean test -Dwebdriver.driver=firefox

# Edge
mvn clean test -Dwebdriver.driver=edge
```

## 🎯 Test Scenarios Included

### Login Tests (@login)
- ✅ Successful login with admin/pass
- ✅ Login with invalid username
- ✅ Login with invalid password  
- ✅ Login with empty credentials
- ✅ Form clearing functionality

### Dashboard Tests (@dashboard)
- ✅ Dashboard visibility after login
- ✅ Navigation to Calendar module
- ✅ Navigation to Patient module
- ✅ Navigation to Reports module
- ✅ Logout functionality

## 🔧 Configuration

### Default Settings
- **Application URL**: https://demo.openemr.io/openemr/interface/login/login.php?site=default
- **Username**: admin
- **Password**: pass
- **Browser**: Chrome
- **Headless**: false

### Override Settings
```bash
# Custom credentials
mvn test -Dtest.username=myuser -Dtest.password=mypass

# Custom URL
mvn test -Dbase.url=https://your-openemr-instance.com/login

# Different browser
mvn test -Dwebdriver.driver=firefox
```

## 📊 Viewing Reports

After running tests:
1. Generate reports: `mvn serenity:aggregate`
2. Open reports: `target/site/serenity/index.html`
3. Or use script: `./run_tests.sh report`

## 🛠️ Framework Features

- **Serenity BDD** integration for detailed reporting
- **Page Object Model** for maintainable code
- **Cucumber BDD** for readable test scenarios
- **WebDriverManager** for automatic driver management
- **Multi-browser support** (Chrome, Firefox, Edge)
- **Configurable timeouts and settings**
- **Comprehensive logging and screenshots**
- **Tag-based test execution**

## 📝 Example Commands

```bash
# Quick smoke test
./run_tests.sh smoke

# Full test suite
./run_tests.sh all

# Login tests only
mvn test -Dcucumber.filter.tags="@login"

# Negative tests only
mvn test -Dcucumber.filter.tags="@negative"

# Run with Firefox
./run_tests.sh firefox

# Compile and validate
mvn clean compile test-compile
```

## 🚨 Troubleshooting

If tests fail:
1. Check Chrome browser is installed and updated
2. Verify internet connection to demo.openemr.io
3. Check if demo site is accessible: https://demo.openemr.io/openemr/interface/login/login.php?site=default
4. Try running with Firefox: `./run_tests.sh firefox`
5. Enable debug mode in serenity.properties: `serenity.logging=VERBOSE`
