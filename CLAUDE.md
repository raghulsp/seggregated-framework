# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Build Commands

```bash
# Validate all modules (no compilation — fast structure check)
mvn validate

# Compile all modules
mvn compile

# Run web tests only
cd framework-web && mvn test

# Run mobile tests only
cd framework-mobile && mvn test

# Run API tests only
cd framework-api && mvn test

# Run all tests across all modules
mvn test

# Build without running tests
mvn install -DskipTests

# Generate Allure report after test run
mvn allure:report -pl framework-web
```

## Module Structure & Dependency Flow

This is a Maven multi-module project. Dependency flow is strictly one-directional:

```
framework-core  ←  framework-web
framework-core  ←  framework-mobile
framework-core  ←  framework-api
```

`framework-core` is the only module with no sibling dependencies. All shared infrastructure lives there. `framework-reporting` is a placeholder for Allure config (not yet implemented).

## Test Execution Architecture

**Runner → TestNG → Cucumber → Hooks → DriverFactory → DriverManager**

- `WebTestRunner` / `MobileTestRunner` extend `AbstractTestNGCucumberTests` (cucumber-testng bridge)
- Surefire picks up the runner via `testng.xml` in each module root
- Cucumber glue scans two packages: `com.qa.framework.hooks` (in framework-core) and the module-specific steps package
- `Hooks.java` in framework-core is shared by both web and mobile runners — it owns driver lifecycle for all platforms
- `DriverManager` uses `ThreadLocal<WebDriver>` — each parallel scenario thread gets its own isolated driver instance
- `@DataProvider(parallel = true)` in runners activates per-scenario parallelism

## Adding a New Platform (e.g., FireTV)

1. Add `FIRETV` to `DriverType` enum
2. Add a `case FIRETV` in `DriverFactory.createDriver()`
3. Create `framework-firetv/` module following the same pattern as `framework-mobile`

## Known Incomplete Areas (in-progress mentorship steps)

- **DriverType in Hooks is hardcoded to CHROME** — will be driven by `ConfigReader` in Step 6
- **ANDROID / IOS cases in DriverFactory throw `UnsupportedOperationException`** — Appium capabilities wired in Step 5
- **`framework-api`** — REST Assured client layer not yet implemented (Step 4)
- **`framework-reporting`** — Allure environment/categories config pending (Step 9)
- **Log4j not yet wired** — `System.out.println` used in Hooks temporarily; replaced in Step 6
- **Stale files** in root `src/` — leftover from pre-multi-module setup, safe to delete

## Dependency Version Policy

All versions are declared **only** in the parent `pom.xml` `<properties>` block. Child module `<dependency>` entries must never include a `<version>` tag — they inherit from `<dependencyManagement>`. All child POMs require `<relativePath>../pom.xml</relativePath>` in their `<parent>` block or Maven will fail to resolve the parent during local development.
