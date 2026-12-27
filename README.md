Car Rental Management System (OOP Assignment 1)

Student: Makan Adilzhan
Group: IT 2611
University: Astana IT University
Course: Object-Oriented Programming 

Project Overview

A console-based Car Rental Management System implemented in Java. The project demonstrates core OOP principles including encapsulation, constructor overloading, input validation with exceptions, and fixed-size array container management.

Project Structure

• src/RentalCar.java — Entity class representing a rental vehicle with auto-incremented id, brand, model, years, price, and rented status. Includes validation via setters (IllegalArgumentException), overridden toString(), and behavior methods (rent(), reterncar(), applydiscond()).
• src/RentalAgency.java — Container class managing a fixed-capacity array of RentalCar objects (add, findid, removeid with left array shifting, printall, printavai, and avprice).
• src/main.java — Demonstrates all features of both classes, boundary scenarios (full agency, double rental), and try/catch exception handling without user input.
• src/RentalCarTest.java — Automated test suite verifying normal, edge, and validation cases with [PASS] / [FAIL] console output.

How to Compile and Run

bash
javac src/*.java
java -cp src main
java -cp src RentalCarTest
