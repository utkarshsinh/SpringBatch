# SpringBatch

This Spring Boot 3.3 learning project imports customers from a CSV file.
The reader skips the header, the processor keeps rows whose country is
`United States`, and the writer saves them through Spring Data JPA.

## Check the CSV reader without MySQL

Use JDK 17 and the Maven wrapper from the repository root. The first run
needs internet access to download Maven and dependencies.

```sh
./mvnw -Dtest=CustomerCsvReaderTest test
```

The [reader test](src/test/java/com/javatechie/spring/batch/config/CustomerCsvReaderTest.java)
uses a mock repository and a [two-row fixture](src/test/resources/customers.csv).
Maven puts test resources first on the classpath. The test expects IDs
`900001` and `900002` in order, then the end of the file. The test stops
at the reader, before the processor filters by country.

## How the import runs

The full application and its context test require a configured MySQL
database. The job starts on `POST /jobs/importCustomers` on port `9191`.
Automatic job execution at startup is disabled.

The reader loads `customers.csv` from the classpath. Maven packages
`src/main/resources/customers.csv` inside the application JAR, so the
source directory is unnecessary at runtime. Rebuild the JAR to update
the bundled CSV.

## Tutorial references

- [Spring Batch basics](https://youtu.be/hr2XTbKSdAQ?si=rtWlI0sumIs5URgU)
- [Migrating from Spring Boot 2 to Spring Boot 3](https://youtu.be/_TSjkSn2yvQ?si=qizyor5i5AvCUOpG)
