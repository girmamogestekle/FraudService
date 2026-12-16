# FraudDetection

A multi-module Spring Boot project providing the foundational architecture for a fraud detection system.

## Technology Stack

- Java 17
- Spring Boot 4.2.0
- Apache Maven 3.10.2
- Maven Wrapper
- JUnit 5
- Git and GitHub

## Project Version

`0.0.1-SNAPSHOT`

## Prerequisites

- Java Development Kit (JDK) 17
- Git
- Internet connection for initial dependency downloads

A separate Maven installation is not required because the project includes the Maven Wrapper.

## Getting Started

### Clone the Repository

```bash
git clone https://github.com/girmamogestekle/FraudDetection.git
cd FraudDetection
```

### Build the Project

Linux and macOS:

```bash
./mvnw clean verify
```

Windows (PowerShell):

```powershell
.\mvnw.cmd clean verify
```

The Maven Reactor builds the parent project, domain module, and application module in dependency order.

### Run Tests

Linux and macOS:

```bash
./mvnw test
```

Windows (PowerShell):

```powershell
.\mvnw.cmd test
```
### Initialize MongoDB Sample Data

The seed script provides sample fraud records for local development
and testing.

Ensure that MongoDB is running before executing the script.

#### Using a Local MongoDB Instance

From the project root, execute:

```bash
mongosh "mongodb://localhost:27017/fraud-detection" \
  --file scripts/mongodb/seed-frauds.js
```

#### Using Docker

If MongoDB is running in a Docker container named
`fraud_detection_mongodb`, execute:

```bash
docker exec -i fraud_detection_mongodb \
  mongosh --quiet fraud-detection \
  < scripts/mongodb/seed-frauds.js
```

Replace the container name or connection details if your local
configuration differs.

#### Sample Records

| Customer ID | Fraud Status |
|---|---|
| 1001 | true |
| 1002 | false |

The script is idempotent: repeated sequential execution does not
create duplicate records or overwrite existing records.

The sample data is intended for local development and testing only.
### Run the Application

After successfully building the project, execute:

```bash
java -jar application/target/application-0.0.1-SNAPSHOT.jar
```

The current application is a minimal Spring Boot scaffold without a web server. It starts successfully and exits normally.

## Project Structure

```text
FraudDetection/
├── .mvn/
│   └── wrapper/
│       └── maven-wrapper.properties
├── application/
│   ├── pom.xml
│   └── src/
│       ├── main/
│       │   ├── java/com/frauddetection/
│       │   │   ├── FraudDetectionApplication.java
│       │   │   └── application/
│       │   │       ├── config/
│       │   │       ├── constants/
│       │   │       ├── controller/
│       │   │       ├── integration/
│       │   │       ├── repository/
│       │   │       ├── service/
│       │   │       └── util/
│       │   └── resources/
│       │       └── application.properties
│       └── test/
│           └── java/com/frauddetection/
│               └── FraudDetectionApplicationTests.java
├── domain/
│   ├── pom.xml
│   └── src/main/java/com/frauddetection/domain/
│       ├── entities/
│       ├── request/
│       └── response/
├── .gitattributes
├── .gitignore
├── mvnw
├── mvnw.cmd
├── pom.xml
├── LICENSE
└── README.md
```

## Architecture

The project follows a multi-module Maven architecture consisting of a parent project and two modules.

### Parent Project

The root `pom.xml` manages shared project configuration, versioning, dependency management, and module aggregation.

### Application Module

Contains the Spring Boot entry point, application configuration, and packages for application functionality.

| Package | Responsibility |
|---|---|
| `config` | Application and Spring Boot configuration |
| `controller` | Incoming requests and application responses |
| `service` | Application business logic and workflow orchestration |
| `repository` | Data access and persistence |
| `integration` | Communication with external services and systems |
| `constants` | Shared application constants |
| `util` | Reusable utility functions and helper components |

### Domain Module

Contains packages for core domain entities and data models.

| Package | Responsibility |
|---|---|
| `entities` | Core domain entities and business concepts |
| `request` | Incoming request data models |
| `response` | Outgoing response data models |

### Module Dependency

```text
application ──────> domain
```

The application module depends on the domain module. The domain module remains independent of the application module and does not require Spring Boot dependencies.

### Package Documentation

Java packages include `package-info.java` files to document their intended responsibilities.

## Build Artifacts

A successful build generates the following artifacts:

| Module | Artifact |
|---|---|
| Application | `application/target/application-0.0.1-SNAPSHOT.jar` |
| Domain | `domain/target/domain-0.0.1-SNAPSHOT.jar` |

The application artifact is an executable Spring Boot JAR containing its runtime dependencies, including the domain module.

Generated build artifacts are excluded from version control.

## Development Status

The initial project scaffold has been configured using a multi-module Maven architecture.

The complete Maven Reactor build, Spring Boot context-loading test, and executable application have been successfully validated locally on Linux.

No additional external application dependencies have been introduced beyond the default Spring Boot scaffold.

Business logic and external integrations will be implemented in subsequent development tasks.

## License

See the LICENSE file for details.
