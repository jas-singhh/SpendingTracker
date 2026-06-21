# Spending Tracker

A desktop application developed in Java for managing personal expenditure. The application enables users to record, organise, and analyse their spending using a MySQL database for persistent storage.

## Features

- Add new expenses
- Delete expense records
- Categorise spending
- View all recorded transactions
- Calculate total expenditure
- Store data in a MySQL database
- User-friendly Java Swing interface

## Technologies

- Java
- Java Swing
- MySQL
- JDBC
- NetBeans IDE

## Database

This application uses a MySQL database to store expense records.

Example tables include:

- `expenses`
- `categories`

## Project Structure

```
SpendingTracker/
├── src/              # Java source files
├── nbproject/        # NetBeans project configuration
├── build.xml         # Apache Ant build script
├── database/         # SQL scripts (optional)
├── README.md
└── .gitignore
```

## Getting Started

### Prerequisites

- Java JDK 
- NetBeans IDE
- MySQL Server 8.x
- MySQL Connector/J (JDBC Driver)

### Installation

1. Clone the repository

```bash
git clone https://github.com/jas-singhh/SpendingTracker.git
```

2. Create a MySQL database.

```sql
CREATE DATABASE spending_db;
```

3. Import the SQL schema (if provided).

4. Update the database connection details in the project:

- Database URL
- Username
- Password

5. Open the project in NetBeans and run it.

## Screenshots

Screenshots will be added as development progresses.
