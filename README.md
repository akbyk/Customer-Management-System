# Customer Management System

A comprehensive Java-based Customer Management System built with Gradle, featuring a console interface for managing customer data with SQLite database support.

## 🏗️ Architecture

- **Language**: Java 11+
- **Build Tool**: Gradle
- **Database**: SQLite (file-based database)
- **Pattern**: DAO (Data Access Object) pattern with Service layer
- **Logging**: Dual logging (database + file)

## 📦 Project Structure

```
src/main/java/
├── app/
│   └── MainApp.java                 # Main application with console interface
├── dao/
│   ├── CustomerDAO.java            # DAO interface
│   └── CustomerDAOImpl.java        # DAO implementation
├── exception/
│   └── InvalidBalanceException.java # Custom exception for balance validation
├── model/
│   └── Customer.java               # Customer entity model
├── service/
│   └── CustomerService.java        # Business logic service layer
└── util/
    ├── DatabaseConnection.java     # Database connection utility
    └── LoggerUtil.java            # Logging utility
```

## 🗄️ Database Schema

### Customers Table
```sql
CREATE TABLE customers (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    customer_code TEXT UNIQUE NOT NULL,
    name TEXT NOT NULL,
    email TEXT UNIQUE NOT NULL,
    phone TEXT,
    balance REAL DEFAULT 0,
    vip BOOLEAN DEFAULT 0,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
```

### Logs Table
```sql
CREATE TABLE logs (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    action TEXT NOT NULL,
    details TEXT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
```

## 🚀 Getting Started

### Prerequisites
- Java 11 or higher
- Gradle 7.0 or higher

### Building the Project

1. **Clone or download the project**
2. **Navigate to the project directory**
   ```bash
   cd customer-management-system
   ```

3. **Build the project**
   ```bash
   gradle build
   ```

4. **Run the application**
   ```bash
   gradle run
   ```

   Or run the JAR file:
   ```bash
   java -jar build/libs/customer-management-system-1.0.0.jar
   ```

## 🎯 Features

### Core Functionality
- ✅ **Add Customer**: Auto-generates customer codes (CUS-2025-0001 format)
- ✅ **View All Customers**: Displays formatted customer list
- ✅ **Search Customer**: Search by name, email, or customer code
- ✅ **Update Customer**: Update email, phone, or balance
- ✅ **Delete Customer**: Delete by ID or customer code
- ✅ **Export to CSV**: Export all customers to customers.csv
- ✅ **Reports**: Customer statistics and top VIP customers

### Business Rules
- ✅ **Balance Validation**: Prevents negative balances
- ✅ **Email Uniqueness**: No duplicate email addresses
- ✅ **VIP Status**: Auto-assigns VIP status for balances > $50,000
- ✅ **Customer Code Generation**: Unique codes in CUS-YYYY-NNNN format

### Security & Best Practices
- ✅ **Prepared Statements**: Protection against SQL injection
- ✅ **Exception Handling**: Custom exceptions with proper error messages
- ✅ **Dual Logging**: Database and file logging (app.log)
- ✅ **Input Validation**: Comprehensive input validation
- ✅ **Clean Architecture**: Separation of concerns with DAO and Service layers

## 📋 Console Menu

```
========================================
   Customer Management System
========================================
1. Add Customer
2. View All Customers
3. Search Customer
4. Update Customer
5. Delete Customer
6. Export to CSV
7. Reports
0. Exit
========================================
```

## 🔧 Configuration

### Database Configuration
The application uses SQLite file-based database by default. The database file `customers.db` will be created automatically in the project root directory when you first run the application.

### Logging Configuration
- **File Logging**: All logs are written to `app.log`
- **Database Logging**: All logs are stored in the `logs` table
- **Log Levels**: INFO, WARNING, ERROR

## 📊 Sample Data

The system automatically creates sample data when first run. Customer codes are generated in the format:
- CUS-2025-0001
- CUS-2025-0002
- etc.

## 🧪 Testing

Run tests with:
```bash
gradle test
```

## 📁 Generated Files

When running the application, the following files are created:
- `customers.db` - SQLite database file
- `app.log` - Application log file
- `customers.csv` - Exported customer data (when using export feature)

## 🛠️ Development

### Adding New Features
1. Follow the existing package structure
2. Implement DAO interface first, then implementation
3. Add business logic to Service layer
4. Update MainApp for new menu options
5. Add proper logging and exception handling

### Code Style
- Use meaningful variable and method names
- Add comprehensive JavaDoc comments
- Follow Java naming conventions
- Include proper exception handling
- Write clean, readable code

## 📝 License

This project is created for educational purposes as part of a Customer Management System demonstration.

## 🤝 Contributing

This is a demonstration project. For production use, consider:
- Adding unit tests
- Implementing proper configuration management
- Adding input sanitization
- Implementing user authentication
- Adding data validation frameworks
- Implementing proper error handling strategies
