# Customer Rewards API

## Overview

Customer Rewards API is a Spring Boot REST API that calculates reward points earned by customers based on their purchase transactions.

The application calculates:

- Reward points per transaction
- Reward points per customer per month
- Total reward points per customer

## Reward Calculation Rules

The reward points are calculated according to the following rules:

- Purchases of $50 or less earn 0 points.
- Purchases above $50 and up to $100 earn 1 point for every dollar above $50.
- Purchases above $100 earn:
  - 1 point for every dollar between $50 and $100
  - 2 points for every dollar above $100

For example:

$120 purchase:

- First $50 = 0 points
- Next $50 = 50 points
- Remaining $20 = 40 points

Total = 90 points.

## Technology Stack

- Java 25
- Spring Boot 4.1.1
- Spring Web MVC
- Spring Data JPA
- H2 Database
- Maven
- JUnit 5
- Mockito
- MockMvc

## Project Structure

```text
src/main/java/com/example/rewards
├── controller
│   └── RewardController.java
├── dto
│   ├── CustomerRewardsResponse.java
│   └── MonthlyReward.java
├── entity
│   ├── Customer.java
│   └── Transaction.java
├── exception
│   ├── GlobalExceptionHandler.java
│   └── ResourceNotFoundException.java
├── repository
│   ├── CustomerRepository.java
│   └── TransactionRepository.java
└── service
    ├── RewardService.java
    └── RewardServiceImpl.java