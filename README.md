# ☑️ Java To-Do App

A simple command-line To-Do application built with Java 17 and Maven.

## 📦 Project Structure

```
java-todo-app/
├── src/
│   ├── main/java/com/todoapp/
│   │   ├── Main.java          # CLI entry point
│   │   ├── Todo.java          # Todo model
│   │   └── TodoManager.java   # Business logic
│   └── test/java/com/todoapp/
│       └── TodoManagerTest.java  # Unit tests
├── pom.xml
└── README.md
```

## ✅ Features

- Add new to-do items
- List all, pending, or completed todos
- Mark todos as complete
- Delete todos
- Unit tested with JUnit 5

## 🚀 Getting Started

### Prerequisites
- Java 17+
- Maven 3.8+

### Build & Run

```bash
# Clone the repo
git clone https://github.com/YOUR_USERNAME/java-todo-app.git
cd java-todo-app

# Compile and run tests
mvn clean test

# Package into a JAR
mvn clean package

# Run the app
java -jar target/todo-app.jar
```

## 🧪 Running Tests

```bash
mvn test
```

## 📝 Usage

```
╔══════════════════════════╗
║      Java To-Do App      ║
╚══════════════════════════╝

--- Menu ---
1. List all todos
2. Add a todo
3. Mark todo as complete
4. Delete a todo
5. Exit
Choose an option:
```

## 🛠️ Built With

- Java 17
- Maven
- JUnit 5
