# Project Setup Documentation

This document details the step-by-step setup of your Java Maven project for API testing using RestAssured and TestNG, including the upgrade to Java 21.

---

## 1. Project Initialization
- Created a Maven project structure:
  - `src/main/java/` for source code
  - `src/test/java/` for test code
  - `pom.xml` for dependency and build configuration

## 2. Git Repository Initialization
- Initialized a git repository with `git init` to enable version control and support upgrade tools.

## 3. POM.xml Configuration
- Added project metadata (groupId, artifactId, version, packaging).
- Set Java version to 1.8 initially, later upgraded to 21:
  - `<maven.compiler.source>21</maven.compiler.source>`
  - `<maven.compiler.target>21</maven.compiler.target>`
- Added dependencies:
  - **RestAssured** for API testing
  - **TestNG** for test framework
  - **org.json** for JSON support
- Configured Maven Surefire Plugin for running TestNG tests.

## 4. Java Upgrade to LTS (Java 21)
- Used Java upgrade tools to generate and confirm an upgrade plan.
- Committed all uncommitted changes to git.
- Attempted automated upgrade using OpenRewrite recipes (not available for Java 21).
- Manually updated `pom.xml` to set Java version to 21.
- Removed temporary OpenRewrite configuration and dependencies.

## 5. Build and Validation
- Ran `mvn clean install` to build the project and validate setup.
- Ensured all dependencies resolved and build completed successfully.

## 6. Final Structure and Readiness
- Project is ready for API test development with Java 21, RestAssured, and TestNG.
- All temporary files and tools used for upgrade have been cleaned up.

---

## Folder Structure
```
pom.xml
README.md
src/
  main/
    java/
  test/
    java/
target/
```

## Key Files
- `pom.xml`: Maven configuration and dependencies
- `src/main/java/`: Application source code
- `src/test/java/`: Test code (RestAssured + TestNG)

## Next Steps
- Write your API tests in `src/test/java/`
- Run tests with `mvn test`

---

For any further setup or troubleshooting, please ask!
