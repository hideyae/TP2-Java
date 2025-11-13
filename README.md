# Library Management System (Java)

## Overview

This project is a simple **Library Management System** designed to model a small municipal library using **object-oriented programming in Java**.

The system manages:

* **Books** (`Book`)
* **Members** (`Member`)
* **Loans** (`Loan`)
* **The library** itself (`Library`)

The main objectives of this project are:

* Learning **object-oriented modeling**
* Implementing **immutable value objects** (`Isbn`, `Email`)
* Ensuring **data validation** and maintaining **invariants**
* Using **records** and **enums** in Java
* Practicing **collection encapsulation** and safe data access

## Features

* **Immutable Value Objects**
  `Isbn` and `Email` classes encapsulate their own validation and override `equals`, `hashCode`, and `toString`.

* **Book Management**
  Each `Book` has an `Isbn`, `title`, `author`, and `publicationYear`. Validation is performed during instantiation.

* **Member Management**
  Each `Member` has an `id`, `fullName`, `email`, and `registrationDate`. All fields are validated in the constructor.

* **Loan Tracking**
  `Loan` represents a book borrowed by a member, with attributes like `loanDate`, `dueDate`, and `status` (`ONGOING`, `RETURNED`, `LATE`).

  * Validates dates
  * Tracks overdue books
  * Allows status transitions based on rules

* **Library Class**
  Encapsulates collections of books, members, and loans. Provides methods:

  * `addBook(Book book)`
  * `registerMember(Member member)`
  * `loanBook(Book book, Member member, LocalDate dueDate)`
  * `getCurrentLoans()` 

## TP Structure

```
src/
├── library/
│   ├── Isbn.java
│   ├── Email.java
│   ├── Book.java
│   ├── Member.java
│   ├── Loan.java
│   ├── LoanStatus.java
│   └── Library.java
|   └── TestObjects.java
└── 
