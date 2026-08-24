from docx import Document
from docx.shared import Pt, RGBColor, Inches
from docx.enum.text import WD_ALIGN_PARAGRAPH
from docx.oxml.ns import qn
from docx.oxml import OxmlElement

doc = Document()

# ── Styles ──────────────────────────────────────────────────────────────────

def set_heading(paragraph, text, level=1):
    paragraph.text = text
    paragraph.style = f'Heading {level}'

def add_heading(doc, text, level=1):
    p = doc.add_heading(text, level=level)
    return p

def add_paragraph(doc, text='', bold=False):
    p = doc.add_paragraph()
    run = p.add_run(text)
    run.bold = bold
    return p

def add_bullet(doc, text, level=0):
    p = doc.add_paragraph(text, style='List Bullet')
    p.paragraph_format.left_indent = Inches(0.25 * (level + 1))
    return p

def add_code_block(doc, code):
    p = doc.add_paragraph()
    p.paragraph_format.left_indent = Inches(0.4)
    run = p.add_run(code)
    run.font.name = 'Courier New'
    run.font.size = Pt(9)
    run.font.color.rgb = RGBColor(0x2E, 0x2E, 0x2E)
    shading = OxmlElement('w:shd')
    shading.set(qn('w:val'), 'clear')
    shading.set(qn('w:color'), 'auto')
    shading.set(qn('w:fill'), 'F0F0F0')
    p._p.get_or_add_pPr().append(shading)
    return p

def add_table_row(table, col1, col2, header=False):
    row = table.add_row()
    for i, text in enumerate([col1, col2]):
        cell = row.cells[i]
        cell.text = text
        if header:
            for run in cell.paragraphs[0].runs:
                run.bold = True
    return row

# ── Title Page ───────────────────────────────────────────────────────────────

title = doc.add_heading('OpenEMR Test Automation Framework', 0)
title.alignment = WD_ALIGN_PARAGRAPH.CENTER

sub = doc.add_paragraph('Framework Documentation — Flow, Maintenance & Extension Guide')
sub.alignment = WD_ALIGN_PARAGRAPH.CENTER
sub.runs[0].font.size = Pt(13)
sub.runs[0].font.color.rgb = RGBColor(0x44, 0x44, 0x44)

doc.add_paragraph()
doc.add_page_break()

# ── 1. Overview ──────────────────────────────────────────────────────────────

add_heading(doc, '1. Overview', 1)
add_paragraph(doc,
    'The OpenEMR Test Automation Framework is a Behaviour-Driven Development (BDD) solution '
    'built on Serenity BDD, Cucumber, and Selenium WebDriver. It automates end-to-end UI '
    'testing of the OpenEMR healthcare application and produces rich HTML reports after every run.')

add_heading(doc, 'Technology Stack', 2)
table = doc.add_table(rows=1, cols=2)
table.style = 'Table Grid'
hdr = table.rows[0].cells
hdr[0].text = 'Technology'
hdr[1].text = 'Version / Purpose'
for run in hdr[0].paragraphs[0].runs + hdr[1].paragraphs[0].runs:
    run.bold = True

rows = [
    ('Java', '11 — primary language'),
    ('Maven', '3.6+ — build & dependency management'),
    ('Serenity BDD', '4.0.19 — reporting & step orchestration'),
    ('Cucumber', '7.14.0 — BDD feature files & step definitions'),
    ('Selenium WebDriver', 'via Serenity — browser automation'),
    ('WebDriverManager', '5.5.3 — automatic driver binary management'),
    ('JUnit 4 / 5', '4.13.2 / 5.10.0 — test runners'),
    ('AssertJ', '3.24.2 — fluent assertions'),
    ('SLF4J', '2.0.9 — logging'),
]
for c1, c2 in rows:
    r = table.add_row()
    r.cells[0].text = c1
    r.cells[1].text = c2

doc.add_paragraph()

# ── 2. Project Structure ─────────────────────────────────────────────────────

add_heading(doc, '2. Project Structure', 1)
add_code_block(doc,
    'openemr-automation/\n'
    '├── pom.xml                          Maven build configuration\n'
    '├── serenity.properties              Serenity BDD runtime configuration\n'
    '└── src/test/\n'
    '    ├── java/com/openemr/\n'
    '    │   ├── pages/                   Page Object Model classes\n'
    '    │   │   ├── BasePage.java\n'
    '    │   │   ├── LoginPage.java\n'
    '    │   │   └── DashboardPage.java\n'
    '    │   ├── steps/                   Cucumber Step Definitions\n'
    '    │   │   ├── LoginSteps.java\n'
    '    │   │   └── DashboardSteps.java\n'
    '    │   ├── runners/                 Test Runner classes\n'
    '    │   │   ├── TestRunner.java      (smoke tag only)\n'
    '    │   │   └── AllTestsRunner.java  (all tests)\n'
    '    │   └── utils/                   Utility / support classes\n'
    '    │       ├── ConfigManager.java\n'
    '    │       ├── WebDriverUtils.java\n'
    '    │       ├── TestDataUtils.java\n'
    '    │       ├── Hooks.java\n'
    '    │       └── SinglePageReportGenerator.java\n'
    '    └── resources/features/          Cucumber feature files\n'
    '        ├── login.feature\n'
    '        └── dashboard.feature\n'
)

# ── 3. Framework Flow ─────────────────────────────────────────────────────────

add_heading(doc, '3. Framework Execution Flow', 1)
add_paragraph(doc,
    'The diagram below describes the end-to-end execution sequence when '
    'mvn clean verify is run.')

add_heading(doc, 'Step-by-Step Flow', 2)

steps = [
    ('1. Maven Build Triggered',
     'mvn clean verify compiles all source files under src/test/java and copies '
     'resources from src/test/resources to target/test-classes.'),
    ('2. Surefire Plugin Picks Up Runners',
     'Maven Surefire scans for classes matching **/*Runner.java and **/*Test.java. '
     'It finds TestRunner and AllTestsRunner and executes them.'),
    ('3. Cucumber Parses Feature Files',
     'Each runner points Cucumber at src/test/resources/features/. Cucumber reads '
     'the .feature files, matches each Gherkin step to a method in the steps/ package '
     '(glue = "com.openemr.steps"), and builds an execution plan.'),
    ('4. Hooks.setUp() Fires (@Before)',
     'Before every scenario, Hooks.setUp() logs the scenario name and tags, and '
     'records metadata into the Serenity session via Serenity.recordReportData().'),
    ('5. Serenity Manages the Browser',
     'Serenity BDD injects Page Object instances annotated with @Steps. It uses '
     'serenity.properties (webdriver.driver=chrome) to launch the browser via '
     'WebDriverManager, which downloads the correct ChromeDriver binary automatically.'),
    ('6. Step Definitions Delegate to Page Objects',
     'Each @Given / @When / @Then method in LoginSteps or DashboardSteps calls a '
     'method on the injected Page Object (LoginPage, DashboardPage). Page Object '
     'methods are annotated with @Step so Serenity records them in the report.'),
    ('7. Page Objects Interact with the Browser',
     'Page Objects extend BasePage (which extends Serenity\'s PageObject). Locators '
     'are declared with @FindBy. BasePage provides shared helpers: '
     'waitForElementToBeVisible(), waitForElementToBeClickable(), getCurrentUrl(), etc.'),
    ('8. Assertions Validate Outcomes',
     'Step definitions use AssertJ (assertThat(...).isTrue() etc.) to assert expected '
     'outcomes. A failed assertion marks the scenario as FAILED in Serenity.'),
    ('9. Hooks.tearDown() Fires (@After)',
     'After every scenario, Hooks.tearDown() logs the result. Serenity automatically '
     'restarts the browser between scenarios because serenity.restart.browser.for.each=scenario.'),
    ('10. Serenity Aggregate Report Generated',
     'The serenity-maven-plugin aggregate goal runs in the post-integration-test phase '
     'and produces the full HTML report at target/site/serenity/index.html.'),
    ('11. Single Page Report Generated',
     'The exec-maven-plugin runs SinglePageReportGenerator.main() in the verify phase. '
     'It reads target/site/serenity/summary.txt and writes a self-contained '
     'OpenEMR-Test-Report.html to the same directory.'),
]

for title_text, detail in steps:
    p = doc.add_paragraph()
    p.add_run(title_text).bold = True
    p.add_run(' — ' + detail)

doc.add_paragraph()

# ── 4. Component Deep-Dive ────────────────────────────────────────────────────

add_heading(doc, '4. Component Deep-Dive', 1)

add_heading(doc, '4.1  Feature Files  (src/test/resources/features/)', 2)
add_paragraph(doc,
    'Feature files are written in Gherkin (Given / When / Then). They describe '
    'business behaviour without any code. Two feature files exist today:')
add_bullet(doc, 'login.feature — 8 scenarios covering successful login, invalid credentials, empty fields, and a Scenario Outline for data-driven login.')
add_bullet(doc, 'dashboard.feature — 5 scenarios covering dashboard visibility, Calendar / Patient / Reports navigation, and logout.')
add_paragraph(doc, 'Tags in use:')

tag_table = doc.add_table(rows=1, cols=2)
tag_table.style = 'Table Grid'
th = tag_table.rows[0].cells
th[0].text = 'Tag'
th[1].text = 'Purpose'
for run in th[0].paragraphs[0].runs + th[1].paragraphs[0].runs:
    run.bold = True
for tag, purpose in [
    ('@smoke', 'Critical happy-path scenarios run on every build'),
    ('@login', 'All login-related scenarios'),
    ('@dashboard', 'Dashboard visibility and module access'),
    ('@navigation', 'Navigation to Calendar, Patient, Reports'),
    ('@negative', 'Invalid credential and error-handling scenarios'),
    ('@logout', 'Logout flow'),
]:
    r = tag_table.add_row()
    r.cells[0].text = tag
    r.cells[1].text = purpose

doc.add_paragraph()

add_heading(doc, '4.2  Step Definitions  (steps/)', 2)
add_paragraph(doc,
    'Step definition classes map Gherkin sentences to Java methods using Cucumber '
    'annotations (@Given, @When, @Then). Page Objects are injected with @Steps.')
add_bullet(doc, 'LoginSteps.java — 14 step methods covering navigation, credential entry, login button click, and result assertions.')
add_bullet(doc, 'DashboardSteps.java — 5 step methods covering module navigation, logout, and redirect assertion.')
add_paragraph(doc,
    'Important: step text must match the Gherkin sentence exactly (including parameter '
    'placeholders such as {string}).')

add_heading(doc, '4.3  Page Objects  (pages/)', 2)
add_paragraph(doc,
    'Each page class encapsulates the locators and actions for one screen.')

add_bullet(doc, 'BasePage — extends Serenity PageObject. Provides waitForPageToLoad(), waitForElementToBeVisible(), waitForElementToBeClickable(), getCurrentUrl(), getPageTitle().')
add_bullet(doc, 'LoginPage — locators for username field (#authUser), password field (#clearPass), login button (#login-button), error message (.alert.alert-danger). Methods: navigateToLoginPage(), enterUsername(), enterPassword(), clickLoginButton(), loginWith(), isLoginSuccessful(), clearLoginForm().')
add_bullet(doc, 'DashboardPage — locators for sidebar, content wrapper, user dropdown, logout link, and module links. Methods: isDashboardDisplayed(), isUserLoggedIn(), logout(), navigateToCalendar(), navigateToPatient(), navigateToReports().')

add_heading(doc, '4.4  Runners  (runners/)', 2)
add_bullet(doc, 'TestRunner.java — runs only scenarios tagged @smoke. Use for quick CI smoke checks.')
add_bullet(doc, 'AllTestsRunner.java — runs all scenarios regardless of tag. Use for full regression.')
add_paragraph(doc,
    'Both runners use @RunWith(Cucumber.class) with @CucumberOptions pointing features '
    'at src/test/resources/features and glue at com.openemr.steps. Reports are written '
    'to target/cucumber-reports/ in HTML, JSON, and JUnit XML formats.')

add_heading(doc, '4.5  Utilities  (utils/)', 2)

add_bullet(doc, 'ConfigManager — singleton that loads serenity.properties then overlays System properties. Exposes getBaseUrl(), getUsername(), getPassword(), getBrowser(), getImplicitWait(), getExplicitWait(), getEnvironment().')
add_bullet(doc, 'WebDriverUtils — factory that creates Chrome, Firefox, or Edge WebDriver instances using WebDriverManager. Applies implicit wait, page-load timeout, and window maximise. Provides quitDriver().')
add_bullet(doc, 'TestDataUtils — generates valid/invalid credentials from ConfigManager, random strings, random emails, random patient IDs, and timestamps. Inner class Credentials bundles username + password.')
add_bullet(doc, 'Hooks — Cucumber @Before / @After hooks. setUp() logs scenario name and tags; tearDown() logs pass/fail status.')
add_bullet(doc, 'SinglePageReportGenerator — reads target/site/serenity/summary.txt after the full report is built and writes a self-contained OpenEMR-Test-Report.html.')

add_heading(doc, '4.6  Configuration  (serenity.properties)', 2)

cfg_table = doc.add_table(rows=1, cols=2)
cfg_table.style = 'Table Grid'
ch = cfg_table.rows[0].cells
ch[0].text = 'Property'
ch[1].text = 'Description'
for run in ch[0].paragraphs[0].runs + ch[1].paragraphs[0].runs:
    run.bold = True
for prop, desc in [
    ('webdriver.driver', 'Browser to use: chrome | firefox | edge'),
    ('base.url', 'Login page URL of the target OpenEMR instance'),
    ('environment', 'Logical environment label (demo, staging, prod)'),
    ('test.username / test.password', 'Default credentials used by step definitions'),
    ('serenity.outputDirectory', 'Where Serenity writes report files'),
    ('serenity.take.screenshots', 'FOR_FAILURES — screenshot on failure only'),
    ('serenity.restart.browser.for.each', 'scenario — fresh browser per scenario'),
    ('webdriver.timeouts.implicitlywait', 'Implicit wait in milliseconds (default 10000)'),
    ('webdriver.wait.for.timeout', 'Explicit wait in milliseconds (default 30000)'),
    ('serenity.logging', 'VERBOSE — detailed step logging'),
]:
    r = cfg_table.add_row()
    r.cells[0].text = prop
    r.cells[1].text = desc

doc.add_paragraph()

# ── 5. Running Tests ──────────────────────────────────────────────────────────

add_heading(doc, '5. Running Tests', 1)

add_heading(doc, 'Full test run', 2)
add_code_block(doc, 'mvn clean verify')

add_heading(doc, 'Run by tag', 2)
add_code_block(doc, 'mvn clean verify -Dcucumber.filter.tags="@smoke"')
add_code_block(doc, 'mvn clean verify -Dcucumber.filter.tags="@login"')
add_code_block(doc, 'mvn clean verify -Dcucumber.filter.tags="@negative"')

add_heading(doc, 'Override browser', 2)
add_code_block(doc, 'mvn clean verify -Dwebdriver.driver=firefox')
add_code_block(doc, 'mvn clean verify -Dwebdriver.driver=edge')

add_heading(doc, 'Override credentials', 2)
add_code_block(doc, 'mvn clean verify -Dtest.username=<username> -Dtest.password=<password>')

add_heading(doc, 'Regenerate reports only', 2)
add_code_block(doc, 'mvn serenity:aggregate')

add_heading(doc, 'Report locations', 2)
add_bullet(doc, 'Full Serenity report:   target/site/serenity/index.html')
add_bullet(doc, 'Single page summary:    target/site/serenity/OpenEMR-Test-Report.html')
add_bullet(doc, 'Cucumber HTML report:   target/cucumber-reports/index.html')
add_bullet(doc, 'Cucumber JSON:          target/cucumber-reports/Cucumber.json')

doc.add_paragraph()

# ── 6. Maintenance Guide ──────────────────────────────────────────────────────

add_heading(doc, '6. Maintenance Guide', 1)

add_heading(doc, '6.1  Updating Locators', 2)
add_paragraph(doc,
    'When the OpenEMR UI changes, locators in the Page Object classes must be updated. '
    'All locators are declared as @FindBy fields — no locator strings are scattered '
    'through step definitions.')
add_paragraph(doc, 'Example — changing the login button locator:')
add_code_block(doc,
    '// Before\n'
    '@FindBy(id = "login-button")\n'
    'private WebElementFacade loginButton;\n\n'
    '// After (if the id changes to "btn-login")\n'
    '@FindBy(id = "btn-login")\n'
    'private WebElementFacade loginButton;'
)

add_heading(doc, '6.2  Updating Test Data', 2)
add_paragraph(doc,
    'Default credentials and the base URL are stored in serenity.properties. '
    'Change them there to affect all tests without touching Java code:')
add_code_block(doc,
    'test.username=new_admin\n'
    'test.password=new_password\n'
    'base.url=https://your-openemr-instance/interface/login/login.php?site=default'
)
add_paragraph(doc,
    'For dynamic or randomly generated data, add helper methods to TestDataUtils.')

add_heading(doc, '6.3  Updating Timeouts', 2)
add_paragraph(doc, 'Edit serenity.properties:')
add_code_block(doc,
    'webdriver.timeouts.implicitlywait=15000\n'
    'webdriver.wait.for.timeout=45000'
)

add_heading(doc, '6.4  Updating Dependencies', 2)
add_paragraph(doc,
    'All dependency versions are centralised in the <properties> block of pom.xml. '
    'To upgrade Serenity BDD:')
add_code_block(doc, '<serenity.version>4.1.0</serenity.version>')
add_paragraph(doc,
    'Run mvn clean compile after any version change to verify compatibility.')

# ── 7. Adding New Automation ──────────────────────────────────────────────────

add_heading(doc, '7. Adding New Automation', 1)

add_heading(doc, '7.1  Adding a New Feature File', 2)
add_paragraph(doc, 'Create a .feature file in src/test/resources/features/:')
add_code_block(doc,
    '# src/test/resources/features/patient.feature\n'
    'Feature: Patient Management\n'
    '  As a healthcare provider\n'
    '  I want to manage patient records\n\n'
    '  @smoke @patient\n'
    '  Scenario: Search for an existing patient\n'
    '    Given the user is logged into OpenEMR\n'
    '    When the user searches for patient "<name>"\n'
    '    Then the patient record should be displayed'
)

add_heading(doc, '7.2  Adding a New Page Object', 2)
add_paragraph(doc, 'Create a class in src/test/java/com/openemr/pages/ that extends BasePage:')
add_code_block(doc,
    'package com.openemr.pages;\n\n'
    'import net.serenitybdd.annotations.Step;\n'
    'import net.serenitybdd.core.annotations.findby.FindBy;\n'
    'import net.serenitybdd.core.pages.WebElementFacade;\n\n'
    'public class PatientPage extends BasePage {\n\n'
    '    @FindBy(id = "patient-search-input")\n'
    '    private WebElementFacade searchInput;\n\n'
    '    @FindBy(css = ".patient-result-row")\n'
    '    private WebElementFacade patientResult;\n\n'
    '    @Step("Search for patient: {0}")\n'
    '    public void searchForPatient(String name) {\n'
    '        waitForElementToBeVisible(searchInput);\n'
    '        searchInput.sendKeys(name);\n'
    '    }\n\n'
    '    @Step("Check if patient result is displayed")\n'
    '    public boolean isPatientResultDisplayed() {\n'
    '        return patientResult.isVisible();\n'
    '    }\n'
    '}'
)

add_heading(doc, '7.3  Adding New Step Definitions', 2)
add_paragraph(doc, 'Create a class in src/test/java/com/openemr/steps/:')
add_code_block(doc,
    'package com.openemr.steps;\n\n'
    'import com.openemr.pages.PatientPage;\n'
    'import io.cucumber.java.en.Then;\n'
    'import io.cucumber.java.en.When;\n'
    'import net.serenitybdd.annotations.Steps;\n'
    'import static org.assertj.core.api.Assertions.assertThat;\n\n'
    'public class PatientSteps {\n\n'
    '    @Steps\n'
    '    private PatientPage patientPage;\n\n'
    '    @When("the user searches for patient {string}")\n'
    '    public void theUserSearchesForPatient(String name) {\n'
    '        patientPage.searchForPatient(name);\n'
    '    }\n\n'
    '    @Then("the patient record should be displayed")\n'
    '    public void thePatientRecordShouldBeDisplayed() {\n'
    '        assertThat(patientPage.isPatientResultDisplayed())\n'
    '            .as("Patient result should be visible")\n'
    '            .isTrue();\n'
    '    }\n'
    '}'
)
add_paragraph(doc,
    'No runner changes are needed — Cucumber discovers step definitions automatically '
    'because the glue path com.openemr.steps covers all classes in that package.')

add_heading(doc, '7.4  Adding a New Tag / Runner', 2)
add_paragraph(doc,
    'To create a dedicated runner for a new module (e.g. patient tests):')
add_code_block(doc,
    'package com.openemr.runners;\n\n'
    'import io.cucumber.junit.Cucumber;\n'
    'import io.cucumber.junit.CucumberOptions;\n'
    'import org.junit.runner.RunWith;\n\n'
    '@RunWith(Cucumber.class)\n'
    '@CucumberOptions(\n'
    '    features = "src/test/resources/features",\n'
    '    glue = "com.openemr.steps",\n'
    '    plugin = { "pretty", "html:target/cucumber-reports" },\n'
    '    tags = "@patient"\n'
    ')\n'
    'public class PatientTestRunner {}'
)

add_heading(doc, '7.5  Adding Test Data Helpers', 2)
add_paragraph(doc,
    'Add static methods to TestDataUtils for any new data needs:')
add_code_block(doc,
    'public static String generateRandomPatientName() {\n'
    '    return "Patient_" + generateRandomString(6);\n'
    '}'
)

doc.add_paragraph()

# ── 8. Checklist ─────────────────────────────────────────────────────────────

add_heading(doc, '8. New Automation Checklist', 1)
checklist = [
    'Create .feature file with Gherkin scenarios and appropriate tags',
    'Create Page Object class extending BasePage with @FindBy locators and @Step methods',
    'Create Step Definition class with @Steps-injected page objects and Cucumber annotations',
    'Verify step text in feature file matches step definition method signatures exactly',
    'Add test data helpers to TestDataUtils if new data generation is needed',
    'Run mvn clean verify to confirm compilation and test execution succeed',
    'Review target/site/serenity/index.html to confirm new scenarios appear in the report',
]
for item in checklist:
    add_bullet(doc, '☐  ' + item)

doc.add_paragraph()

# ── 9. Troubleshooting ────────────────────────────────────────────────────────

add_heading(doc, '9. Troubleshooting', 1)

trouble_table = doc.add_table(rows=1, cols=2)
trouble_table.style = 'Table Grid'
th = trouble_table.rows[0].cells
th[0].text = 'Issue'
th[1].text = 'Resolution'
for run in th[0].paragraphs[0].runs + th[1].paragraphs[0].runs:
    run.bold = True
for issue, fix in [
    ('Step not found / Undefined step', 'Ensure step text in .feature matches the @Given/@When/@Then annotation exactly, including {string} placeholders.'),
    ('Element not found / NoSuchElementException', 'Update the @FindBy locator in the Page Object. Use browser DevTools to verify the selector.'),
    ('Timeout / slow page load', 'Increase webdriver.timeouts.implicitlywait and webdriver.wait.for.timeout in serenity.properties.'),
    ('Wrong browser version', 'WebDriverManager resolves this automatically. Ensure internet access is available on first run.'),
    ('SSL certificate errors', 'Add --ignore-certificate-errors to chrome.switches in serenity.properties.'),
    ('Single page report not generated', 'Ensure mvn clean verify completes the post-integration-test phase so summary.txt exists before verify phase runs.'),
    ('Compilation error — text blocks', 'Text blocks require Java 15+. The project targets Java 11; use StringBuilder for multi-line strings.'),
]:
    r = trouble_table.add_row()
    r.cells[0].text = issue
    r.cells[1].text = fix

doc.add_paragraph()

# ── Save ──────────────────────────────────────────────────────────────────────

output_path = '/Users/abdulmajt/openemr-automation/OpenEMR_Automation_Framework_Documentation.docx'
doc.save(output_path)
print('Document saved to:', output_path)
