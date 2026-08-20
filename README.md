# ParaBank QA Automation

Compact Selenium + TestNG automation for a locally hosted [ParaBank](https://github.com/parasoft/parabank) demo bank. The suite covers a small set of flagship UI workflows, with REST Assured used only where an existing test already validates UI actions through the ParaBank REST API.

## 1. Project Overview

This repository is a maintainable Page Object Model (POM) framework for ParaBank. Tests register a unique customer per run, drive Chrome through Selenium Manager, and assert against the live UI. Open New Account also checks the created account through REST (`GET /login/{username}/{password}`, `GET /customers/{id}/accounts`, `GET /accounts/{id}`).

The compact regression suite is **9 TestNG tests** across six workflows. Two Find Transactions cases **pass while documenting known application defects** (invalid calendar date and negative transaction ID). Those are not treated as automation failures.

## 2. Application Under Test

| Item | Value |
|---|---|
| Application | ParaBank (Parasoft demo) |
| UI | `http://localhost:8080/parabank` |
| REST API | `http://localhost:8080/parabank/services/bank` |
| Hosting | Local Docker instance (not started or orchestrated by this repo) |

This project does **not** modify the ParaBank application or its database.

## 3. Tech Stack

| Layer | Technology |
|---|---|
| Language | Java 17 |
| Build | Maven 3.9+ (`maven-compiler-plugin`, `maven-surefire-plugin`) |
| UI | Selenium WebDriver 4.27 (Selenium Manager; Chrome default, Firefox supported) |
| Tests | TestNG 7.10 |
| API (Open New Account only) | REST Assured 5.5, Jackson Databind |
| Config | `src/main/resources/config/config.properties` (`ConfigReader`; JVM `-D` overrides) |
| Logging | SLF4J + Logback (`logs/automation.log`) |
| Reporting (declared) | ExtentReports 5.1.2 is on the Maven classpath; no TestNG listener or HTML report is wired yet |
| VCS | Git / GitHub |

Not in this project: GitHub Actions, parallel execution, Selenium Grid, SOAP clients, Cucumber, Allure, TestNG suite XML, or Docker Compose for ParaBank.

## 4. Automation Scope

| Workflow | Test class | Notes |
|---|---|---|
| Registration + Login | `RegistrationLoginTest` | Unique username (`auto` + timestamp); logout then login |
| Accounts Overview | `AccountsOverviewTest` | Overview heading and visible account row |
| Open New Account | `OpenNewAccountTest` | UI open **SAVINGS**; REST confirms ID, type, and `$100.00` opening deposit |
| Transfer Funds | `TransferFundsTest` | Second account via Open New Account; `$10` transfer; UI confirmation and overview balances |
| Bill Pay | `BillPayTest` | Fictional payee; confirmation includes payee, amount, and from-account |
| Find Transactions | `FindTransactionsTest` (4 tests) | Find by ID and by amount using a real bill-pay transaction; two known-defect cases |

**Compact regression (final run):** 9 tests, 9 passed, 0 failed, 0 skipped.

Additional UI tests exist in the repo (`AccountDetailsTest`, `BalanceValidationTest`, `InvalidLoginTest`, `LogoutTest`) and are **not** part of that 9-test compact count.

## 5. Framework / Project Structure

```text
src/main/java/com/parabank/automation/
  config/          ConfigReader
  driver/          DriverFactory, DriverManager (ThreadLocal)
  waits/           WaitUtils (explicit waits; no Thread.sleep)
  ui/pages/        BasePage, LoginPage, RegisterPage, AccountsOverviewPage,
                   AccountActivityPage, OpenNewAccountPage, TransferFundsPage,
                   BillPayPage, FindTransactionsPage
  ui/components/   AccountServicesMenu
  api/client/      RestClient
  api/dto/         Customer, Account
  api/services/    CustomerApi, AccountApi
src/main/resources/
  config/config.properties
  logback.xml
src/test/java/com/parabank/automation/tests/
  BaseTest + workflow test classes
```

- Page objects hold locators and actions; assertions stay in tests.
- Drivers are created and quit in `BaseTest` (`@BeforeMethod` / `@AfterMethod`).
- Explicit wait default: `explicitWaitSeconds=10`.
- Hybrid UI + API validation is implemented **only** in `OpenNewAccountTest`.

## 6. Test Execution

**Prerequisites**

- Java 17 and Maven 3.9+
- Chrome (or set `browser=firefox` in config / `-Dbrowser=firefox`)
- ParaBank available at `http://localhost:8080/parabank` (local Docker)

**Compact regression (command used for the final 9-test run)**

```powershell
mvn "-Dtest=RegistrationLoginTest,AccountsOverviewTest,OpenNewAccountTest,TransferFundsTest,BillPayTest,FindTransactionsTest" test
```

**Single workflow**

```powershell
mvn -Dtest=FindTransactionsTest test
```

**All TestNG classes under `src/test/java`**

```powershell
mvn test
```

Surefire writes XML/HTML output under `target/surefire-reports/`.

## 7. Test Results

| Metric | Compact regression |
|---|---|
| Total | 9 |
| Passed | 9 |
| Failed | 0 |
| Skipped | 0 |

Find Transactions known-defect tests **pass** while logging the application behavior described below. They are not expected-failure tests and are not counted as automation failures.

## 8. Known Defects

These are **ParaBank application defects**, documented by passing tests (`shouldDocumentInvalidCalendarDateDefect`, `shouldDocumentNegativeTransactionIdDefect`). They are not framework bugs.

### Invalid calendar date

| | |
|---|---|
| Input | Find by Date with `13-40-2026` (impossible month/day; format still `MM-DD-YYYY`) |
| Expected | Reject the date (validation error); do not treat it as a successful search |
| Actual | The date is accepted. **Transaction Results** is shown with **0 rows**. No date validation message and no generic **Error!** page. |

The client-side check only validates `MM-DD-YYYY` shape, not a real calendar date. The account under test already has a bill-pay transaction, so a blank result is not explained by an empty account.

### Negative transaction ID

| | |
|---|---|
| Input | Find by Transaction ID with `-15475` |
| Expected | Reject a negative ID (IDs in this app are not negative) |
| Actual | The ID is accepted (`parseInt` treats it as numeric). **Transaction Results** is shown with **0 rows**. No transaction-ID validation message and no generic **Error!** page. |

This is **not** a reversed date-range case and **not** a negative-amount search.

## 9. Reporting / Screenshots

- **Maven Surefire:** `target/surefire-reports/` after `mvn test`.
- **Logback:** console plus rolling `logs/automation.log`.
- **ExtentReports:** listed in `pom.xml`; no listener attaches tests or screenshots yet.
- **Screenshots:** `screenshotOnFailure=true` is in `config.properties`, but no screenshot utility or failure listener is implemented. `.gitignore` already excludes `reports/`, `screenshots/`, and `logs/`.

## 10. GitHub project notes

- This repo contains **only** the automation framework and tests. Do not commit ParaBank application source or Docker images.
- Keep `target/`, `logs/`, `reports/`, `screenshots/`, and driver binaries out of Git (see `.gitignore`).
- Do not commit personal credentials. Tests generate usernames (`auto` + timestamp) and use fictional customer/payee data.
- Document the two Find Transactions defects in PRs and reviews so they are not mistaken for passing field validation.
- CI/CD is **not** configured. Run Maven locally against a running ParaBank instance.

## License / attribution

ParaBank is a Parasoft demo application. This project is independent test automation against a local instance.
