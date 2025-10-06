# Spring Boot Microservices with RestTemplate

## Prereqs
- Java 17, Maven
- Docker for MySQL

## Start DB
```bash
docker compose up -d
```

## Run services

Open two terminals:

```bash
cd address-service
mvn spring-boot:run
```

```bash
cd employee-service
mvn spring-boot:run
```

## Test endpoints

Address only:

```bash
curl http://localhost:8081/address-service/address/2 | jq
```

Employee (includes address via RestTemplate):

```bash
curl http://localhost:8080/employee-service/employees/2 | jq
```

Expected:

```json
{
  "id": 2,
  "name": "Asish",
  "email": "asis@gmail",
  "age": "30",
  "addressResponse": { "id": 1, "city": "BLS", "state": "Odisha" }
}
```
