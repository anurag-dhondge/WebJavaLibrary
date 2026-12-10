# Library Management REST API

A RESTful backend service built with **Spring Boot**, **Spring Data JPA**, and **MySQL** for managing publishers, book inventory, availability filtering, stock cleanup, and dynamic price updates through clean, structured endpoints.

## Table of Contents

- [1. Project Overview](#1-project-overview)
- [2. Feature Breakdown](#2-feature-breakdown)
- [3. Architecture](#3-architecture)
- [4. Tech Stack](#4-tech-stack)
- [5. Directory Structure](#5-directory-structure)
- [6. Prerequisites](#6-prerequisites)
- [7. Installation — Step by Step](#7-installation--step-by-step)
  - [Step 1 – Clone the Repository](#step-1--clone-the-repository)
  - [Step 2 – Create the MySQL Database](#step-2--create-the-mysql-database)
  - [Step 3 – Configure Application Properties](#step-3--configure-application-properties)
  - [Step 4 – Build and Verify Dependencies](#step-4--build-and-verify-dependencies)
- [8. Starting the Application](#8-starting-the-application)
  - [Option A – Spring Tool Suite (STS)](#option-a--spring-tool-suite-sts)
  - [Option B – Maven CLI](#option-b--maven-cli)
- [9. API Reference](#9-api-reference)
- [10. Database Schema & Entity Relationships](#10-database-schema--entity-relationships)
- [11. Service & Persistence Pipeline Details](#11-service--persistence-pipeline-details)
- [12. Error Handling & HTTP Status Codes](#12-error-handling--http-status-codes)
- [13. Postman Testing Workflow](#13-postman-testing-workflow)
- [14. Troubleshooting](#14-troubleshooting)
- [Quick Reference Card](#quick-reference-card)

---

## 1. Project Overview

**Library Management REST API** is a layered Java 21 backend application running on embedded Apache Tomcat (`:8080`). It exposes REST endpoints to manage publishing houses and their book catalogs in a relational MySQL database (`library_db`).

The project uses **unidirectional JPA mappings** (`Book` → `Publisher`) to prevent JSON serialization loops, DTO validation for clean request/response contracts, and `@RestControllerAdvice` for centralized exception responses.

---

## 2. Feature Breakdown

| Feature | Description | Layer / Component |
| :--- | :--- | :--- |
| **Publisher Lookup by Country** | Retrieves all registered publishers operating in a given country | `LibraryController` → `PublisherRepository` |
| **Book Catalog Creation** | Adds a new book and links it to an existing publisher by `publisherId` | `LibraryService` → `BookRepository` |
| **Available Books Filtering** | Lists all in-stock books (`stockQuantity > 0`) filtered by category | `BookRepository` derived query |
| **Out-of-Stock Cleanup** | Deletes all zero-stock books belonging to a specific publisher | `@Transactional` delete in `LibraryService` |
| **Price Updates (`PUT` & `PATCH`)** | Updates book pricing matched by `publisherId` and book `title` | `LibraryController` → `LibraryService` |
| **Global Exception Handling** | Converts missing records and validation failures into structured JSON errors | `GlobalExceptionHandler` (`@RestControllerAdvice`) |

---

## 3. Architecture

```text
┌───────────────────────────────────────────────────────────┐
│                API Client / Postman  :8080                │
│         (JSON Requests & HTTP Status Inspection)          │
└─────────────────────────────┬─────────────────────────────┘
                              │  HTTP (GET, POST, PUT, PATCH, DELETE)
                              ▼
┌───────────────────────────────────────────────────────────┐
│              Spring Boot Application  :8080               │
│  ┌─────────────────────────────────────────────────────┐  │
│  │               Controller Layer                      │  │
│  │  LibraryController.java  │  GlobalExceptionHandler  │  │
│  └──────────────────────────┬──────────────────────────┘  │
│                             │ DTOs                        │
│  ┌──────────────────────────▼──────────────────────────┐  │
│  │                Service Layer                        │  │
│  │  LibraryService.java     │  LibraryServiceImpl.java │  │
│  └──────────────────────────┬──────────────────────────┘  │
│                             │ Entities                    │
│  ┌──────────────────────────▼──────────────────────────┐  │
│  │              Repository Layer (JPA)                 │  │
│  │  PublisherRepository     │  BookRepository          │  │
│  └──────────────────────────┬──────────────────────────┘  │
└─────────────────────────────┼─────────────────────────────┘
                              │  JDBC / Hibernate ORM
                              ▼
┌───────────────────────────────────────────────────────────┐
│                  MySQL 8 Database  :3306                  │
│          library_db  (publishers  ◄──  books)             │
└───────────────────────────────────────────────────────────┘
