# Hotel Management System

## Project Overview

A console-based Hotel Management System developed using
Java, JDBC and MySQL. This application helps manage
customers, hotel rooms, bookings and billing efficiently.

## Technologies Used

- Java
- JDBC
- MySQL
- SQL
- IntelliJ IDEA

## Features

- Add, view, update and delete customers
- View all hotel rooms
- Check room availability by date
- Book hotel rooms
- View booking details
- Cancel room bookings
- Calculate bills automatically
- Apply discounts based on stay duration
- Prevent overlapping room bookings
- Input and date validation
- Exception handling

## Database Structure

The project uses three database tables:

- customer
- room
- booking

## Project Structure

- Main.java - Menu and user interaction
- DBConnection.java - Database connectivity
- customer.java - Customer model
- customerDao.java - Customer operations
- room.java - Room model
- roomdao.java - Room operations
- Booking.java - Booking model
- BookingDao.java - Booking and billing operations

## How to Run

1. Install Java JDK and MySQL.
2. Open the project in IntelliJ IDEA.
3. Configure MySQL Connector/J.
4. Create the hotel_db database and required tables.
5. Set DB_USER and DB_PASSWORD environment variables.
6. Run Main.java.
7. Select an option from the application menu.

## Security

- Database credentials use environment variables.
- PreparedStatement is used for SQL queries.
- Database connections use try-with-resources.
- User inputs are validated.

## Future Enhancements

- Graphical User Interface
- Spring Boot integration
- Online room booking
- Admin authentication
- Payment integration

## Author

Aditya Jha

Aspiring Software Engineer