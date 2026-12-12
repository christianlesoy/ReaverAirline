# ReaverAirline - Ticket Booking System

IT-OOPROG21 Final Project

## Members

| Member | Section |
| --- | --- |
| Lesoy, Christian Chael M. | BSIT-2E |
| Ralota, Arturo | BSIT-2E |

## Features

- Menu-driven console program that repeats until the user chooses Exit
- Three available flights: Cebu to Manila, Cebu to Davao, and Manila to Cebu
- Independent seat inventory for each flight
- Six seats per flight: two Business seats and four Economy seats
- **View flights**: displays the flight number, origin, destination, and departure time
- **[1] View seats**: displays each seat number, class, fare, and status (Available / Booked)
- **[2] Book seats**: supports group bookings of up to three passengers
- Passenger information: full name, age, and 7-15 digit contact number
- Booking confirmation with a complete booking summary and total fare
- Individual boarding tickets with unique booking references
- **[3] View all bookings**: lists active bookings for the selected flight
- **[4] Choose another flight**: returns to flight selection
- **[5] Cancel booking**: finds a booking by reference, displays its details, and asks for Y/N confirmation

### Fare Rules

| Seat class | Fare |
| --- | --- |
| Business | PHP 7,500.00 per seat |
| Economy | PHP 3,500.00 per seat |

Group fare = sum of the fares for all selected seats.

### Input Checks

The program displays a message instead of crashing or accepting invalid information when the user enters:

- An invalid menu choice or letters instead of a menu number
- An unknown flight number
- An unknown seat number
- An already booked or duplicate seat
- A passenger count outside the range of 1 to 3
- An empty passenger name
- An age outside the range of 1 to 120
- A contact number that is not 7-15 digits
- An answer other than Y or N at a confirmation
- A booking reference that cannot be found
- A seat with no passenger booking

## How to Run

Requires the JDK (Java 17 or newer recommended).

Open the project folder in Visual Studio Code and open a terminal in the project folder.

**Windows PowerShell**

```powershell
javac -d out (Get-ChildItem -Recurse src -Filter *.java).FullName
java -cp out airline.app.Main
```

**Alternative Java command**

```powershell
javac -d out src/airline/app/*.java src/airline/model/*.java src/airline/service/*.java
java -cp out airline.app.Main
```

## Sample Run

```text
===== AVAILABLE FLIGHTS =====
Flight     Origin          Destination     Departure
-------------------------------------------------------
RA101      Cebu            Manila          08:00 AM
RA202      Cebu            Davao           10:30 AM
RA303      Manila          Cebu            02:00 PM
Enter flight number to continue (or 0 to exit): RA101

===== REAVER AIRLINE =====
Selected Flight: RA101
1. View seats
2. Book a seat
3. View all bookings
4. Choose another flight
5. Cancel booking
0. Exit
Choose an option: 1

===== SEATS FOR FLIGHT RA101 =====
Seat       Class        Fare         Status
-----------------------------------------------------
1A         Business     PHP 7500.00  Available
1B         Business     PHP 7500.00  Available
2A         Economy      PHP 3500.00  Available
2B         Economy      PHP 3500.00  Available
3A         Economy      PHP 3500.00  Available
3B         Economy      PHP 3500.00  Available

Choose an option: 2
How many passengers would you like to book for? (1-3, or 0 to cancel): 2

===== SELECT SEATS =====
Choose 2 different available seat(s).
Enter 0 at any seat prompt to cancel the entire booking.
Enter seat number for Passenger 1 (or 0 to cancel): 1A
Enter seat number for Passenger 2 (or 0 to cancel): 2A

===== ENTER PASSENGER INFORMATION =====

Passenger 1 of 2
Selected Seat: 1A
Enter full name: Christian Lesoy
Enter age: 20
Enter contact number (7-15 digits): 09123456789

Passenger 2 of 2
Selected Seat: 2A
Enter full name: Arturo Ralota
Enter age: 20
Enter contact number (7-15 digits): 09987654321

===== BOOKING SUMMARY =====
Flight: RA101
Route: Cebu to Manila
Departure: 08:00 AM
--------------------------------------------
Passenger 1: Christian Lesoy
Seat: 1A
Seat Class: Business
Fare: PHP 7500.00

Passenger 2: Arturo Ralota
Seat: 2A
Seat Class: Economy
Fare: PHP 3500.00
--------------------------------------------
TOTAL FARE: PHP 11000.00
--------------------------------------------
Are you sure you want to book these passengers on this flight? (Y/N): Y

All passenger bookings were successful!
Generating individual passenger tickets...

============================================
            REAVERAIRLINE TICKET
============================================
Booking Reference : RA-XXXXXXXX
--------------------------------------------
Passenger         : Christian Lesoy
Flight Number     : RA101
Origin            : Cebu
Destination       : Manila
Departure Time    : 08:00 AM
Seat Number       : 1A
Seat Class        : Business
Fare              : PHP 7500.00
--------------------------------------------
    Thank you for choosing ReaverAirline!
============================================

TOTAL GROUP FARE: PHP 11000.00

Choose an option: 3

===== BOOKINGS FOR RA101 =====
Route: Cebu to Manila
Departure: 08:00 AM

Seat       Passenger            Booking Ref      Status
------------------------------------------------------------------
1A         Christian Lesoy      RA-XXXXXXXX      Booked
2A         Arturo Ralota        RA-XXXXXXXX      Booked

Choose an option: 5

===== CANCEL BOOKING =====
You can cancel a booking from any available flight.
Enter 0 to return without cancelling.
Enter booking reference: RA-XXXXXXXX

===== BOOKING DETAILS =====
Booking Reference: RA-XXXXXXXX
Booking Status: Active
Passenger Name: Christian Lesoy
Flight Number: RA101
Origin: Cebu
Destination: Manila
Departure Time: 08:00 AM
Seat Number: 1A
Seat Class: Business
Fare: PHP 7500.00

Are you sure you want to cancel this booking? (Y/N): Y

Booking successfully cancelled.
Seat 1A on flight RA101 is now available again.

Choose an option: 0
Thank you for using ReaverAirline!
```

## OOP Concepts

| Concept | Where |
| --- | --- |
| Classes and constructors | `Flight`, `Seat`, `Passenger`, `EconomySeat`, `BusinessSeat`, and the service classes |
| Encapsulation | Private fields in `Seat`, `Flight`, and `Passenger`; getters and booking/cancellation methods control access |
| Inheritance | `EconomySeat` and `BusinessSeat` extend `Seat` |
| Polymorphism | `Seat[]` stores `EconomySeat` and `BusinessSeat` objects, and each subclass overrides `displayInfo()` |
| Arrays | Flight, seat, passenger, and selected-seat arrays are used throughout the program |
| Methods and control structures | Service methods use loops, conditionals, input validation, and exception handling |
| Runtime type handling | `FareService` uses `instanceof` to calculate fares and identify seat classes |
| Interfaces | The project currently does not use Java interfaces |
| Abstraction | The project currently does not use abstract classes |

## Class Diagram

```mermaid
classDiagram
    class Seat {
        -String seatNumber
        -boolean booked
        -Passenger passenger
        -String bookingReference
        +Seat(String seatNumber)
        +getSeatNumber() String
        +isBooked() boolean
        +getPassenger() Passenger
        +getBookingReference() String
        +book(Passenger passenger, String bookingReference) boolean
        +cancelBooking() boolean
        +displayInfo() void
    }

    class EconomySeat {
        -double fare
        +EconomySeat(String seatNumber, double fare)
        +getFare() double
        +displayInfo() void
    }

    class BusinessSeat {
        -double fare
        +BusinessSeat(String seatNumber, double fare)
        +getFare() double
        +displayInfo() void
    }

    class Passenger {
        -String fullName
        -int age
        -String contactNumber
        +Passenger(String fullName, int age, String contactNumber)
        +getFullName() String
        +getAge() int
        +getContactNumber() String
        +displayInfo() void
    }

    class Flight {
        -String flightNumber
        -String origin
        -String destination
        -String departureTime
        -Seat[] seats
        +Flight(String flightNumber, String origin, String destination, String departureTime, Seat[] seats)
        +getFlightNumber() String
        +getOrigin() String
        +getDestination() String
        +getDepartureTime() String
        +getSeats() Seat[]
        +displayInfo() void
    }

    class FareService {
        +calculateFare(Seat seat) double
        +getSeatClass(Seat seat) String
    }

    class FlightService {
        -Flight[] flights
        +displayFlights() void
        +getFlights() Flight[]
        +findFlight(String flightNumber) Flight
    }

    class BookingService {
        +displayBookings(Flight flight) void
        +findBookingByReference(Flight flight, String bookingReference) Seat
        +findFlightForBooking(Flight[] flights, String bookingReference) Flight
        +displayBookingDetails(Flight flight, Seat seat, FareService fareService) void
        +cancelBooking(Seat seat) boolean
    }

    class TicketService {
        +generateBookingReference() String
        +displayBookingSummary(Flight flight, Seat[] seats, Passenger[] passengers, FareService fareService) void
        +displayTicket(Flight flight, Seat seat, Passenger passenger, String bookingReference, FareService fareService) void
    }

    class Main {
        +main(String[] args) void
    }

    Seat <|-- EconomySeat
    Seat <|-- BusinessSeat
    Seat "1" --> "0..1" Passenger
    Flight "1" *-- "6" Seat
    Main ..> FlightService
    Main ..> BookingService
    Main ..> FareService
    Main ..> TicketService
    Main ..> Flight
    Main ..> Seat
    Main ..> Passenger
    BookingService ..> FareService
    BookingService ..> Flight
    BookingService ..> Seat
    TicketService ..> FareService
    TicketService ..> Flight
    TicketService ..> Seat
    TicketService ..> Passenger
    FlightService ..> Flight
    FareService ..> Seat
```

## Files

| File | Purpose |
| --- | --- |
| `src/airline/app/Main.java` | Main menu, flight selection, group booking, passenger input, cancellation, and input checks |
| `src/airline/model/Seat.java` | Base seat class with passenger data, booking reference, booking, and cancellation methods |
| `src/airline/model/EconomySeat.java` | Economy seat subclass with the Economy fare and display format |
| `src/airline/model/BusinessSeat.java` | Business seat subclass with the Business fare and display format |
| `src/airline/model/Flight.java` | Flight details and its seat array |
| `src/airline/model/Passenger.java` | Passenger name, age, and contact number |
| `src/airline/service/FlightService.java` | Creates and searches flights and seat inventories |
| `src/airline/service/FareService.java` | Calculates fares and identifies seat classes |
| `src/airline/service/BookingService.java` | Lists, searches, shows, and cancels bookings |
| `src/airline/service/TicketService.java` | Generates booking references, summaries, and individual tickets |

## Contributions

| Member | Files / methods |
| --- | --- |
| Lesoy, Christian Chael M. | Core seat and flight model, economy/business classes, passenger handling, input checks, flight selection, and booking cancellation |
| Ralota, Arturo | Fare calculation, booking management, group booking confirmation, booking summary, and ticket generation |

## Submission

- Repository URL: https://github.com/christianlesoy/ReaverAirline
- Final commit link: https://github.com/christianlesoy/ReaverAirline/commit/0c52d3116beef674a484d5dcb1578b5a5b7abded
- Deadline: December 10, 2026, 8:00 PM (Philippine time)