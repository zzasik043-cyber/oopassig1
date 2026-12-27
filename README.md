# CS 2155 — Assignment 1: Classes and Methods (Variant 1)

**Student:** Zhassulan Baikalov  
**Group:** IT-2609  
**Student ID:** 262391  
**Variant:** 1 (`HotelRoom` / `Hotel`)

## Project Description
This Java program models a hotel management system using two main classes:
- `HotelRoom` — represents a single room with a unique static ID generator, validation, encapsulation, getters/setters, `toString()`, and behavior methods (`book()`, `checkOut()`, `applyDiscount()`).
- `Hotel` — a container class managing an array of `HotelRoom` objects with `add()`, `removeById()`, `findById()`, `averagePrice()`, `countAvailable()`, and `printAll()`.
- `Main` — demonstrates all features and exception handling (`try/catch`).
- `HotelRoomTest` — runs 10 automated checks covering normal, boundary, and invalid cases.

## How to Run
Compile and run from the `src` folder:
```bash
javac *.java
java Main
java HotelRoomTest