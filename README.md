# Airline Management System

A desktop application built with JavaFX for managing airline flights and passenger bookings. This system provides a user-friendly interface for viewing flights, booking tickets, and managing passenger information.

## Features

- **User Authentication**: Secure login system with username and password validation
- **Flight Management**: View and manage flight information including source, destination, takeoff times, and airline companies
- **Passenger Booking**: Book flights with passenger details including name, email, phone, and flight ID
- **Passenger Management**: View and manage passenger records with the ability to delete entries
- **Database Integration**: MySQL database for persistent data storage
- **Modern UI**: Clean and intuitive JavaFX-based user interface

## Technologies Used

- **Java 17**: Core programming language
- **JavaFX 17.0.6**: GUI framework for desktop application
- **MySQL 8.0.23**: Relational database management system
- **Maven**: Build automation and dependency management
- **MySQL Connector/J**: JDBC driver for MySQL database connectivity

## Prerequisites

Before running this application, ensure you have the following installed:

- Java Development Kit (JDK) 17 or higher
- Maven 3.6+ 
- MySQL Server 8.0 or higher
- IDE (IntelliJ IDEA, Eclipse, or VS Code recommended)

## Database Setup

1. **Install MySQL Server** (if not already installed)
   - Download from [MySQL Official Website](https://dev.mysql.com/downloads/mysql/)

2. **Create Databases**
   ```sql
   CREATE DATABASE flights;
   CREATE DATABASE passengers;
   ```

3. **The application will automatically create the required tables on first run:**
   - `flights` table: Stores flight information (id, source, destination, takeoff, company)
   - `passengers` table: Stores passenger booking information (ID, NAME, EMAIL, FLIGHT_ID, PHONE)

## Installation

1. **Clone the repository**
   ```bash
   git clone https://github.com/engr-muhammad-mansoor/airline-management-system.git
   cd airline-management-system
   ```

2. **Configure Database Connection**
   
   Update the database credentials in the following files:
   - `src/main/java/sample/my_project_uvt/MENU_controller.java` (line 71)
   - `src/main/java/sample/my_project_uvt/Passagers_controller.java` (line 88, 131)
   - `src/main/java/sample/my_project_uvt/Book_controller.java` (line 106)
   - `src/main/java/sample/my_project_uvt/MySqlConnect.java` (lines 21-22)
   
   Replace placeholders:
   - `your_username` with your MySQL username
   - `your_password` with your MySQL password
   - Adjust `localhost` and port (`3306`) if your MySQL server uses different settings

3. **Update Login Credentials**
   
   Modify the login password in `src/main/java/sample/my_project_uvt/LogIn.java` (line 72):
   ```java
   password2=password.getText().equals("your_desired_password");
   ```

4. **Build the project**
   ```bash
   mvn clean compile
   ```

## Running the Application

### Using Maven
```bash
mvn clean javafx:run
```

### Using IDE
1. Open the project in your IDE (IntelliJ IDEA, Eclipse, etc.)
2. Import as Maven project
3. Navigate to `src/main/java/sample/my_project_uvt/HelloApplication.java`
4. Run the `main` method

### Building Executable JAR
```bash
mvn clean package
```
The JAR file will be generated in the `target` directory.

## Project Structure

```
My Project UVT/
│
├── src/
│   └── main/
│       ├── java/
│       │   └── sample/
│       │       └── my_project_uvt/
│       │           ├── Database/
│       │           │   ├── MySQL.java          # Database abstraction layer
│       │           │   └── MySQLSettings.java  # Database configuration
│       │           ├── Book_controller.java    # Booking functionality controller
│       │           ├── flights.java            # Flight data model
│       │           ├── HelloApplication.java   # Main application entry point
│       │           ├── HelloController.java    # Initial controller
│       │           ├── LogIn.java              # Login controller
│       │           ├── MENU_controller.java    # Main menu controller
│       │           ├── MySqlConnect.java       # Database connection utility
│       │           ├── MySqlPassengers.java    # Passenger database operations
│       │           ├── Passagers_controller.java # Passenger management controller
│       │           └── passengers.java         # Passenger data model
│       │
│       └── resources/
│           └── sample/
│               └── my_project_uvt/
│                   ├── BOOK.fxml              # Booking UI layout
│                   ├── hello-view.fxml        # Login UI layout
│                   ├── MENU.fxml              # Main menu UI layout
│                   └── passagers.fxml         # Passenger management UI layout
│
├── pom.xml                                    # Maven configuration
├── module-info.java                           # Java module configuration
└── README.md                                  # This file
```

## Usage

1. **Login**
   - Launch the application
   - Enter your username (must not contain digits)
   - Enter your password
   - Click login to access the main menu

2. **View Flights**
   - The main menu displays all available flights in a table
   - Information includes: Flight ID, Source, Destination, Takeoff Time, and Company

3. **Book a Flight**
   - Click the "BOOK" button from the main menu
   - Fill in passenger details:
     - Passenger ID
     - Name
     - Email (must be valid email format)
     - Flight ID
     - Phone number
   - Click "Add" to create the booking

4. **View Passengers**
   - Click the "PASSAGERS" button from the main menu
   - View all passenger bookings in a table
   - Select a passenger and click "Delete" to remove a booking

## Key Classes

- **HelloApplication**: Main application class that initializes JavaFX and manages scene transitions
- **MySQL**: Abstract class providing database operations and connection management
- **MySqlPassengers**: Extension of database functionality for passenger operations
- **LogIn**: Handles user authentication and validation
- **MENU_controller**: Manages the main menu and flight display
- **Book_controller**: Handles flight booking with email validation
- **Passagers_controller**: Manages passenger record viewing and deletion

## Database Schema

### Flights Table
```sql
CREATE TABLE flights (
    id INT(11) PRIMARY KEY AUTO_INCREMENT,
    source VARCHAR(30) NOT NULL DEFAULT 'none',
    destination VARCHAR(30) NOT NULL,
    takeoff VARCHAR(30) NOT NULL,
    company VARCHAR(30) NOT NULL
);
```

### Passengers Table
```sql
CREATE TABLE passengers (
    ID INT(11) PRIMARY KEY AUTO_INCREMENT,
    NAME VARCHAR(30) NOT NULL DEFAULT 'none',
    EMAIL VARCHAR(30) NOT NULL,
    FLIGHT_ID VARCHAR(30) NOT NULL,
    PHONE VARCHAR(30) NOT NULL
);
```

## Troubleshooting

### Database Connection Issues
- Ensure MySQL server is running
- Verify database credentials are correct
- Check that the databases `flights` and `passengers` exist
- Verify MySQL is listening on the correct port (default: 3306)

### JavaFX Runtime Issues
- Ensure Java 17+ is installed
- Check that JavaFX dependencies are properly downloaded by Maven
- For module path issues, ensure `module-info.java` is correctly configured

### Build Issues
- Run `mvn clean` to clear previous build artifacts
- Verify internet connection for Maven dependency downloads
- Check that JDK 17 is set as the project SDK

## Future Enhancements

- [ ] User registration functionality
- [ ] Password encryption/hashing
- [ ] Flight search and filtering
- [ ] Booking confirmation and receipts
- [ ] Admin panel for flight management
- [ ] Email notifications for bookings
- [ ] Multi-user support with role-based access
- [ ] Export functionality for reports

## Contributing

Contributions are welcome! Please feel free to submit a Pull Request.

## License

This project is available for educational and portfolio purposes.

## Author

Developed as part of a Java desktop application portfolio project.

---

**Note**: Remember to configure your database credentials before running the application. The application uses placeholder values that must be replaced with your actual MySQL credentials.

