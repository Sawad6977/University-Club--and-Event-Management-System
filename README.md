# Smart University Event & Club Management System
## Complete Java Project with JDBC

---

## PROJECT STRUCTURE

```
university_event_system/
├── src/
│   ├── Main.java                          ← Entry point
│   ├── model/
│   │   ├── User.java                      ← Abstract class (Abstraction, Encapsulation)
│   │   ├── Student.java                   ← extends User (Inheritance, Polymorphism)
│   │   ├── Admin.java                     ← extends User (Inheritance, Polymorphism)
│   │   ├── Event.java                     ← Abstract class (Abstraction)
│   │   ├── TechnicalEvent.java            ← extends Event (Polymorphism)
│   │   ├── CulturalEvent.java             ← extends Event (Polymorphism)
│   │   ├── SportsEvent.java               ← extends Event (Polymorphism)
│   │   ├── Club.java                      ← Class & Object, Final, Static
│   │   ├── Registration.java              ← Class & Object
│   │   ├── Loginable.java                 ← Interface
│   │   └── Notifiable.java                ← Interface
│   ├── dao/
│   │   ├── StudentDAO.java                ← JDBC: CRUD for students
│   │   ├── EventDAO.java                  ← JDBC: CRUD for events + Transactions
│   │   ├── RegistrationDAO.java           ← JDBC: CRUD for registrations
│   │   └── ClubDAO.java                   ← JDBC: CRUD for clubs
│   ├── service/
│   │   ├── EventService.java              ← Business logic, ArrayList, HashMap, Overloading
│   │   ├── StudentService.java            ← Business logic, HashMap
│   │   └── ClubService.java               ← Business logic
│   ├── exception/
│   │   ├── UniversitySystemException.java ← Custom base exception
│   │   ├── EventFullException.java        ← Custom exception
│   │   ├── DuplicateRegistrationException.java
│   │   ├── InvalidLoginException.java
│   │   └── BudgetExceededException.java
│   ├── util/
│   │   ├── DatabaseConnection.java        ← JDBC Connection (Singleton)
│   │   ├── FileHandler.java               ← File Handling
│   │   └── InputValidator.java            ← Validation utility
│   └── ui/
│       ├── StudentPanel.java              ← Student console menu
│       └── AdminPanel.java                ← Admin console menu
└── database.sql                           ← MySQL schema + sample data
```

---

## JAVA CONCEPTS COVERAGE

| Concept             | Where Used                                      |
|---------------------|-------------------------------------------------|
| Class & Object      | Student, Event, Club, Registration              |
| Constructor         | All model classes                               |
| Encapsulation       | private fields + getters/setters                |
| Inheritance         | Student/Admin → User; Technical/Cultural/Sports → Event |
| Polymorphism        | showDashboard(), displayEventDetails()          |
| Abstraction         | abstract User, abstract Event                   |
| Interface           | Loginable, Notifiable                           |
| ArrayList           | eventCache, studentCache, notifications         |
| HashMap             | eventMap, studentEmailMap, report grouping      |
| File Handling       | FileHandler (BufferedReader/Writer)             |
| Exception Handling  | 5 custom exceptions + try/catch/finally         |
| Static              | totalStudents, totalEvents, getTotalUsers()     |
| Final               | MAX_BUDGET, MAX_MEMBERS, MAX_LOGIN_ATTEMPTS     |
| this keyword        | All constructors                                |
| super keyword       | Student/Admin/TechnicalEvent/etc constructors   |
| Access Modifiers    | private, protected, public, default - all used  |
| Packages            | model, service, dao, util, exception, ui        |
| Loops & Conditions  | All service + UI classes                        |
| Method Overloading  | registerEvent() - 3 versions in EventService    |
| JDBC                | All DAO classes                                 |

---

## JDBC - STEP BY STEP PROCESS

### What is JDBC?
JDBC (Java Database Connectivity) is a Java API to connect and interact with databases like MySQL.

### 6 Steps of JDBC:

```
Step 1: Load the Driver
        Class.forName("com.mysql.cj.jdbc.Driver");

Step 2: Get Connection
        Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);

Step 3: Create Statement
        PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM students WHERE email=?");

Step 4: Execute Query
        ResultSet rs = pstmt.executeQuery();          // for SELECT
        int rows  = pstmt.executeUpdate();            // for INSERT/UPDATE/DELETE

Step 5: Process ResultSet
        while (rs.next()) {
            String name = rs.getString("name");
            int id      = rs.getInt("user_id");
        }

Step 6: Close Resources
        rs.close();
        pstmt.close();
        conn.close();
        // OR use try-with-resources (auto-closes)
```

### JDBC URL Format:
```
jdbc:mysql://localhost:3306/university_events
             ^hostname  ^port ^database_name
```

### Transaction Example (EventDAO.java):
```java
conn.setAutoCommit(false);   // BEGIN
pstmt.executeUpdate();       // operation
conn.commit();               // COMMIT
// if error:
conn.rollback();             // ROLLBACK
```

---

## HOW TO RUN

### Prerequisites:
1. Java JDK 8 or higher
2. MySQL Server running
3. `mysql-connector-j-X.X.X.jar` (download from https://dev.mysql.com/downloads/connector/j/)

### Step 1: Setup Database
```sql
-- Open MySQL and run:
source database.sql;
```

### Step 2: Update DB Credentials
Open `src/util/DatabaseConnection.java` and change:
```java
private static final String DB_PASSWORD = "your_password_here"; // ← change this
```

### Step 3: Compile (from project root)
```bash
# Windows
javac -cp ".;mysql-connector-j-9.0.0.jar" -d out src/model/*.java src/exception/*.java src/util/*.java src/dao/*.java src/service/*.java src/ui/*.java src/Main.java

# Mac/Linux
javac -cp ".:mysql-connector-j-9.0.0.jar" -d out src/model/*.java src/exception/*.java src/util/*.java src/dao/*.java src/service/*.java src/ui/*.java src/Main.java
```

### Step 4: Run
```bash
# Windows
java -cp ".;out;mysql-connector-j-9.0.0.jar" Main

# Mac/Linux
java -cp ".:out:mysql-connector-j-9.0.0.jar" Main
```

---

## DEFAULT LOGIN

| Role    | Email                    | Password  |
|---------|--------------------------|-----------|
| Admin   | admin@university.edu     | admin123  |
| Student | ravi@university.edu      | pass123   |

---

## QUICK DEMO FLOW

1. Run the program
2. Login as Admin → Add a Club → Add a Technical Event → Approve the Event
3. Logout
4. Register as a new Student
5. Login as Student → View Events → Register for an Event
6. Login as Admin → Generate Report → View Event History

---
