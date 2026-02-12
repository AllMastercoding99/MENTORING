# API Testing Project

This is a Java Maven project for API testing using RestAssured and TestNG.

## Structure
- `src/main/java`: Application source code
- `src/test/java`: Test code (API tests)

## How to build
```
mvn clean install
```

## How to run tests
```
mvn test
```

## Dependencies
- RestAssured
- TestNG
- JSON
- dotenv-java
- Jackson Databind

See `pom.xml` for details.

## Environment Setup
Create a `.env` file in the project root with the following variables:

```
AUTH0_DOMAIN=your-auth0-domain
AUTH0_CLIENT_ID=your-client-id
AUTH0_CLIENT_SECRET=your-client-secret
AUTH0_AUDIENCE=your-api-identifier
AUTH0_TOKEN_URL=https://your-auth0-domain/oauth/token
PROTECTED_API_URL=https://your-api/protected-endpoint
```

**Note:** Do not commit your real secrets to version control.

## Test Output and Reports
- Test results are printed in the console.
- Detailed reports are generated in `target/surefire-reports/` after running `mvn test`.
- Open `target/surefire-reports/index.html` for a summary.

## Troubleshooting
- If you see `AUTH0_DOMAIN is missing`, check your `.env` file and variable names.
- If you see `Cannot serialize object because no JSON serializer found`, ensure Jackson Databind is in your dependencies.
- If tests are not running, make sure your test files end with `Test.java`.

## Contributing
Pull requests are welcome! Please add tests for new features and update documentation as needed.