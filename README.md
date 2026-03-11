# AddressBook Spring Boot CRUD Application

A simple yet powerful Address Book management system built with Spring Boot and H2 Database.

## Project Overview

This application provides a RESTful API for managing contacts with complete CRUD (Create, Read, Update, Delete) operations.

## Technology Stack

- **Framework**: Spring Boot 3.2.3
- **Language**: Java 17
- **Database**: H2 (In-Memory)
- **Build Tool**: Maven
- **ORM**: Spring Data JPA with Hibernate

## Project Structure

```
AddressBookApp
├── src/main/java/com/addressbook
│   ├── controller/
│   │   └── AddressBookController.java
│   ├── service/
│   │   └── AddressBookService.java
│   ├── repository/
│   │   └── ContactRepository.java
│   ├── model/
│   │   └── Contact.java
│   └── AddressBookAppApplication.java
├── src/main/resources/
│   └── application.properties
└── pom.xml
```

## Contact Fields

- `id` - Unique identifier (auto-generated)
- `firstName` - First name (required)
- `lastName` - Last name (required)
- `address` - Street address
- `city` - City
- `state` - State
- `zip` - ZIP code
- `phoneNumber` - Phone number (required)
- `email` - Email address (required, unique)

## Running the Application

### Prerequisites

- Java 17 or higher
- Maven 3.6 or higher

### Start the Application

```bash
cd /Users/shashikumaryadav/Documents/AddressBookApp
mvn clean install
mvn spring-boot:run
```

The application will start at: `http://localhost:8080`

## H2 Database Console

Access the H2 database console at: `http://localhost:8080/h2-console`

**Connection Details:**

- JDBC URL: `jdbc:h2:mem:addressbookdb`
- Username: `sa`
- Password: (leave empty)

## API Endpoints

### Get All Contacts

```bash
GET /contacts
```

### Get Contact by ID

```bash
GET /contacts/{id}
```

### Create New Contact

```bash
POST /contacts
Content-Type: application/json

{
  "firstName": "John",
  "lastName": "Doe",
  "address": "123 Main St",
  "city": "Springfield",
  "state": "IL",
  "zip": "62701",
  "phoneNumber": "217-555-0147",
  "email": "john.doe@example.com"
}
```

### Update Contact

```bash
PUT /contacts/{id}
Content-Type: application/json

{
  "firstName": "Jane",
  "lastName": "Smith",
  "address": "456 Oak Ave",
  "city": "Shelbyville",
  "state": "IL",
  "zip": "62702",
  "phoneNumber": "217-555-0148",
  "email": "jane.smith@example.com"
}
```

### Delete Contact

```bash
DELETE /contacts/{id}
```

## Example CURL Requests

### Create a Contact

```bash
curl -X POST http://localhost:8080/contacts \
  -H "Content-Type: application/json" \
  -d '{
    "firstName": "Shashi",
    "lastName": "Yadav",
    "address": "100 Krishna Road",
    "city": "Mathura",
    "state": "UP",
    "zip": "281001",
    "phoneNumber": "9876543210",
    "email": "shashi@example.com"
  }'
```

### Get All Contacts

```bash
curl http://localhost:8080/contacts
```

### Get Contact by ID

```bash
curl http://localhost:8080/contacts/1
```

### Update Contact

```bash
curl -X PUT http://localhost:8080/contacts/1 \
  -H "Content-Type: application/json" \
  -d '{
    "firstName": "ShashiUpdated",
    "lastName": "Yadav"
  }'
```

### Delete Contact

```bash
curl -X DELETE http://localhost:8080/contacts/1
```

## Architecture

```
Client (Curl/Postman/Browser)
        |
        v
Controller (REST Endpoints)
        |
        v
Service (Business Logic)
        |
        v
Repository (Data Access Layer)
        |
        v
H2 Database
```

## Git Workflow

### Main Branch

- Production-ready code
- Merged from dev branch

### Dev Branch

- Development branch
- Base for all feature branches

### Feature Branches

- Example: `UC1-create-contact`
- Created from `dev` branch
- Merged back to `dev` after completion

## Building and Testing

### Clean and Install

```bash
mvn clean install
```

### Run Tests

```bash
mvn test
```

### Build JAR

```bash
mvn clean package
```

## License

This project is open source and available under the MIT License.

## Author

AddressBook Application
