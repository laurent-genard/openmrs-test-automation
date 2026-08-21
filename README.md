# OpenMRS Cucumber Hybrid Automation Kata

This project implements a robust, business-readable test automation framework for OpenMRS using a hybrid BDD approach. The framework combines REST Assured for API testing and backend state management with Selenium for UI verification, enabling efficient and maintainable end-to-end testing.
## Hybrid Testing Strategy

The hybrid approach addresses the fragility of pure UI automation by:

- Using REST APIs to establish or modify precise backend state (patient creation, updates)
- Sharing dynamic state between API and UI layers through scenario-scoped context objects
- Verifying the resulting behavior through the UI
- Expressing business intent through declarative Cucumber/Gherkin scenarios

This pattern reduces test execution time, improves reliability, and keeps scenarios focused on business value rather than implementation details.

**Example: API-to-UI Integration**

In `patient_data_consistency.feature`, a patient is created via the API, then searched for and verified in the UI:

```gherkin
Background:
  Given a patient has been registered through the API
  And I am on the patient search page

Scenario: Find a patient registered through the API
  When I search for the patient in the application
  Then the patient should be displayed in the search results
```

The API-generated patient UUID and identifier are stored in `PatientContext` and reused by UI steps.

## Technology Stack

| Technology | Version | Purpose |
|------------|---------|---------|
| Java | 25 | Language |
| Spring Boot | 4.1.0 | Dependency injection, configuration management |
| Cucumber | 7.34.4 | BDD test execution |
| TestNG | (via Cucumber) | Test runner and parallel execution |
| Selenium | 4.45.0 | UI automation |
| REST Assured | 6.0.0 | API automation |
| Jackson | (via Spring Boot) | JSON processing |
| Lombok | 1.18.46 | Boilerplate reduction |
| AssertJ | (via Spring Boot) | Fluent assertions |
| Maven | 3.x | Build and dependency management |

## Architecture

The framework follows strict separation of concerns across multiple layers:

### Features
- Declarative Gherkin scenarios organized by type (`ui/`, `api/`, `integration/`)
- Business-focused language without implementation details
- Tags for categorization: `@smoke`, `@negative`, `@integration`, `@requiresUiLogin`

### Step Definitions
- Thin coordinators that delegate to flows and context objects
- Organized by domain: `steps.api`, `steps.ui`, `steps.shared`
- No direct Selenium or REST Assured calls

### Flows
- **UI Flows** (`flows.ui`): Orchestrate multi-step UI interactions (login, patient registration)
- **API Flows** (`flows.api`): Orchestrate API operations with payload preparation and response handling
- Encapsulate business logic and state transitions

### Page Objects
- Represent UI pages and components
- Extend `BasePage` for common functionality
- Use explicit waits through `WebDriverWaiter`
- Delegate locator definitions to separate locator classes

### Locator Classes
- Centralized Selenium locator definitions in `pages.locators` package
- Encapsulated from step definitions and page logic
- CSS selectors for maintainability

### API Clients
- Specialized clients for OpenMRS API endpoints (`PatientApiClient`, `IdentifierApiClient`)
- Extend `OpenMrsApiClient` for shared REST Assured configuration
- Centralized authentication via `RestAssuredClient`

### Context/State
- `PatientContext`: Scenario-scoped storage for patient data (UUID, identifier, identifier type UUID)
- `ApiResponseContext`: Scenario-scoped storage for API responses
- Annotated with `@ScenarioScope` for automatic lifecycle management
- Enables state sharing between API setup and UI verification steps

### Models/DTOs
- Domain models in `models` package (`PatientData`, `Identifier`, `Gender`)
- API DTOs in `api.dto` package (`CreatePatientRequest`, `PersonRequest`)
- Java records for immutable data carriers, with Lombok builders where useful

### Test-Data Factories
- `PatientDataFactory` and `PersonDataFactory` generate valid test data
- Centralized test data creation for consistency

### JSON Utilities/Templates
- JSON payload templates in `testdata/payloads/api/`
- `JsonUtil` for loading and manipulating JSON
- `JsonOverride` model for field-level overrides in negative testing
- JSON Pointer-based field targeting for precise payload manipulation

### Configuration
- `CucumberSpringConfiguration`: Bootstrap Spring context for Cucumber
- `UiProperties` and `ApiProperties`: Type-safe configuration via `@ConfigurationProperties`
- Profile-based configuration (default: `prod`)

### Runners
- `AllTests`: Complete test suite
- `ApiTests`: API-only scenarios
- `UiTests`: UI-only scenarios
- `SmokeTests`: Scenarios tagged with `@smoke`
- `IntegrationTests`: Hybrid API-to-UI scenarios

## Project Structure

```
src/
├── main/java/org/example/automation/
│   ├── api/
│   │   └── RestAssuredClient.java          # Centralized REST Assured config
│   ├── config/
│   │   └── WebDriverProperties.java        # WebDriver configuration
│   ├── driver/
│   │   ├── BrowserOptionsFactory.java      # Browser-specific options
│   │   ├── BrowserType.java                # Browser enum
│   │   ├── WebDriverContext.java           # ThreadLocal driver management
│   │   ├── WebDriverFactory.java           # Driver instantiation
│   │   └── WebDriverWaiter.java            # Explicit wait utilities
│   ├── models/
│   │   └── JsonOverride.java               # JSON override model
│   ├── pages/
│   │   └── BasePage.java                   # Base page with common utilities
│   ├── utils/
│   │   ├── JsonPointerUtil.java            # JSON Pointer parsing
│   │   ├── JsonUtil.java                   # JSON load/override utilities
│   │   ├── JsonValueFactory.java           # JSON value creation
│   │   └── ResourceUtil.java               # Resource loading
│   └── AutomationApplication.java         # Spring Boot main class
└── test/java/org/example/openmrs/
    ├── api/
    │   ├── ApiSession.java                 # API session management
    │   ├── client/
    │   │   ├── IdentifierApiClient.java
    │   │   ├── OpenMrsApiClient.java       # Base API client
    │   │   ├── PatientApiClient.java
    │   │   └── PatientIdentifierTypeApiClient.java
    │   └── dto/
    │       ├── CreatePatientRequest.java
    │       ├── PatientIdentifierRequest.java
    │       ├── PersonNameRequest.java
    │       ├── PersonRequest.java
    │       └── UpdatePatientIdentifierRequest.java
    ├── config/
    │   ├── ApiProperties.java              # API configuration
    │   ├── CucumberSpringConfiguration.java # Cucumber/Spring bootstrap
    │   ├── JsonMapperConfiguration.java     # Jackson configuration
    │   └── UiProperties.java               # UI configuration
    ├── context/
    │   ├── ApiResponseContext.java         # Scenario-scoped API response
    │   └── PatientContext.java             # Scenario-scoped patient data
    ├── flows/
    │   ├── api/
    │   │   ├── ApiPatientCreationFlow.java  # Patient creation orchestration
    │   │   └── ApiPatientUpdateFlow.java    # Patient update orchestration
    │   └── ui/
    │       ├── CredentialValidity.java     # Login credential enum
    │       ├── PersonCreationResult.java
    │       ├── UiLoginFlow.java             # Login orchestration
    │       ├── UiPatientRegistrationFlow.java
    │       └── UiPersonCreationFlow.java
    ├── hooks/
    │   └── ui/
    │       └── UiHooks.java                 # WebDriver lifecycle hooks
    ├── models/
    │   ├── Gender.java
    │   ├── Identifier.java
    │   ├── IdentifierType.java
    │   ├── PatientData.java
    │   ├── PersonData.java
    │   └── PersonField.java
    ├── pages/
    │   ├── CreatePatientPage.java
    │   ├── CreatePersonPage.java
    │   ├── FindPatientPage.java
    │   ├── HomePage.java
    │   ├── LoginPage.java
    │   ├── OpenMrsPage.java
    │   ├── PatientDashboardPage.java
    │   ├── SimilarPeoplePage.java
    │   └── locators/
    │       ├── CreatePatientPageLocators.java
    │       ├── CreatePersonPageLocators.java
    │       ├── FindPatientPageLocators.java
    │       ├── HomePageLocators.java
    │       ├── LoginPageLocators.java
    │       ├── OpenMrsPageLocators.java
    │       ├── PatientDashboardPageLocators.java
    │       └── SimilarPeoplePageLocators.java
    ├── runners/
    │   ├── AllTests.java                   # Complete suite
    │   ├── ApiTests.java                   # API-only
    │   ├── IntegrationTests.java           # Hybrid scenarios
    │   ├── SmokeTests.java                 # Smoke tests
    │   └── UiTests.java                    # UI-only
    ├── steps/
    │   ├── api/
    │   │   ├── ApiSteps.java
    │   │   ├── PatientCreationSteps.java
    │   │   ├── PatientRetrievalSteps.java
    │   │   └── PatientUpdateSteps.java
    │   ├── shared/
    │   │   ├── DataTableTypes.java         # Cucumber DataTable types
    │   │   ├── ParameterTypes.java         # Cucumber ParameterTypes
    │   │   └── PatientSteps.java          # Shared patient steps
    │   └── ui/
    │       ├── LoginSteps.java
    │       ├── OpenMrsSteps.java
    │       ├── PatientRegistrationSteps.java
    │       └── PatientSearchSteps.java
    ├── testdata/
    │   ├── PatientDataFactory.java
    │   └── PersonDataFactory.java
    └── resources/
        ├── application.yml                  # Base configuration
        ├── config/
        │   └── application-prod.yml         # Production environment
        ├── features/
        │   ├── api/
        │   │   ├── 200-flow/
        │   │   │   ├── patient_retrieval.feature
        │   │   │   └── patient_update.feature
        │   │   ├── 201-flow/
        │   │   │   └── patient_creation.feature
        │   │   ├── 400-flow/
        │   │   │   └── patient_creation.feature
        │   │   └── 404-flow/
        │   │       ├── patient_retrieval.feature
        │   │       └── patient_update.feature
        │   ├── integration/
        │   │   └── patient_data_consistency.feature
        │   └── ui/
        │       ├── login.feature
        │       ├── patient_registration.feature
        │       └── patient_search.feature
        └── testdata/
            └── payloads/
                └── api/
                    └── patient/
                        ├── create-patient.json
                        └── update-patient-identifier.json
```

## Test Coverage

### UI

- **Login**: Valid and invalid credential authentication
- **Patient Search**: Search for existing and non-existing patients
- **Patient Registration**: Register patients with valid information and validate missing mandatory fields

### API

- **Patient Creation** (201): Create patients with valid information
- **Patient Retrieval** (200): Retrieve existing patients with full details
- **Patient Update** (200): Update patient identifiers
- **Negative Validations** (400): Reject requests with missing required fields or invalid identifier types
- **Negative Validations** (404): Reject retrieval/update of non-existing patients or identifiers

### Hybrid / Integration

- **API-to-UI Data Consistency**: Verify patients created via API appear in UI search results
- **API Update to UI Verification**: Verify identifier updates via API are reflected in UI search results

### Not Implemented

- Visit Management UI coverage was not implemented within the kata timebox.

## Cucumber / BDD Design

### Declarative Gherkin

Scenarios focus on business behavior rather than implementation:

```gherkin
Scenario: Create a patient with valid information
  When I send a patient creation request
  Then the response status should be 201
```

### Reusable Step Definitions

Steps are designed for reuse across scenarios. For example, "Given a patient has been registered" is used in both API retrieval and integration scenarios.

### ParameterType and DataTableType

- `ParameterTypes` defines custom parameter types (e.g., `PersonField` for "name|birthdate or age|gender")
- `DataTableTypes` maps DataTables to domain objects (e.g., `JsonOverride` for API field overrides)

### Scenario State Sharing

- `@ScenarioScope` annotation on context beans ensures state isolation
- `PatientContext` stores patient UUID, identifier, and identifier type UUID for reuse across steps
- `ApiResponseContext` stores API responses for assertion steps

### Tags

- `@smoke`: Critical path scenarios for quick feedback
- `@negative`: Error handling and validation scenarios
- `@integration`: Hybrid API-to-UI scenarios
- `@requiresUiLogin`: Scenarios requiring UI authentication (triggers login hook)

## Configuration

### Spring Configuration

The framework uses Spring Boot for dependency injection and configuration management:

- `CucumberSpringConfiguration` bootstraps the Spring context for Cucumber
- Profile-based configuration via `spring.profiles.active` (default: `prod`)
- Optional credentials file loading via `classpath:config/credentials-${spring.profiles.active}.properties`

### Environment Configuration

The project targets the OpenMRS O3 environment:

- **UI Base URL**: `https://o3.openmrs.org/openmrs/`
- **API Base URL**: `https://o3.openmrs.org/openmrs/`

This differs from the kata reference URL (demo.openmrs.org), as the implementation targets the working OpenMRS/O3 environment.

### WebDriver Configuration

WebDriver settings are externalized in `application.yml`:

```yaml
test:
  webdriver:
    browser: chrome
    headless: false
    page-load-timeout: 30s
    script-timeout: 30s
    explicit-wait-timeout: 10s
    polling-interval: 200ms
    window:
      width: 1920
      height: 1080
```

### Credentials Configuration

Credentials are externalized through environment variables:

```yaml
ui:
  username: ${OPENMRS_UI_USERNAME}
  password: ${OPENMRS_UI_PASSWORD}

api:
  username: ${OPENMRS_API_USERNAME}
  password: ${OPENMRS_API_PASSWORD}
```

## Credentials and Secrets

Credentials are never hardcoded in the repository. They are supplied through:

- **Local execution**: Environment variables or a local `credentials-prod.properties` file
- **CI execution**: GitHub Secrets

The workflow expects the following secrets:

- `OPENMRS_API_USERNAME`
- `OPENMRS_API_PASSWORD`
- `OPENMRS_UI_USERNAME`
- `OPENMRS_UI_PASSWORD`

## Prerequisites

- Java 25
- Maven 3.x
- Chrome browser (for UI tests)
- Git (for cloning the repository)

## Running the Tests

### Complete Suite

```bash
mvn clean test -Dtest=AllTests
```

### API Tests Only

```bash
mvn clean test -Dtest=ApiTests
```

### UI Tests Only

```bash
mvn clean test -Dtest=UiTests
```

### Smoke Tests

```bash
mvn clean test -Dtest=SmokeTests
```

### Integration Tests

```bash
mvn clean test -Dtest=IntegrationTests
```

### Headless Execution

For headless execution (used in CI), set the environment variable:

```bash
export TEST_WEBDRIVER_HEADLESS=true
mvn clean test -Dtest=AllTests
```

Or configure directly in `application.yml`:

```yaml
test:
  webdriver:
    headless: true
```

## pom.xml Structure

### Java Compiler Configuration

- Java 25 target via `<release>25</release>`
- Parameter name preservation for Spring reflection
- Lombok annotation processing

### Dependency Management

- Cucumber BOM for aligned Cucumber versions
- REST Assured BOM for aligned REST Assured versions
- Spring Boot parent for dependency management

### Major Test Dependencies

- `cucumber-java`: Step definition support
- `cucumber-testng`: TestNG integration
- `cucumber-spring`: Spring context integration
- `selenium-java`: WebDriver support
- `rest-assured`: API testing
- `assertj-core`: Fluent assertions
- `lombok`: Boilerplate reduction

### Surefire/TestNG Configuration

- TestNG DataProvider parallelism configured via `dataproviderthreadcount` property
- Default thread count: 4 (configurable via `test.parallel.thread-count`)
- Cucumber scenario parallelism controlled by TestNG, not Surefire

## Parallel Execution

The framework supports parallel scenario execution through:

- TestNG `@DataProvider(parallel = true)` in all runners
- ThreadLocal-based `WebDriverContext` for thread-safe driver instances
- Scenario-scoped context beans (`@ScenarioScope`) for state isolation
- Configurable parallel thread count via Maven property

Each parallel thread receives its own WebDriver instance, ensuring no cross-thread interference.

## Stability / Flake Resistance

The framework implements several mechanisms to ensure test stability:

- **Explicit Waits**: `WebDriverWaiter` provides dynamic waiting with configurable timeouts and polling intervals
- **No Static Sleeps**: No `Thread.sleep()` calls; all synchronization uses explicit waits
- **Page-State Checks**: Page Objects use explicit waits before interacting with elements
- **Scenario-Isolated Drivers**: ThreadLocal WebDriver instances prevent cross-scenario interference
- **Selenium Manager**: Automatic driver binary management via Selenium 4.45.0
- **Failure Logging**: `UiHooks` captures screenshots on scenario failure
- **REST Assured Logging**: Automatic request/response logging on validation failures

## 📊 Reporting, Observability, and CI/CD

### Test Reports

#### Cucumber HTML Reports

Each runner generates a dedicated HTML report:

- **AllTests**: `target/cucumber-reports/all-tests.html`
- **ApiTests**: `target/cucumber-reports/api-tests.html`
- **UiTests**: `target/cucumber-reports/ui-tests.html`
- **SmokeTests**: `target/cucumber-reports/smoke-tests.html`
- **IntegrationTests**: `target/cucumber-reports/integration-tests.html`

To view a report, open the corresponding HTML file in a browser after test execution.

#### JSON Reports

JSON reports are also generated for CI/CD integration:

- Located in `target/cucumber-reports/` with `.json` extension
- Used by CI systems for test result aggregation

#### Surefire Reports

TestNG XML reports are generated in:

- `target/surefire-reports/`
- Compatible with CI/CD systems and test result aggregators

### Continuous Integration

The GitHub Actions workflow (`.github/workflows/all-tests.yml`) executes the complete test suite:

#### Triggers

- Push to `main` branch
- Pull requests to `main` branch

#### Execution Steps

1. **Checkout repository**: Uses `actions/checkout@v4`
2. **Set up Java**: Uses `actions/setup-java@v4` with Temurin distribution, Java 25, and Maven cache
3. **Run tests**: Executes `mvn clean test -Dtest=AllTests` with headless WebDriver
4. **Upload Cucumber report**: Uploads `target/cucumber-reports/all-tests.html` as artifact
5. **Upload Surefire reports**: Uploads `target/surefire-reports/` as artifact

#### Environment Variables

The workflow sets:

- `OPENMRS_API_USERNAME`, `OPENMRS_API_PASSWORD` from GitHub Secrets
- `OPENMRS_UI_USERNAME`, `OPENMRS_UI_PASSWORD` from GitHub Secrets
- `TEST_WEBDRIVER_HEADLESS=true` for headless execution

#### CI Environment Constraint

The complete test suite is configured to run in GitHub Actions using GitHub-hosted runners.

Requests from GitHub-hosted runners to the public OpenMRS/O3 environment currently receive HTTP `403 Forbidden`, including REST API requests used to establish test state. As a result, API, UI, and hybrid scenarios that depend on the remote OpenMRS environment cannot currently complete successfully in CI.

The complete suite remains enabled in the workflow rather than excluding affected tests to produce an artificial green build. Local execution of the complete suite succeeds.

This is an external target-environment restriction rather than a test framework failure.

## Known Limitations

- Visit Management UI coverage was not implemented within the kata timebox.
- Requests to the public OpenMRS/O3 environment from GitHub-hosted runners currently receive HTTP `403 Forbidden`, preventing successful execution of API-dependent, UI, and hybrid scenarios in CI. The complete suite executes successfully locally.

## Useful References

- OpenMRS Demo Application: https://o3.openmrs.org/openmrs/
- OpenMRS REST API Documentation: https://rest.openmrs.org/