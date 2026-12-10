# BJUTDog Java Backend

This Java service supports the [BJUTDog HarmonyOS app](https://github.com/BlackDuomu/BJUTDog), including user authentication, menus, carts, and orders.

## Stack

Java 17, Spring Boot, Maven, MySQL, Redis configuration, and JWT authentication.

## Run locally

1. Prepare a local MySQL instance and the application schema. Configure Redis for any features that use it.
2. Review `src/main/resources/application.yml` and set local service credentials and signing settings with environment variables or a local configuration override.
3. Run `./mvnw spring-boot:run` on macOS or Linux, or `./mvnw.cmd spring-boot:run` in PowerShell.

## Outcome and contribution

Hanyao Zhang implemented the Spring Boot service and integrated the client’s ordering and authentication flows.

## Portfolio

[Project case study](https://blackduomu.github.io/portfolio/projects/bjutdog/)
