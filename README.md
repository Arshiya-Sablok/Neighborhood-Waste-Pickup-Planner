# 🗑️ Neighborhood Waste Pickup Planner

A Java-based application designed to manage and organize waste collection activities in a neighborhood. The system helps register households, schedule waste pickup requests, manage vehicles, and track collection status efficiently.

## 📌 Project Overview

The Neighborhood Waste Pickup Planner is a console-based Java application that simplifies neighborhood waste management. It allows users to register households, create waste pickup requests, assign vehicles to different zones, and generate zone-wise reports.

The project uses Object-Oriented Programming concepts, Java Collections, Stream API, and JDBC with SQLite for data storage.

## ✨ Features

- **Household Registration:** Register households with unique IDs, owner names, and zones.
- **Pickup Requests:** Create waste collection requests for registered households.
- **View Requests:** Display all pickup requests.
- **Pending Requests:** View requests that are not yet completed.
- **Complete Pickup:** Mark pickup requests as completed.
- **Vehicle Assignment:** Assign trucks to specific zones.
- **Vehicle Management:** View vehicle details and capacity.
- **Zone-wise Reports:** Generate reports showing pending pickup requests in each zone.
- **Database Connectivity:** Store household and pickup request information using SQLite.

## 🛠️ Technologies Used

- Java
- Object-Oriented Programming (OOP)
- Java Collections Framework
- HashMap
- ArrayList
- Queue (LinkedList)
- Comparator
- Stream API
- JDBC
- SQLite
- Eclipse IDE

## 📂 Project Structure

```text
NeighborhoodWastePickupPlanner/
│
├── src/
│   └── NeighborhoodWastePickupPlanner/
│       ├── Main.java
│       ├── Database.java
│       ├── Household.java
│       ├── PickupRequest.java
│       ├── Vehicle.java
│       └── Truck.java
│
├── .classpath
├── .project
└── README.md
```

## ⚙️ Requirements

- Java JDK 21 or above
- Eclipse IDE or any Java IDE
- SQLite JDBC Driver

## 🚀 How to Run

1. Clone or download this repository.
2. Open Eclipse IDE.
3. Select **File → Import → Existing Projects into Workspace**.
4. Select the downloaded project folder.
5. Add the SQLite JDBC JAR to the project's Build Path.
6. Open `Main.java`.
7. Run the program as a Java Application.

## 🗄️ Database

The project uses SQLite for database management.

The database stores:
- Household details
- Waste pickup requests
- Pickup request status

The database connection and table creation are handled through `Database.java`.

## 🎯 Java Concepts Demonstrated

| Concept | Implementation |
|---|---|
| Classes and Objects | Household, Vehicle, Truck, PickupRequest |
| Encapsulation | Private data members and getter/setter methods |
| Inheritance | Truck extends Vehicle |
| HashMap | Storing households and vehicles |
| ArrayList | Managing pickup requests |
| Queue | Processing requests in FIFO order |
| Comparator | Sorting zone-wise reports |
| Stream API | Grouping and counting pending requests |
| JDBC | Connecting Java with SQLite |
| Exception Handling | Handling database errors |

## 👩‍💻 Author

**Arshiya Sablok**

BE Computer Science Engineering (AI & ML)

Chitkara University

---

⭐ If you find this project interesting, feel free to explore the code!
