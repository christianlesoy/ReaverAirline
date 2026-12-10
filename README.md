# ReaverAirline - Airline Ticket Booking System

IT-OOPROG21 Final Project

> Version 1 (testing version). Not all features and OOP concepts are included yet.

## Members and Section

| **Member** | **Section** |
|---|---|
| Lesoy, Christian Chael M. | BSIT-2E |
| Ralota, Arturo | BSIT-2E |

## Features

- Menu-driven console program that repeats until the user chooses Exit.
- 6 sample Economy seats stored in an array.
- **[1] View seats**: displays the seat number, seat class, fare, and booking status (Available / Booked).
- **[2] Book a seat**: enter a seat number to change its status from Available to Booked.
- Economy seats have a sample fare of ₱3,500.00 per seat.

Not yet added: Business seats, flight information, passenger details, multiple-seat booking, total fare calculation, ticket summary, booking reference, cancellation, and boarding pass.

### Fare Rules

- Economy seat fare: ₱3,500.00 per seat.
- The fare is displayed when viewing the available seats.
- Total booking cost will be added when the booking process is expanded.

### Input Checks

The program displays a message instead of crashing when the user enters:

- An invalid menu choice or letters instead of a menu number.
- An unknown seat number.
- A seat that has already been booked.

## How to Run

Requires the JDK (Java 17 or newer recommended).

Open the project folder in Visual Studio Code. Open a terminal in the project folder, then compile the source files:

**Windows PowerShell**
```powershell
javac -d out (Get-ChildItem -Recurse src -Filter *.java).FullName
```

Run the program:

```powershell
java -cp out airline.app.Main
```

## Sample Run

```text
===== REAVER AIRLINE =====
1. View seats
2. Book a seat
0. Exit
Choose an option: 1

Seat       Class        Fare        Status
-----------------------------------------------
1A         Economy      ₱3500.00    Available
1B         Economy      ₱3500.00    Available
2A         Economy      ₱3500.00    Available
2B         Economy      ₱3500.00    Available
3A         Economy      ₱3500.00    Available
3B         Economy      ₱3500.00    Available

===== REAVER AIRLINE =====
1. View seats
2. Book a seat
0. Exit
Choose an option: 2
Enter seat number: 1A
Seat 1A has been booked.

===== REAVER AIRLINE =====
1. View seats
2. Book a seat
0. Exit
Choose an option: 2
Enter seat number: 1A
Seat 1A is already booked.

===== REAVER AIRLINE =====
1. View seats
2. Book a seat
0. Exit
Choose an option: 0
Thank you for using ReaverAirline!
```

## OOP Concepts Used

| **Concept** | **Where** |
|---|---|
| Classes and constructors | `Seat` and `EconomySeat` constructors |
| Encapsulation | Private fields in `Seat` and `EconomySeat`; booking status is changed through `book()` |
| Inheritance | `EconomySeat` extends `Seat` |
| Abstraction | Not yet added |
| Polymorphism | `Seat[]` stores `EconomySeat` objects, and the overridden `displayInfo()` method is called |
| Interfaces | Not yet added |
| Program logic | Array of seats, methods, if/else, while and for loops, and input checks in `Main` |

## Class Diagram

```mermaid
classDiagram
    class Seat {
        -String seatNumber
        -boolean booked
        +Seat(String seatNumber)
        +getSeatNumber() String
        +isBooked() boolean
        +book() boolean
        +displayInfo() void
    }

    class EconomySeat {
        -double fare
        +EconomySeat(String seatNumber, double fare)
        +getFare() double
        +displayInfo() void
    }

    Seat <|-- EconomySeat
```

## Files

| **File** | **Purpose** |
|---|---|
| `Main.java` | Main class: sample seats, menu, view and book operations, and seat search |
| `Seat.java` | Parent seat class with private fields, constructor, booking status, and display method |
| `EconomySeat.java` | Economy seat subclass with fare information and its own display method |

## Member Contributions

| **Member** | **Files / Methods** |
|---|---|
| Lesoy, Christian Chael M. | To be updated based on completed commits |
| Ralota, Arturo | To be updated based on completed commits |

## Submission

- Repository URL: [https://github.com/christianlesoy/ReaverAirline]
- Final commit link:
- Deadline: December 10, 2026, 8:00 PM (Philippine time).
