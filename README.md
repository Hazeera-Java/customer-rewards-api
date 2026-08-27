# Customer Rewards API

A Spring Boot REST API that calculates customer reward points based on purchase transactions over a three-month period.

## Problem Statement

A retailer offers a rewards program to its customers based on transaction amounts:

- **2 points** for every dollar spent **over $100**
- **1 point** for every dollar spent **between $50 and $100**

### Example

For a transaction of **$120**:

- Amount between $50 and $100 = $50 → 50 points
- Amount above $100 = $20 → 40 points

**Total Reward Points = 90**

---

## Solution Overview

This application:

- Stores customer transactions in an H2 database
- Calculates reward points for each transaction
- Aggregates reward points per customer per month and total rewards
- Exposes REST APIs for retrieving rewards summaries

## Technology Stack

- Java 25
- Spring Boot 4.1.1
- Spring Data JPA
- Spring Validation
- H2 In-Memory Database
- Maven
- REST API

## Reward Calculation Logic

```text
If Transaction Amount <= 50:
    0 points

If Transaction Amount > 50 and <= 100:
    (Amount - 50) points

If Transaction Amount > 100:
    50 points + 2 × (Amount - 100)
```

## API Endpoints

### Get Rewards Summary for All Customers

```http
GET /api/rewards
```

### Get Rewards for a Specific Customer

```http
GET /api/rewards/{customerId}
```

## Running the Application

### Build

```bash
mvn clean install
```

### Run

```bash
mvn spring-boot:run
```

Application URL:

```text
http://localhost:8080
```

## H2 Console

```text
http://localhost:8080/h2-console
```

JDBC URL:

```text
jdbc:h2:mem:rewardsdb
```
## GitHub Repository

```text
https://github.com/<your-github-username>/customer-rewards-api
```

## Author

**Shaike Hazeera**

Senior Consultant
