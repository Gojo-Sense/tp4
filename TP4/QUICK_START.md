# Quick Start Guide

## Machine and Room Management System v2.0

Get up and running in 5 minutes!

---

## Prerequisites

Before you begin, ensure you have:
- ✅ Java JDK 17 or higher installed
- ✅ Maven 3.6+ installed
- ✅ MySQL Server 8.0+ running
- ✅ A MySQL database named `base` created

---

## Step 1: Database Setup

### Create Database
```sql
CREATE DATABASE base;
USE base;
```

### Configure Database Credentials

Edit `src/main/resources/hibernate.cfg.xml`:

```xml
<property name="hibernate.connection.username">root</property>
<property name="hibernate.connection.password">YOUR_PASSWORD_HERE</property>
```

Replace `YOUR_PASSWORD_HERE` with your MySQL root password.

---

## Step 2: Build the Project

Open terminal in the project directory and run:

```bash
# Clean and compile
mvn clean compile

# Run tests
mvn test

# Package the application
mvn package
```

---

## Step 3: Run the Application

### Option 1: Using Maven
```bash
mvn exec:java -Dexec.mainClass="test.Test"
```

### Option 2: Using Java directly
```bash
java -cp target/classes:target/dependency/* test.Test
```

---

## Step 4: Verify Everything Works

You should see output like:
```
=== Starting Application Test ===

Creating rooms...
Rooms created: true

Total rooms in database: 3

Creating machines...
Machines created successfully

=== Rooms and Their Machines ===
Room Code: A101 (ID: 1)
    -> Machine: LAPTOP-HP-2024 | Purchase Date: ...
...
```

---

## Common Commands

### Run Unit Tests
```bash
# All tests
mvn test

# Specific test
mvn test -Dtest=MachineServiceTest

# With detailed output
mvn test -X
```

### Clean Build
```bash
mvn clean
```

### Generate JAR
```bash
mvn package
```

### Check Dependencies
```bash
mvn dependency:tree
```

---

## Troubleshooting

### Issue: "Command not found: mvn"
**Solution**: Install Maven or use your IDE's built-in Maven

### Issue: "Access denied for user 'root'@'localhost'"
**Solution**: Check your MySQL credentials in `hibernate.cfg.xml`

### Issue: "Unknown database 'base'"
**Solution**: Create the database:
```sql
CREATE DATABASE base;
```

### Issue: "Port 3306 is not available"
**Solution**: Make sure MySQL server is running:
```bash
# Mac
mysql.server start

# Windows
net start MySQL80

# Linux
sudo systemctl start mysql
```

---

## Next Steps

1. ✅ Explore the code in `src/main/java`
2. ✅ Review the test cases in `src/test/java`
3. ✅ Read the full documentation in `README.md`
4. ✅ Modify entities and add your own features
5. ✅ Check the refactoring summary in `REFACTORING_SUMMARY.md`

---

## Project Structure Quick Reference

```
TP4-main/
├── src/main/java/
│   ├── entities/        → Machine.java, Salle.java
│   ├── services/        → MachineService.java, SalleService.java
│   ├── DAO/            → IDAO.java
│   ├── util/           → HibernateUtil.java
│   └── test/           → Test.java (main)
├── src/test/java/
│   └── services/       → Unit tests
└── src/main/resources/
    └── hibernate.cfg.xml → Database configuration
```

---

## Example Usage

### Create a Room
```java
SalleService service = new SalleService();
Salle room = new Salle("LAB-101");
service.create(room);
```

### Create a Machine
```java
MachineService machineService = new MachineService();
Machine machine = new Machine("COMPUTER-001", new Date(), room);
machineService.create(machine);
```

### Query Machines
```java
// Find all machines
List<Machine> all = machineService.findAll();

// Find by date range
Date start = new Date(2023, 1, 1);
Date end = new Date();
List<Machine> inRange = machineService.findBetweenDate(start, end);

// Find by room
List<Machine> inRoom = machineService.findBySalle(roomId);
```

---

## Support

For detailed information, see:
- 📖 **README.md** - Complete documentation
- 📋 **REFACTORING_SUMMARY.md** - All changes made
- 🧪 Test files - Usage examples

---

**Happy Coding!** 🚀

---

*Author: Mohamed Fatih | Version: 2.0.0*
