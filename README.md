# Selenium_API - Framework Overview

Checklist
- [x] Explain the test framework, how components interact
- [x] List and describe important files related to API GET tests and reporting
- [x] Explain how to run GET API tests and ensure the custom report is generated

Overview
This project is a hybrid API & UI test framework using:
- Cucumber for BDD feature files and step definitions
- TestNG as the test runner (Cucumber TestNG integration)
- RestAssured for HTTP requests (API testing)
- Custom utilities and a simple `ReportManager` for test reporting

Where to look (key files)
- `src/test/resources/feature/API.feature`
  - Cucumber feature file containing GET scenarios for the Users API.

- `src/test/java/steps/api_steps.java`
  - Cucumber step definitions that map Gherkin steps to code.
  - Uses `pages.api_pages` to send requests and perform assertions.

- `src/test/java/pages/api_pages.java`
  - Encapsulates API actions using RestAssured.
  - Methods of interest: `sendGetRequest(String endpoint)` and overloads.
  - Contains response verification helpers (`verifyResponseStatus`, `verifyResponseField`, etc.).

- `src/main/java/api/ApiUtils.java`
  - Helper utilities for building query strings, validating URLs and status codes.

- `src/main/java/report/ReportManager.java`
  - Simple singleton report aggregator. Call `generateReport("test-report.txt")` to write the report to disk.
  - `TestListener` uses this class to start/end tests and generate the final report.

- `src/main/java/listeners/TestListener.java`
  - Implements TestNG `ITestListener`.
  - On test start it calls `reportManager.startTest(...)`.
  - On test success/failure/skipped it calls `endTest(...)` and adds errors/screenshots.
  - On suite finish it calls `reportManager.generateReport("test-report.txt")` which writes the report file.

- `src/test/java/runners/ApiGetRequestRunner.java`
  - Cucumber + TestNG runner class (extends `AbstractTestNGCucumberTests`).
  - Annotated with `@Listeners(listeners.TestListener.class)` so `TestListener` runs when launching this runner from the IDE or via TestNG.
  - Uses `@CucumberOptions` to point to `API.feature` and `steps` glue.

- `src/test/java/runners/SecurityRunner.java`
  - A simple TestNG runner skeleton for running security tests by group.

- `src/test/resources/config.properties`
  - Contains configuration values like `base.uri`, endpoints, status codes, pagination defaults.

- `run_get_request.ps1`
  - PowerShell helper script that builds a minimal classpath and runs a simple test class (useful for quick runs without full Maven).

- `testng.xml`
  - TestNG suite configuration. The file has been updated to include the custom listener `listeners.TestListener` so the report will be generated when running via this suite.

Why the report might not be generated (common causes)
1. Listener not registered
   - If TestNG runs without `listeners.TestListener`, `ReportManager.generateReport` is never called. You can register the listener in two ways:
     - Add the listener to `testng.xml`: `<listener class-name="listeners.TestListener" />` (done)
     - Or add `@Listeners(listeners.TestListener.class)` to your TestNG runner class (done on `ApiGetRequestRunner`).

2. Running tests via a runner that bypasses TestNG
   - If you run only a plain `main` method that does not use TestNG or the Cucumber TestNG runner, the listener won't run.

3. File write permissions / working directory
   - `ReportManager.generateReport("test-report.txt")` writes to the current working directory. If your environment restricts writes, the file may not be created.
   - When running from the IDE, the working directory is usually the project root. When running from CI agents, check the pipeline working directory.

4. Tests not executing (suite prematurely exits)
   - If no tests were executed (e.g., tags exclude everything), TestListener may not have been invoked; check the runner tags and feature file tags.

How to run GET API tests and ensure a report is produced

1) From the IDE (recommended for quick debugging)
- Run the TestNG/Cucumber runner class `src/test/java/runners/ApiGetRequestRunner.java` as a TestNG test.
- The runner is annotated with `@Listeners(listeners.TestListener.class)` so the report should be generated automatically.
- After the run completes, check for `test-report.txt` at the project root (or working directory).

2) From Maven (using `testng.xml` suite)
- Run:
```powershell
mvn test -Dsurefire.suiteXmlFiles=testng.xml
```
- `testng.xml` includes the listener: `listeners.TestListener`.
- After the run, check for `test-report.txt` in the working directory.

3) Troubleshooting steps if the report is still not generated
- Verify `TestListener` executed by adding a log statement or breakpoints in `onStart`/`onFinish`.
- Ensure tests actually ran (check `target/surefire-reports` or Cucumber output reports).
- Confirm `ReportManager.generateReport(...)` was invoked (set a breakpoint or add a debug print inside the method).
- Confirm working directory and file permissions. Try writing a file with a small test program to validate.

Where the report is written
- Default file name used by `TestListener` is `test-report.txt` (project root / working directory). You can change this filename in `TestListener.onFinish`.

Next recommended small changes (optional)
- Use a timestamped report filename to avoid overwriting previous runs.
- Enhance `ReportManager` to write into `target/` folder so CI artefacts are easy to collect.
- Add TestNG `@Listeners` entry to other runner classes if you run them directly.

If you'd like, I can:
- Update `ReportManager` to write to `target/test-report-<timestamp>.txt` and ensure the `target` directory exists before writing.
- Add a log statement to `TestListener` and `ReportManager.generateReport` to confirm file creation at runtime.



