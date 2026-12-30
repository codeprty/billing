# Billing Module

>**Course project:** This application was built as part of the *Advanced Web Development* course. It is a prototype for learning purposes and is not intended for commercial use or production deployment.

## About the Project

A billing service for a grocery store, built with Spring Boot. It is a backend REST API with no web pages, and payments are **simulated**.

## Features

- Pay by Google Pay or credit card
- Payment mode is not case-sensitive
- Unsupported or missing payment modes are rejected
- Payment processor is chosen at runtime by a factory
- Dependencies are supplied through constructor injection and Java configuration

## Tech Stack

| Layer | Technology |
| --- | ---|
| Language | Java 17 |
| Framework | Spring Boot 3.4 (Spring MVC) |
| Testing | JUnit 5 |
| Build | Maven (wrapper included) |
| Tools | Eclipse IDE |

## Project Structure

```
src/main/java/com/example/billing/
├── config/            Creates the payment factory bean
├── controller/        Handles web requests
├── service/           Payment logic
└── externallibrary/   Simulated third-party payment library
```

## Getting Started

You need JDK 17 or newer.

1. Clone the repository:

```bash
git clone https://github.com/codeprty/billing.git
cd billing
```

2. In Eclipse, import it as an existing Maven project, right-click the project and select **Maven > Update Project**, then right-click `BillingApplication.java` and select **Run As > Java Application**.

The service runs at `http://localhost:8080`.

## Usage

Try these requests from Git Bash while the application is running:

```bash
# Google Pay
curl -i -X POST "http://localhost:8080/api/billing/pay?paymentMode=gpay"

# Credit card
curl -i -X POST "http://localhost:8080/api/billing/pay?paymentMode=credit_card"

# Capital letters
curl -i -X POST "http://localhost:8080/api/billing/pay?paymentMode=GPAY"

# Unsupported mode
curl -i -X POST "http://localhost:8080/api/billing/pay?paymentMode=cash"

# No mode
curl -i -X POST "http://localhost:8080/api/billing/pay"

# GET instead of POST
curl -i "http://localhost:8080/api/billing/pay?paymentMode=gpay"
```

| Test | Expected |
| --- | --- |
| `gpay` | 200, `Payment successful` |
| `credit_card` | 200, `Payment successful` |
| `GPAY` (capitals) | 200, `Payment successful` |
| `cash` | 400, `Invalid payment mode` |
| No mode | 400, Spring's error message |
| GET instead of POST | 405, method not allowed |

## Running the Tests

In Eclipse, right-click `BillingApplicationTests.java` and select **Run As > JUnit Test**. The tests cover Google Pay, credit card, an unknown mode and a missing mode.

## Known Limitations

- No real payment provider, amount or transaction record
- No authentication
- No front end

## Possible Improvements

- Accept an amount and return a receipt
- Add a payment page
- Upgrade to a newer Spring Boot version