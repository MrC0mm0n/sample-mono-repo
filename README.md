# Sample Project

A sample Maven multi-module Java project paired with an NPM workspace under `js-app/`.

## Structure

- `common/` — Shared data models (`Greeting`).
- `core/` — Business logic depending on `common` (`GreetingService`).
- `app/` — Application entry point depending on `core` (`App`).
- `js-app/` — NPM workspace containing:
  - `@sample/shared` — Shared JavaScript utilities.
  - `@sample/web` — Sample web/HTTP module depending on `@sample/shared`.
  - `@sample/cli` — Sample CLI module depending on `@sample/shared`.

## Maven Commands

```powershell
mvn clean test
mvn package
java -cp "app/target/app-1.0.0-SNAPSHOT.jar;core/target/core-1.0.0-SNAPSHOT.jar;common/target/common-1.0.0-SNAPSHOT.jar" com.example.app.App World
```

## NPM Workspace Commands

```powershell
cd js-app
npm install
npm test
npm run start:cli
```
