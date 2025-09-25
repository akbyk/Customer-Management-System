# Customer Management System - Project Structure

## 📁 Complete Project Structure

```
CRUD Gradle/
├── build.gradle                          # Gradle build configuration
├── settings.gradle                       # Gradle settings
├── gradle.properties                     # Gradle properties
├── README.md                            # Project documentation
├── PROJECT_STRUCTURE.md                 # This file
├── setup.bat                           # Setup script for Windows
├── compile-and-run.bat                 # Compilation and run script
├── run.bat                             # Alternative run script
├── MANIFEST.MF                         # JAR manifest file
├── gradlew.bat                         # Gradle wrapper for Windows
└── src/
    └── main/
        └── java/
            ├── app/
            │   └── MainApp.java         # Main application with console interface
            ├── dao/
            │   ├── CustomerDAO.java     # DAO interface
            │   └── CustomerDAOImpl.java # DAO implementation
            ├── exception/
            │   └── InvalidBalanceException.java # Custom exception
            ├── model/
            │   └── Customer.java        # Customer entity model
            ├── service/
            │   └── CustomerService.java # Business logic service layer
            └── util/
                ├── DatabaseConnection.java # Database connection utility
                └── LoggerUtil.java      # Logging utility
```

## 🚀 Quick Start Guide

### Option 1: Using Gradle (Recommended)
```bash
# Build the project
gradle build

# Run the application
gradle run
```

### Option 2: Using Batch Scripts (Windows)
```bash
# 1. First, run setup to download dependencies
setup.bat

# 2. Then compile and run the application
compile-and-run.bat
```

### Option 3: Manual Compilation
```bash
# 1. Download required JAR files to lib/ directory:
#    - sqlite-jdbc-3.44.1.0.jar
#    - slf4j-api-2.0.9.jar
#    - logback-classic-1.4.14.jar
#    - mysql-connector-java-8.0.33.jar (optional)

# 2. Compile Java files
javac -cp "lib/*" -d build/classes src/main/java/model/*.java src/main/java/dao/*.java src/main/java/service/*.java src/main/java/util/*.java src/main/java/exception/*.java src/main/java/app/*.java

# 3. Run the application
java -cp "build/classes;lib/*" app.MainApp
```

## 📋 Features Implemented

### ✅ Core Features
- [x] **Add Customer** - Auto-generates customer codes (CUS-2025-0001 format)
- [x] **View All Customers** - Displays formatted customer list
- [x] **Search Customer** - Search by name, email, or customer code
- [x] **Update Customer** - Update email, phone, or balance
- [x] **Delete Customer** - Delete by ID or customer code
- [x] **Export to CSV** - Export all customers to customers.csv
- [x] **Reports** - Customer statistics and top VIP customers

### ✅ Business Rules
- [x] **Balance Validation** - Prevents negative balances
- [x] **Email Uniqueness** - No duplicate email addresses
- [x] **VIP Status** - Auto-assigns VIP status for balances > $50,000
- [x] **Customer Code Generation** - Unique codes in CUS-YYYY-NNNN format

### ✅ Security & Best Practices
- [x] **Prepared Statements** - Protection against SQL injection
- [x] **Exception Handling** - Custom exceptions with proper error messages
- [x] **Dual Logging** - Database and file logging (app.log)
- [x] **Input Validation** - Comprehensive input validation
- [x] **Clean Architecture** - Separation of concerns with DAO and Service layers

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

## 📊 Generated Files

When running the application, the following files are created:
- `customers.db` - SQLite database file
- `app.log` - Application log file
- `customers.csv` - Exported customer data (when using export feature)

## 🔧 Configuration

### Database Configuration
The application uses SQLite by default. To switch to MySQL:

1. Update `DatabaseConnection.java`:
   ```java
   DatabaseConnection.setUseMySQL(true);
   ```

2. Ensure MySQL is running and create the database:
   ```sql
   CREATE DATABASE customer_management;
   ```

### Logging Configuration
- **File Logging**: All logs are written to `app.log`
- **Database Logging**: All logs are stored in the `logs` table
- **Log Levels**: INFO, WARNING, ERROR

## 🎯 Console Menu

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

## 🧪 Testing

The application includes comprehensive error handling and validation. Test scenarios:

1. **Add Customer with Valid Data**
2. **Add Customer with Negative Balance** (should fail)
3. **Add Customer with Duplicate Email** (should fail)
4. **Search for Non-existent Customer**
5. **Update Customer with Invalid Data**
6. **Delete Non-existent Customer**
7. **Export to CSV with No Data**

## 📝 Sample Usage

1. **Start the application**
2. **Add a customer** with name "John Doe", email "john@example.com", balance $75000
3. **View all customers** to see the VIP status
4. **Search for "John"** to find the customer
5. **Update the customer** to change balance to $30000
6. **Export to CSV** to save all data
7. **View reports** to see statistics

## 🛠️ Development Notes

- **Java Version**: 15+ (for text blocks and switch expressions)
- **Database**: SQLite (file-based) with optional MySQL support
- **Architecture**: DAO pattern with Service layer
- **Logging**: Dual logging (database + file)
- **Exception Handling**: Custom exceptions with proper error messages
- **Input Validation**: Comprehensive validation at service layer
- **Security**: Prepared statements to prevent SQL injection

## 🚨 Troubleshooting

### Common Issues:

1. **"Gradle not found"** - Use the batch scripts instead
2. **"JAR files not found"** - Run setup.bat first
3. **"Database connection failed"** - Check if SQLite JAR is in lib/ directory
4. **"Compilation errors"** - Ensure Java 15+ is installed

### Solutions:

1. Use `setup.bat` to download dependencies
2. Use `compile-and-run.bat` to run the application
3. Check that all JAR files are in the `lib/` directory
4. Ensure Java 15+ is installed and in PATH
