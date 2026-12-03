# EcoTravel

A microservices platform for eco-tourism agencies: eco-friendly accommodation (tents, cabins, treehouses, glamping, eco lodges), bookings, invoicing, outdoor adventures, tour guides and property maintenance.

Built as a three-person team project for the **Systems Programming** course at the School of Computing (RAF), Union University, Belgrade.

> Detailed description in Serbian: [README.sr.md](README.sr.md)

## Architecture

```mermaid
flowchart LR
    C[Client] -->|X-API-KEY| G[Gateway :8080]
    G -->|validate key| A[Auth :8083]
    G --> ACC[Accommodation :8081]
    G --> M[Maintenance :8082]
    G --> B[Booking :8084]
    G --> F[Finance :8085]
    G --> ADV[Adventures :8086]
    G --> GU[Guides :8087]
    ADV -->|OpenFeign| GU
    CS[Config Server :8888] -.config.-> G & A & ACC & M & B & F & ADV & GU
```

| Service | Port | Responsibility |
|---|---|---|
| Config Server | 8888 | Centralized configuration for all services |
| Gateway | 8080 | Single entry point: routing, API key auth, rate limiting (30 req / 10 s per IP), `X-Trace-Id` tracing |
| Auth | 8083 | API key validation and roles |
| Accommodation | 8081 | Units, facilities, seasonal price tiers, availability calendar, dynamic price calculation |
| Maintenance | 8082 | Workers, maintenance tasks, work orders, Strategy pattern for task priority |
| Booking | 8084 | Guests (regular and corporate), booking lifecycle, cancellation policies and refunds, status history |
| Finance | 8085 | Invoices, transactions, payment methods, tax calculation via Strategy pattern |
| Adventures | 8086 | Adventures, categories, time slots, reviews, gear requirements |
| Guides | 8087 | Guide profiles, certifications, languages |

## Tech stack

Java 21, Spring Boot 3.4, Spring Cloud (Config, Gateway, OpenFeign), Resilience4j circuit breakers, Spring Data JPA, H2 (in-memory), Lombok, springdoc OpenAPI / Swagger UI, Maven.

## My part

I built the **Accommodation** and **Maintenance** services and worked on the shared infrastructure (Auth, Gateway, Config Server):

- Accommodation: unit management, facilities, seasonal pricing (base price × season multiplier + extras), availability blocking for reservations, maintenance and owner use, filtering by type, city and max price
- Maintenance: workers by specialty, work orders (PENDING → IN_PROGRESS → COMPLETED), task prioritization with the Strategy pattern

Booking, Finance and the Auth/Gateway core were built by Boris Živanović; Adventures and Guides by Luka Stoiljković.

## Running locally

Each service is a standalone Spring Boot app. Start the Config Server first, then Auth, then the rest, and the Gateway last:

```bash
cd config-server && ./mvnw spring-boot:run
cd auth-service && ./mvnw spring-boot:run
# ...same for the other services
cd gateway-service && ./mvnw spring-boot:run
```

Send requests through the gateway with a demo key from the seed data:

```bash
curl -H "X-API-KEY: admin-key-123" http://localhost:8080/...
```

Each service uses its own in-memory H2 database (console at `/h2-console`), seeded on startup.

## Team

- Anja Aprcović ([@anjaaprcovic7024](https://github.com/anjaaprcovic7024))
- Boris Živanović
- Luka Stoiljković
