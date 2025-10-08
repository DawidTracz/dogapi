# Dog API

Spring Boot REST API for managing dogs in kennel.

## Overview

- Project follows a Controller → Service → Repository architecture with DTOs and mappers
- JPA soft delete is set in Dog's model using the @SQLDelete annotation.
- The @Where clause in Dog's model ensures that deleted dogs are excluded from search.
- Lombok library is used to reduce boilerplate with annotations like: @Getter, @Setter, @NoArgsConstructor, @RequiredArgsConstructor, @Data, @Builder etc.
- On application startup data from data.sql is inserted to database. All data is cleared on shutdown.
- GlobalExceptionHandler ensures error handling and response formatting.
- Dog id is generated as UUID for security reasons.
- Dog's dto has validation annotations: @NotNull and @PastOrPresent which are used for field validation.
- All Http contracts are placed in DogController. 
- Main path for Dogs is /api/dogs (based in application.properties). DogController extends it to /api/dogs/dogs.
- Application.properties contains database configuration. There is another configuration in test/java/resources which is used by tests. 
- 
## Technology

- Java 17 -
- Spring Boot 3.5. 
- Maven is used.
- Database was set to H2 to make it easy for testing.

## Starting the project

- Run DogApiApplication.java
- The application will start and create H2 database in memory.
- To access H2 db in the browser use: http://localhost:8080/api/dogs/h2-console
  - change JDBC URL to : `jdbc:h2:mem:dogsdb;`
  - Username: `sa` (default), Password: empty
- I added Dogs API.postman_collectionn.json in resources. So you can import it to your Postman and easily play with prepared requests.
