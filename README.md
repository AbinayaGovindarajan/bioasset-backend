# BioAsset Backend

This is the backend of my BioAsset project, a web app for the Biomedical Engineering (BME) department of a hospital. It keeps track of medical equipment like ventilators, defibrillators and ECG machines, and shows which machines are due for calibration or service, so nothing gets missed before NABH / JCI inspections.

Frontend: https://github.com/AbinayaGovindarajan/bioasset-frontend

## Why I built this

I am a Biomedical Engineering graduate, so I know how hard it is to maintain medical equipment on a regular schedule. A hospital has so many devices, and it is easy to get confused about which one is due for service. Hospitals also need periodic accreditation, so the maintenance records must always be ready.

With this app, a biomedical engineer can manage all the equipment in one place and service every device on time. When equipment is maintained properly, it is less likely to cause harm to patients, and it also lasts longer.

I built it during my Java full stack training at FITA Academy.

## What it does

- A hospital can register with its details, the Chief BME name and a unique @handle, then log in
- Dashboard shows total machines, active machines, machines due in the next 7 days and overdue machines
- Devices can be listed by risk level (high, medium, low) or by department
- Maintenance list shows the nearest due date first. When a device is marked as serviced, the service record is saved and the next due date is updated
- Audit log keeps the service history of every device

## How due dates work

Each device has a service interval in days (default is 180). When a device is marked as serviced, the next due date is set to the service date plus this interval.

The status is calculated from today's date every time the page loads, so nothing needs to be reset by hand:

- Green tick: the next due date is more than 7 days away
- Orange: due within the next 7 days
- Red: the due date has passed (overdue)

The risk level (high, medium, low) is used to group and sort the devices. It does not change the service interval, which can be set when adding a device.

## Built with

Java 17, Spring Boot, Spring Data JPA, MySQL, Maven, Lombok. Passwords are stored using BCrypt.

## Project structure

I followed the usual layers: Controller, Service, ServiceImpl, Repository and Modal (entities), with DTOs for request and response.

```
src/main/java/com/bioasset/bioassetbackend/
├── Controller/    REST endpoints
├── Dto/           request / response objects
├── Modal/         JPA entities and enums
├── Repository/    Spring Data JPA repositories
├── Service/       service interfaces
├── ServiceImpl/   business logic
├── config/        password encoder bean
└── exception/     global exception handler
```

## How to run

1. Install Java 17 and MySQL
2. Run database/schema.sql in MySQL to create the tables
3. Copy src/main/resources/application.properties.example to application.properties and put your MySQL username and password
4. Run `./mvnw spring-boot:run`
5. The API starts at http://localhost:8080

## API endpoints

- POST /api/auth/register
- POST /api/auth/login
- GET /api/dashboard?hospitalId=1
- GET /api/devices?hospitalId=1&sortBy=risk (or sortBy=department)
- POST /api/devices
- GET /api/maintenance?hospitalId=1
- POST /api/devices/{id}/service
- GET /api/audit-logs?hospitalId=1

I tested all of these using Postman.

## What I learned

- Building a REST API with the layered structure (controller, service, repository)
- Connecting Spring Boot with MySQL using JPA
- Validation and error handling with DTOs
- Setting up Lombok and Maven in Eclipse, and fixing package scanning problems
- Keeping the database password out of GitHub using .gitignore

## Next

- Add JWT login
- Email reminders for upcoming services
- Deploy it online

## Author

**Abinaya Govindarajan** : Java Full Stack developer | Biomedical Engineering graduate
