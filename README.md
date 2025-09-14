# Employee Service Testing (Spring Boot - Service Layer Unit Tests)

This project contains a minimal implementation of an Employee entity, repository interface,
service layer (interface + implementation), and JUnit 5 + Mockito unit tests that validate the service's behavior.

## Project structure
- `src/main/java/com/example/ems/model/Employee.java` - JPA entity
- `src/main/java/com/example/ems/repository/EmployeeRepository.java` - repository interface (extends JpaRepository)
- `src/main/java/com/example/ems/service/EmployeeService.java` - service interface
- `src/main/java/com/example/ems/service/impl/EmployeeServiceImpl.java` - service implementation
- `src/test/java/com/example/ems/service/EmployeeServiceTest.java` - unit tests (JUnit 5 + Mockito)

## Requirements fulfilled
- Throws `IllegalArgumentException` when creating an employee with `null` name or non-positive salary.
- Throws `NoSuchElementException` when fetching/updating/deleting by a non-existent id.
- Repository interactions are mocked using Mockito and verified.

## Prerequisites
- Java 17+
- Maven 3.6+

## How to run the tests
1. Extract the ZIP (if you downloaded it).
2. From the project root, run:

```bash
mvn clean test
```

Maven will compile the sources and run the unit tests. The tests are plain unit tests (no Spring context).

## Files included
The tests use `@ExtendWith(MockitoExtension.class)`, `@Mock` for `EmployeeRepository`, and `@InjectMocks` for `EmployeeServiceImpl`.

## Extensions / Next steps
- Add integration tests using `@SpringBootTest` and an in-memory database (H2).
- Add controller layer + integration tests for endpoints.
- Add bean validation annotations and use `@Valid` in controllers.

---
