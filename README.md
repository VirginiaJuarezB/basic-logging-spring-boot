# block3-logging

## Description
This project demonstrates the basics of logging in a Spring Boot application. It uses the default logging framework (Logback via SLF4J) to output messages at different severity levels during the application's lifecycle.

Key features:
- Configuration of loggers using `LoggerFactory`.
- Logging at `WARN` and `ERROR` levels.
- Understanding the default console output format of Spring Boot.

## Technologies
- Java 17
- Spring Boot 3
- SLF4J / Logback

## Requirements
- JDK 17 or higher
- Maven 3.6+

## How to Run
1. Navigate to the project directory.
2. Run the application:
   ```bash
   mvn spring-boot:run
   ```
3. Check the console output to see the logged messages.
