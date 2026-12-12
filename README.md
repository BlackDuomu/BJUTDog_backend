# BJUTDog Java Backend

This Java service supports the [BJUTDog HarmonyOS app](https://github.com/BlackDuomu/BJUTDog), including user authentication, menus, carts, and orders.

## Stack

Java 17, Spring Boot, Maven, MySQL, Redis configuration, and JWT authentication.

## Run locally

1. Prepare a local MySQL instance and the application schema. Configure Redis for any features that use it.
2. Review `src/main/resources/application.yml` and set local service credentials and signing settings with environment variables or a local configuration override.
3. Run `./mvnw spring-boot:run` on macOS or Linux, or `./mvnw.cmd spring-boot:run` in PowerShell.

## Outcome and contribution

I built the Spring Boot service and connected it to the HarmonyOS client so users could sign in, browse menus, add items to a cart, and place orders.

## Portfolio

[Project case study](https://blackduomu.com/projects/bjutdog/)
