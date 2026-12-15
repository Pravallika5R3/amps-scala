# amps-scala

A Scala-based trade messaging and processing application built with Gradle. It subscribes to incoming trade messages over AMPS, validates and serializes/deserializes JSON payloads, persists trade records to a Microsoft SQL Server database, and publishes trade responses.

---

## Project Structure

```text
amps-scala/
├── build.gradle
├── documentaion.md
└── src/main/
    ├── resources/
    │   └── application.properties   # Local DB & AMPS config (gitignored)
    └── scala/
        ├── Main.scala               # Main subscriber/consumer entry point
        ├── publisherMain.scala      # Publisher entry point for sending trades
        ├── dbconfig/
        │   └── DbConnection.scala   # JDBC connection setup for SQL Server
        ├── json/
        │   └── JsonUtil.scala       # Jackson JSON serialization/deserialization
        ├── messaging/
        │   ├── TradePublisher.scala # Publishes trade messages/responses to AMPS
        │   └── TradeSubscriber.scala# Subscribes to incoming AMPS trade topics
        ├── model/
        │   ├── Trade.scala          # Incoming trade domain case class
        │   └── TradeResponse.scala  # Outgoing trade response case class
        ├── repository/
        │   └── TradeRepository.scala# Database persistence operations
        ├── services/
        │   └── TradeServices.scala  # Core trade processing business logic
        └── validation/
            └── TradeValidation.scala# Validation rules for incoming trades
```

---

## Prerequisites

* **JDK** (Java 11 or 17 recommended)
* **Gradle** (or use the included `./gradlew` wrapper)
* **Microsoft SQL Server** instance
* **60East AMPS** server instance

---

## Setup & Configuration

Because `application.properties` is excluded from Git to keep credentials secure, create it locally before running the project:

1. Create `src/main/resources/application.properties`.
2. Add your database (and any AMPS) configuration properties:

```properties
db.host=localhost
db.port=1433
db.name=YourDatabaseName
db.user=YourUsername
db.password=YourPassword
```

---

## How to Run

1. **Clone the repository:**
   ```bash
   git clone https://github.com
   cd amps-scala
   ```

2. **Build the project:**
   ```bash
   ./gradlew build
   ```

3. **Run the application:**
   * Open the project in **IntelliJ IDEA** and run `Main` (to start the trade subscriber/processor) or `publisherMain` (to publish test trades).
