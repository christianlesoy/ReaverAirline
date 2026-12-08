# ReaverAirline - Airline Ticket Booking System

**IT-OOPROG21 Final Project**  
**Version 1.0 (development version)**

This project is a menu-driven, console-based airline ticket booking system developed in Java. It is being built in small, working phases. Each phase is intended to be committed separately so the Git history shows the actual development process.

> This is the starter structure. Source code will be added phase by phase. Features and OOP concepts marked as planned are not yet implemented.

## Members and Section

| Member | Section |
|---|---|
| Lesoy, Christian Chael M. | BSIT-2E |
| Ralota, Arturo | BSIT-2E |

## Features

### Planned features
- Menu-driven console application that returns to the main menu until the user chooses Exit.
- Display available sample flights and their seat availability.
- Display seats and their current booking status.
- Book one or more seats for a passenger.
- Calculate the total fare based on seat class.
- Generate a booking reference and print a ticket / e-boarding-pass summary.
- Cancel a booking and return its seats to Available status.
- Validate user input and display helpful messages instead of terminating unexpectedly.

## Fare Rules

Planned fare calculation:
- Economy seats use the Economy fare.
- Business seats use the Business fare.
- The total booking fare is the sum of the fares for all selected seats.
- The final fare values will be documented here when the seat classes are implemented.

## Input Checks

The completed program is intended to handle:
- Letters or invalid values entered where a menu number is expected.
- Unknown flight IDs.
- Empty passenger names.
- Unknown seat IDs.
- Seats that are already booked.
- Duplicate seat IDs in one booking request.
- Empty seat selections.
- Invalid or unknown booking references.
- Cancellation requests for bookings that cannot be cancelled.

A booking should validate all requested seats before changing any seat status. This prevents a partly completed booking when one of the selected seats is invalid or unavailable.

## How to Run

**Requirements:** JDK 17 or newer and Visual Studio Code (or another Java editor).

Open the project folder in Visual Studio Code. Open the integrated terminal using **Terminal > New Terminal**.

Compile the Java source files from the project root:

### Windows PowerShell
```powershell
javac -d out (Get-ChildItem -Recurse src -Filter *.java).FullName
```

### macOS / Linux
```bash
javac -d out $(find src -name "*.java")
```

Run the application:

```bash
java -cp out airline.app.Main
```

After later phases add classes, the same compile-and-run commands should continue to work. No `.bat` launcher is required; the project is intended to be run manually from the VS Code terminal.

## Sample Run

The sample run will be added after the first working phase. It will be updated as the booking features are introduced.

## OOP Concepts Used

| Concept | Planned implementation |
|---|---|
| Classes and constructors | `Main`, `Seat`, `Flight`, ticket and service classes |
| Encapsulation | Private fields with controlled access through methods |
| Inheritance | `EconomySeat` and `BusinessSeat` inherit from `Seat` |
| Abstraction | `Seat` will become an abstract parent class when the seat subclasses are introduced |
| Polymorphism | A parent-type `Seat` reference/array will work with overridden subclass behavior |
| Interface | A booking-related interface will define the booking operations |
| Arrays | Sample flights and/or seats will be stored in arrays |
| Control structures | Menu loops, selection logic, and input validation |

## Class Diagram

The planned class diagram will be added and updated as the implementation progresses. The final diagram will reflect the classes and relationships actually present in the source code.

## Files

| File / Folder | Purpose |
|---|---|
| `src/airline/app/` | Application entry point and console menu |
| `src/airline/model/` | Flight, seat, and ticket model classes |
| `src/airline/service/` | Booking interface and booking logic |
| `docs/` | Supporting project documentation |
| `README.md` | Project overview, instructions, OOP concepts, and documentation |

## Member Contributions

Contributions will be recorded as the project is developed. Each member should make their own commits for the work they actually complete.

| Member | Contributions |
|---|---|
| Lesoy, Christian Chael M. | To be filled in with actual completed phases and commits |
| Ralota, Arturo | To be filled in with actual completed phases and commits |

## Submission

- **Repository URL:** Add the shared GitHub repository URL here.
- **Final commit link:** Add the final commit link after the project is completed.
- **Deadline:** December 10, 2026, 8:00 PM (Philippine time).

---

**Development rule:** Each phase must compile and run before moving to the next phase. Commit the working phase first; then add the next feature in a separate commit. The README and class diagram should be updated when the implementation changes.
