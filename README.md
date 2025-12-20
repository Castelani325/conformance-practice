# Functional Conformance Test Suite (Practice)

## 📖 About the Project
This project is a **Functional Conformance Test Suite** developed to practice API testing automation using **Java** and **RestAssured**.

The main goal is to simulate a "Conformance Check" scenario, validating if an external API (acting as a Resource Server) adheres to the expected behavior, data contracts, and HTTP status codes.

This project was created as part of my preparation for the **Junior Engineer** role, focusing on backend validation and code quality.

## 🛠 Tech Stack
* **Java 24**
* **RestAssured** (Fluent API Testing)
* **JUnit 5** (Test Runner)
* **Maven** (Dependency Management)
* **Git** (Version Control)

## ✅ Test Scenarios Covered
The suite validates the `jsonplaceholder.typicode.com` API against a mock specification:

| Method | Endpoint | Scenario | Expected Result |
|:---:|:---:|:---|:---|
| **GET** | `/users/{id}` | **Resource Availability:** Verify if a valid user is retrieved successfully. | `200 OK` + JSON Body |
| **GET** | `/users/{id}` | **Contract Validation:** Verify if mandatory fields (e.g., name, email) are present. | `NOT NULL` |
| **GET** | `/users` | **List Validation:** Verify if the API returns a list of objects correctly. | `Array Size > 0` |
| **POST** | `/users` | **Resource Creation:** Simulate the creation of a new user payload. | `201 Created` |

## 🚀 How to Run
Prerequisites: Java 17+ and Maven installed.

1. **Clone the repository:**
   ```bash
   git clone [https://github.com/castelani325/raidiam-conformance-practice.git](https://github.com/castelani325/raidiam-conformance-practice.git)


Created by Otávio Castelani
