# Machine and Room Management System

A comprehensive Java application for managing machines and rooms using Hibernate ORM and MySQL database.

## Author
**Mohamed Fatih**  
Version: 2.0

## Project Overview

This application provides a complete CRUD (Create, Read, Update, Delete) system for managing:
- **Rooms (Salle)**: Physical locations where machines are stored
- **Machines**: Equipment assigned to specific rooms with purchase date tracking

## Technology Stack

- **Java**: 17
- **Build Tool**: Maven
- **ORM Framework**: Hibernate 5.6.9.Final
- **Database**: MySQL 8.0
- **Testing Framework**: JUnit 4.13.2
- **Persistence API**: JPA 2.2

## Project Structure

```
TP4-main/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   ├── DAO/
│   │   │   │   └── IDAO.java              # Generic DAO interface
│   │   │   ├── entities/
│   │   │   │   ├── Machine.java           # Machine entity
│   │   │   │   └── Salle.java             # Room entity
│   │   │   ├── services/
│   │   │   │   ├── MachineService.java    # Machine business logic
│   │   │   │   └── SalleService.java      # Room business logic
│   │   │   ├── test/
│   │   │   │   └── Test.java              # Main application test
│   │   │   └── util/
│   │   │       └── HibernateUtil.java     # Hibernate configuration
│   │   └── resources/
│   │       └── hibernate.cfg.xml          # Hibernate settings
│   └── test/
│       └── java/services/
│           ├── MachineServiceTest.java    # Machine unit tests
│           └── SalleServiceTest.java      # Room unit tests
└── pom.xml                                 # Maven dependencies
```

## Features

### Core Functionality
- ✅ Complete CRUD operations for Rooms and Machines
- ✅ One-to-Many relationship between Rooms and Machines
- ✅ Advanced query capabilities (date range, room assignment)
- ✅ Transaction management with automatic rollback
- ✅ Comprehensive logging system
- ✅ Entity validation and constraints
- ✅ Connection pooling

### Advanced Queries
- Find machines by purchase date range
- Search rooms by code
- Retrieve rooms containing machines
- Count machines per room
- Entity existence checks

## Database Configuration

Update the database credentials in `src/main/resources/hibernate.cfg.xml`:

```xml
<property name="hibernate.connection.url">
    jdbc:mysql://localhost:3306/base?useSSL=false&amp;serverTimezone=UTC
</property>
<property name="hibernate.connection.username">root</property>
<property name="hibernate.connection.password">your_password</property>
```

## Building the Project

### Prerequisites
- Java JDK 17 or higher
- Maven 3.6+
- MySQL Server 8.0+

### Compile
```bash
mvn clean compile
```

### Run Tests
```bash
mvn test
```

### Package
```bash
mvn package
```

## Running the Application

### Execute Main Test Class
```bash
mvn exec:java -Dexec.mainClass="test.Test"
```

Or run directly after compilation:
```bash
java -cp target/classes:target/dependency/* test.Test
```

## API Usage Examples

### Creating a Room
```java
SalleService roomService = new SalleService();
Salle room = new Salle("A101");
boolean created = roomService.create(room);
```

### Creating a Machine
```java
MachineService machineService = new MachineService();
Machine machine = new Machine("LAPTOP-2024", new Date(), room);
machineService.create(machine);
```

### Finding Machines by Date Range
```java
Date startDate = new Date(2023, 1, 1);
Date endDate = new Date();
List<Machine> machines = machineService.findBetweenDate(startDate, endDate);
```

### Search Room by Code
```java
Salle room = roomService.findByCode("A101");
```

## Entity Relationships

```
Salle (Room)
    ├── id: int (Primary Key)
    ├── code: String (Unique)
    └── machines: List<Machine> (One-to-Many)
        
Machine
    ├── id: int (Primary Key)
    ├── ref: String
    ├── dateAchat: Date
    └── salle: Salle (Many-to-One)
```

## Testing

The project includes comprehensive unit tests:

### MachineServiceTest
- testMachineCreation
- testFindMachineById
- testUpdateMachine
- testDeleteMachine
- testFindAllMachines
- testFindMachinesBetweenDates
- testFindMachinesByRoom
- testMachineCount
- testMachineExists

### SalleServiceTest
- testRoomCreation
- testFindRoomById
- testUpdateRoom
- testDeleteRoom
- testFindAllRooms
- testFindRoomByCode
- testRoomWithMachines
- testCountMachinesInRoom
- testRoomCount
- testRoomExists
- testAddMachineToRoom

Run all tests:
```bash
mvn clean test
```

## Design Patterns Used

1. **DAO Pattern**: Generic data access interface
2. **Service Layer Pattern**: Business logic separation
3. **Singleton Pattern**: HibernateUtil SessionFactory
4. **Template Method Pattern**: Transaction management helper methods
5. **Builder Pattern**: Entity construction

## Performance Optimizations

- Connection pooling (max 10 connections)
- Lazy loading for relationships
- Named queries for frequently used operations
- Prepared statement caching
- Second-level cache disabled for accuracy

## Error Handling

The application implements robust error handling:
- Automatic transaction rollback on errors
- Comprehensive logging using Java Logger
- Graceful session cleanup in finally blocks
- Null safety checks

## Best Practices Implemented

✅ Proper resource management  
✅ Transaction boundaries  
✅ Logging at appropriate levels  
✅ Comprehensive JavaDoc documentation  
✅ Unit test coverage  
✅ Separation of concerns  
✅ DRY principle (Don't Repeat Yourself)  
✅ SOLID principles  

## Future Enhancements

- [ ] REST API layer
- [ ] Spring Boot integration
- [ ] Advanced search with criteria API
- [ ] Pagination support
- [ ] Audit trail functionality
- [ ] Export to CSV/Excel
- [ ] Web-based UI

## Troubleshooting

### Common Issues

**Issue**: SessionFactory creation failed  
**Solution**: Check database connection settings and ensure MySQL server is running

**Issue**: Table not found  
**Solution**: Ensure `hibernate.hbm2ddl.auto` is set to `update` or `create`

**Issue**: Connection timeout  
**Solution**: Verify MySQL credentials and network connectivity

## License

This project is developed for educational purposes.

## Contact

For questions or support, contact: Mohamed Fatih

---
**Last Updated**: October 2025
