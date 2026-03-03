🚖 Call Taxi Booking Application

A simple Low-Level Design (LLD) based Java console application that simulates a Call Taxi Booking system.

📌 Project Description

This application allows customers to book taxis along a fixed linear route:

A — B — C — D — E — F

Each point is 15 km apart, and taxis are allocated based on availability, proximity, and earnings.

🏗️ Project Structure

CallTaxiBookingApplication

│

├── src

│   ├── com.kce.taxi.bean

│   │     ├── Booking.java

│   │     └── Taxi.java

│   │

│   ├── com.kce.taxi.service

│   │     └── TaxiService.java

│   │

│   ├── com.kce.taxi.main

│   │     └── Main.java

│   │

│   └── module-info.

🚕 Assumptions

Taxi Count: 4 (Scalable)

Initial Position: All taxis start at Point A

Points: A, B, C, D, E, F

Distance Between Points: 15 km

Travel Time Between Points: 1 hour

Fare Calculation:

First 5 km → Rs.100

After 5 km → Rs.10 per km

📜 Booking Rules

A free taxi at the pickup point is allocated first.

If no taxi is available at pickup, the nearest free taxi is allocated.

If multiple taxis are equally near, the taxi with lower earnings is allocated.

Taxis charge only from pickup to drop.

If no taxi is free, booking is rejected.

1️⃣ Call Taxi Booking

Allows customers to book a taxi by providing:

Customer ID

Pickup Point

Drop Point

Pickup Time

2️⃣ Display Taxi Details

Displays:

Taxi ID

Total Earnings

Booking History

▶️ How to Run

Open project in Eclipse / IntelliJ

Navigate to:

com.kce.taxi.main.Main

Run Main.java

🧠 Concepts Used

Object-Oriented Programming (OOP)

Encapsulation

Separation of Concerns

Java Collections (ArrayList)

Basic LLD Design Principles

🚀 Future Enhancements

Add Scanner-based interactive input

Add database integration

Add REST API using Spring Boot

Add priority queue optimization

Add GUI interface

👨‍💻 Author

Developed as part of LLD practice for Java.

Output:

<img width="833" height="569" alt="image" src="https://github.com/user-attachments/assets/71f29eeb-a13c-4138-bd2f-e90007fcc9ab" />
