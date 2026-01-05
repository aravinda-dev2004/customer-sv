# Customer Management System

A modern, responsive web application for managing customer information built with Spring Boot and Bootstrap 5. This application provides a user-friendly interface for adding, viewing, and searching customer records with real-time updates.

## Table of Contents

- [Features](#features)
- [Technology Stack](#technology-stack)
- [Prerequisites](#prerequisites)
- [Installation](#installation)
- [Configuration](#configuration)
- [Running the Application](#running-the-application)
- [Project Structure](#project-structure)
- [API Endpoints](#api-endpoints)
- [Usage Guide](#usage-guide)
- [Screenshots](#screenshots)
- [Contributing](#contributing)
- [License](#license)
- [Support](#support)

## Features

### Core Functionality
- ✅ **Add Customer**: Create new customer records with comprehensive information
- ✅ **View Customers**: Display all customers in a detailed table view with complete information
- ✅ **Search Customers**: Search customers by ID or Name with real-time results
- ✅ **Customer Details Modal**: View full customer information in a modal popup
- ✅ **Responsive Design**: Works seamlessly on desktop, tablet, and mobile devices
- ✅ **Real-time Updates**: Dashboard updates automatically when customers are added

### UI/UX Features
- 🎨 Modern Bootstrap 5 design with custom styling
- 📱 Fully responsive layout
- 🎯 Intuitive tab-based navigation
- 💫 Smooth animations and transitions
- 📊 Professional card-based layout
- 🔍 Real-time search with instant results

### Data Management
- **Customer Fields**: ID, Title, Name, Date of Birth, Salary, Address, City, Province, Postal Code
- **In-Memory Storage**: Quick data persistence (resets on restart)
- **Data Validation**: Form validation on client and server side

## Technology Stack

### Backend
- **Java 17** - Programming Language
- **Spring Boot 4.0.1** - Framework
- **Spring MVC** - Web Framework
- **Maven 3.9.12** - Build Tool
- **Lombok** - Code Generation Library

### Frontend
- **HTML5** - Markup
- **Bootstrap 5.3.0** - CSS Framework
- **jQuery 3.6.0** - JavaScript Library
- **Thymeleaf** - Server-side Template Engine
- **CSS3** - Styling

### Additional Libraries
- **SpringDoc OpenAPI 3.0.0** - API Documentation (Swagger UI)
- **WebJars** - Client-side Dependencies

## Prerequisites

Before you begin, ensure you have the following installed:

- **Java Development Kit (JDK) 17 or higher**
  ```bash
  java -version
  ```
- **Maven 3.6.0 or higher**
  ```bash
  mvn --version
  ```
- **Git** (optional, for version control)
- **Web Browser** (Chrome, Firefox, Safari, Edge - latest version recommended)

## Installation

### Step 1: Clone or Download the Project

```bash
# Clone the repository (if using Git)
git clone <repository-url>
cd customer-sv

# Or download and extract the ZIP file
```

### Step 2: Navigate to Project Directory

```powershell
cd <your-project-path>
# Example: cd c:\Users\YourUsername\Desktop\customer-sv
```

### Step 3: Install Maven (if not installed)

```powershell
# Download and install Maven from the official source
# Or use the provided Maven installation path in your system
```

### Step 4: Build the Project

```powershell
# Using Maven installed on system
mvn clean install

# Or using the full Maven path
<maven-path>/mvn clean install
# Example: C:\Users\YourUsername\.maven\maven-3.9.12\bin\mvn clean install
```

This command will:
- Clean previous builds
- Download all dependencies
- Compile the code
- Run tests
- Package the application

## Configuration

### Application Properties

Create or modify `src/main/resources/application.properties`:

```properties
# Server Configuration
server.port=8080
server.servlet.context-path=/

# Application Name
spring.application.name=customer-sv

# Thymeleaf Configuration
spring.thymeleaf.mode=HTML
spring.thymeleaf.encoding=UTF-8
spring.thymeleaf.cache=false

# Logging
logging.level.root=INFO
logging.level.edu.icet=DEBUG
```

### JDK Configuration

The project is configured to use **Java 17**. If you need to use a different version:

1. Update `pom.xml`:
```xml
<properties>
    <maven.compiler.source>17</maven.compiler.source>
    <maven.compiler.target>17</maven.compiler.target>
</properties>
```

2. Or set JAVA_HOME environment variable:
```powershell
$env:JAVA_HOME = "<path-to-jdk-17>"
# Example: $env:JAVA_HOME = "C:\Program Files\Java\jdk-17"
```

## Running the Application

### Method 1: Using Maven Spring Boot Plugin (Recommended)

```powershell
# Navigate to project directory
cd <your-project-path>

# Run the application
mvn spring-boot:run
```

### Method 2: Using Full Maven Path

```powershell
<maven-path>/mvn spring-boot:run
# Example: C:\Users\YourUsername\.maven\maven-3.9.12\bin\mvn spring-boot:run
```

### Method 3: Run JAR File

```powershell
# Build the project first
mvn clean install

# Run the generated JAR file
java -jar target/customer-sv-1.0-SNAPSHOT.jar
```

### Access the Application

Once the application starts, open your web browser and navigate to:

```
http://localhost:8080/
```

You should see the Customer Management System dashboard.

## Project Structure

```
customer-sv/
│
├── src/
│   ├── main/
│   │   ├── java/edu/icet/
│   │   │   ├── Gender.java                          # Gender enumeration
│   │   │   ├── Main.java                            # Application entry point
│   │   │   ├── controller/
│   │   │   │   └── CustomerController.java          # Request handlers
│   │   │   ├── model/
│   │   │   │   └── Customer.java                    # Data model with Lombok
│   │   │   └── service/
│   │   │       └── CustomerService.java             # Business logic
│   │   │
│   │   └── resources/
│   │       ├── application.properties               # Application config
│   │       ├── static/
│   │       │   └── css/
│   │       │       └── style.css                    # Custom CSS styles
│   │       └── templates/
│   │           └── index.html                       # Main HTML template
│   │
│   └── test/
│       └── java/                                    # Unit tests
│
├── target/                                          # Build output
├── pom.xml                                          # Maven configuration
├── README.md                                        # Project documentation
├── LICENSE                                          # MIT License
└── .gitignore                                       # Git ignore rules
```

## API Endpoints

### REST API Reference

#### Get All Customers
```
GET /Get-customer
Content-Type: application/json

Response: [
  {
    "id": "C001",
    "taitle": "Mr",
    "name": "John Doe",
    "dob": 1609459200000,
    "salary": 50000.00,
    "address": "123 Main Street",
    "city": "New York",
    "province": "NY",
    "postalcode": "10001"
  }
]
```

#### Add New Customer
```
POST /Add-Customer
Content-Type: application/json

Request Body:
{
  "id": "C002",
  "taitle": "Ms",
  "name": "Jane Smith",
  "dob": 1577836800000,
  "salary": 55000.00,
  "address": "456 Oak Avenue",
  "city": "Los Angeles",
  "province": "CA",
  "postalcode": "90001"
}

Response: No content (HTTP 200)
```

#### Get Customer Names
```
GET /name
Content-Type: application/json

Response: ["John Doe", "Jane Smith"]
```

#### Add Customer Name
```
POST /Add-Customer-name
Content-Type: application/json

Request Body: "John Doe"

Response: No content (HTTP 200)
```

### Frontend Routes

| Route | Description |
|-------|-------------|
| `/` | Main dashboard page with all tabs |
| Dashboard Tab | Add customer and quick view |
| View Customers Tab | Detailed customer information |
| Search Tab | Search and filter customers |

## Usage Guide

### Adding a New Customer

1. **Navigate to Dashboard Tab**
2. **Fill in the form with customer details:**
   - Customer ID (required)
   - Title (Mr, Mrs, Ms, Dr)
   - Name (required)
   - Date of Birth (optional)
   - Salary (optional)
   - Address (optional)
   - City (optional)
   - Province (optional)
   - Postal Code (optional)
3. **Click "Add Customer" button**
4. **Confirm the success message**
5. **Customer will appear in the customer list automatically**

### Viewing All Customers

1. **Click on "View Customers" tab**
2. **Browse the complete customer table with all details**
3. **Click "View" button on any row to see full details in a modal**
4. **Modal displays formatted customer information**

### Searching for a Customer

1. **Click on "Search" tab**
2. **Enter customer ID or name in the search box**
3. **Press Enter or click "Search" button**
4. **Results appear as customer cards**
5. **Click "View Full Details" to see complete information**

### Viewing Customer Details

1. **From View Customers tab**: Click "View" button
2. **From Search results**: Click "View Full Details" button
3. **Modal opens showing all customer information**
4. **Click "Close" button to dismiss modal**

## Screenshots

### Dashboard Tab
- Add Customer Form (left column)
- Quick Customer List (right column)
- Form inputs for all customer fields
- Real-time list update

### View Customers Tab
- Comprehensive data table
- All customer fields displayed
- View button for detailed information
- Responsive table layout

### Search Tab
- Search input field
- Search results as customer cards
- No results message when applicable
- Quick access to full details

## Troubleshooting

### Common Issues

**Issue: Port 8080 already in use**
```powershell
# Change port in application.properties
server.port=8081

# Or kill the process using port 8080
netstat -ano | findstr :8080
taskkill /PID <PID> /F
```

**Issue: Maven not found**
```powershell
# Add Maven to PATH or use full path
C:\Users\Hp\.maven\maven-3.9.12\bin\mvn clean install
```

**Issue: Java version mismatch**
```powershell
# Check Java version
java -version

# Set JAVA_HOME
$env:JAVA_HOME = "C:\Program Files\Java\jdk-17"
```

**Issue: Build failures**
```powershell
# Clean Maven cache
mvn clean

# Rebuild with verbose output
mvn clean install -X
```

## API Documentation

The application includes **Swagger UI** for API documentation. Access it at:

```
http://localhost:8080/swagger-ui.html
```

This provides an interactive interface to test all REST endpoints.

## Performance Notes

- **In-Memory Storage**: Data is stored in ArrayList and resets on application restart
- **Response Time**: Real-time updates with AJAX calls
- **Database Ready**: Can be upgraded to use a database (MySQL, PostgreSQL) by adding JPA/Hibernate dependencies

## Future Enhancements

- [ ] Database integration (MySQL/PostgreSQL)
- [ ] User authentication and authorization
- [ ] Edit customer functionality
- [ ] Delete customer functionality
- [ ] Export customers to CSV/PDF
- [ ] Customer profile pictures
- [ ] Advanced filtering and sorting
- [ ] Pagination for large datasets
- [ ] Email notifications
- [ ] Customer activity logging

## Contributing

Contributions are welcome! To contribute:

1. **Fork the repository**
2. **Create a feature branch** (`git checkout -b feature/AmazingFeature`)
3. **Commit your changes** (`git commit -m 'Add AmazingFeature'`)
4. **Push to the branch** (`git push origin feature/AmazingFeature`)
5. **Open a Pull Request**

### Coding Standards
- Follow Java naming conventions
- Use meaningful variable names
- Add comments for complex logic
- Keep methods small and focused
- Use Lombok annotations for boilerplate code

## License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

## Support

For support, issues, or questions:

- **Create an Issue**: Use the GitHub Issues page
- **Email**: [Your Email]
- **Documentation**: Check the README and inline code comments
- **API Docs**: Access Swagger UI at `/swagger-ui.html`

## Acknowledgments

- Spring Boot team for the excellent framework
- Bootstrap team for the responsive CSS framework
- Lombok for reducing boilerplate code
- SpringDoc for OpenAPI/Swagger support

## Version History

### v1.0.0 (Current)
- Initial release
- Core CRUD functionality (Create, Read)
- Dashboard with customer form and quick view
- View Customers tab with detailed information
- Search functionality by ID and Name
- Responsive Bootstrap design
- Modal for viewing full customer details

---

**Last Updated**: January 5, 2026  
**Maintained By**: Aravinda Amarasingha 
**Status**: Active
