# SERVICE-VOITURE Implementation Summary

## Overview
This microservice manages car (Voiture) entities and communicates with the SERVICE-CLIENT microservice using OpenFeign.

## Configuration

### application.properties
- **Server Port**: 8089
- **Service Name**: SERVICE-VOITURE
- **Eureka Discovery**: Enabled
- **Eureka Hostname**: localhost

## Components Created

### 1. Model Classes

#### Client (POJO)
- **Package**: `com.example.tp_19_service_voiture.model`
- **Fields**: 
  - `Long id`
  - `String nom`
  - `Float age`
- **Annotations**: @Data, @AllArgsConstructor, @NoArgsConstructor

#### Voiture (Entity)
- **Package**: `com.example.tp_19_service_voiture.model`
- **Fields**:
  - `Long id` (Primary Key, Auto-generated)
  - `String marque`
  - `String matricule`
  - `String model`
  - `Long idClient` (Foreign key reference - uses camelCase naming)
  - `Client client` (@Transient, @ManyToOne)
- **Annotations**: @Entity, @Data, @AllArgsConstructor, @NoArgsConstructor

### 2. Repository

#### VoitureRepository
- **Package**: `com.example.tp_19_service_voiture.repository`
- **Interface**: Extends JpaRepository<Voiture, Long>
- **Custom Methods**:
  - `List<Voiture> findByIdClient(Long idClient)` - Find all cars by client ID

### 3. Service Layer

#### ClientService (Feign Client)
- **Package**: `com.example.tp_19_service_voiture.service`
- **Type**: @FeignClient(name="SERVICE-CLIENT")
- **Methods**:
  - `Client clientById(@PathVariable Long id)` - Retrieves client data from SERVICE-CLIENT
  - **Endpoint**: GET /clients/{id}

### 4. Controller

#### VoitureController
- **Package**: `com.example.tp_19_service_voiture.controller`
- **Endpoints**:
  - `GET /voitures` - Get all cars with client information
  - `GET /voitures/{id}` - Get a specific car by ID with client information
  - `GET /voitures/client/{id}` - Get all cars for a specific client
  - `POST /voitures` - Create a new car
  - `PUT /voitures/{id}` - Update an existing car

### 5. Application Configuration

#### Tp19ServiceVoitureApplication
- **Annotations**: 
  - @SpringBootApplication
  - @EnableFeignClients (Required for OpenFeign)
- **CommandLineRunner Bean**: `initialiserBaseH2`
  - Initializes H2 database with test data
  - Fetches clients from SERVICE-CLIENT
  - Creates 3 test cars:
    - Toyota Corolla (A 25 333) for Client 1
    - Renault Megane (B 6 3456) for Client 1
    - Peugeot 301 (A 55 4444) for Client 2

## Dependencies (from pom.xml)
- Spring Boot Starter Data JPA
- Spring Boot Starter Web MVC
- Spring Boot Starter HATEOAS
- Spring Cloud Netflix Eureka Client
- Spring Cloud OpenFeign
- H2 Database
- Lombok

## Important Notes

1. **Field Naming**: The field `idClient` uses camelCase naming (Java convention). All related methods use `getIdClient()`, `setIdClient()`, and `findByIdClient()` for consistency with Spring Data JPA query derivation.

2. **Transient Client Field**: The `client` field in the Voiture entity is marked as @Transient, meaning it's not persisted to the database but populated at runtime from the CLIENT service.

3. **Service Communication**: The service uses OpenFeign to communicate with SERVICE-CLIENT. Make sure SERVICE-CLIENT is running and registered with Eureka before starting this service.

4. **Port Configuration**: The service runs on port 8089. Ensure this port is available.

## Build Status
✅ Project compiles successfully
✅ All components created
✅ No compilation errors

## Next Steps
1. Ensure Eureka Server is running
2. Ensure SERVICE-CLIENT is running and registered with Eureka
3. Start this SERVICE-VOITURE application
4. The CommandLineRunner will automatically initialize test data on startup

