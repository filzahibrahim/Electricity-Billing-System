# Electricity Billing System

A desktop GUI application built with JavaFX that simulates a real world electricity billing system, including slab based tariff calculation, tax computation, and a payment report viewer.

## Features
- Generate electricity bills based on customer meter number.
- Slab rate billing calculation (mirrors real Pakistani electricity tariff structure — different rates per usage bracket).
- Automatic tax and surcharge calculation (fuel surcharge, electricity duty, GST, income tax where applicable).
- Payment report table showing all customers, units consumed, and amount due.
- Clean, styled JavaFX interface with hover effects and custom styling.
- Input validation with error alerts for invalid entries.

## Tech Stack
- Java.
- JavaFX (GUI framework).
- Object Oriented Programming principles.

## How to Run
1. Make sure you have JavaFX SDK set up in your IDE (IntelliJ IDEA recommended).
2. Clone this repository.
3. Open the project and run `ElectricityBillingSystem.java`.
4. Enter a customer name and meter number from the sample data to generate a bill.

## Known Limitations & Future Improvements
- Customer data is currently hardcoded into arrays for demonstration purposes. A future version would connect to a real database (e.g. MySQL) for persistent storage.
- No login/authentication system yet, could be added for multi-user access.
- Bill history is not saved between sessions.

## What I Learned
Building this project helped me apply OOP principles in a real world context, understand JavaFX's component based UI structure, and implement multi tier conditional logic for slab based pricing calculations.
