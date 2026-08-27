# Travel Cab Service

A Spring Boot project for a travel company that stores cab bookings in MySQL through Hibernate and calculates fares.

## Run

The easiest way to run the application and MySQL together is Docker Compose:

```powershell
.\mvnw.cmd clean package
docker compose up --build
```

Open `http://localhost:8091` to use the booking page. MySQL data is retained in the `mysql-data` Docker volume.

To run the application directly, start MySQL first and provide connection settings if they differ from the defaults:

```powershell
${env:DB_URL} = "jdbc:mysql://localhost:3306/travel_cab?createDatabaseIfNotExist=true&serverTimezone=UTC"
${env:DB_USERNAME} = "travel"
${env:DB_PASSWORD} = "travel_password"
.\mvnw.cmd spring-boot:run
```

Hibernate creates or updates the `booking` table on startup. An equivalent manual schema is available in `database/schema.sql`.

## API

- `POST /api/bookings` - create a booking
- `GET /api/bookings` - list bookings
- `GET /api/bookings/{id}` - get one booking
- `POST /api/fares/calculate` - calculate a fare

Example fare request:

```json
{"distanceKm": 12.5, "cabType": "SEDAN"}
```

## Test and package

```powershell
.\mvnw.cmd test
.\mvnw.cmd clean package
```

The executable JAR is written to `target/travel-cab-service-1.0.0.jar`.

## Fare rules

| Cab type | Base fare | Per km |
| --- | ---: | ---: |
| MINI | 5.00 | 1.20 |
| SEDAN | 8.00 | 1.80 |
| SUV | 12.00 | 2.50 |

A fixed 2.50 booking fee is included in every fare.
