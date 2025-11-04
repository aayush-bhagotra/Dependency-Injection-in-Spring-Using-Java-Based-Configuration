# 💉 Dependency Injection in Spring Using Java-Based Configuration

## 🎯 Objective
To demonstrate how to perform **Dependency Injection (DI)** in a Spring Core application using **Java-based configuration** instead of XML.

## 🧩 Concepts Covered
- Spring Core and Inversion of Control (IoC)
- Java-based configuration using `@Configuration` and `@Bean`
- Automatic wiring of dependencies via `AnnotationConfigApplicationContext`

## ⚙️ Project Structure
```
SpringDIJavaConfig/
├── src/main/java/com/example/springdi/
│   ├── Course.java
│   ├── Student.java
│   ├── AppConfig.java
│   └── MainApp.java
└── pom.xml
```

## 🚀 How It Works
1. `Course` – A simple dependency class representing a course.
2. `Student` – A dependent class that receives a `Course` object via constructor injection.
3. `AppConfig` – Annotated with `@Configuration`, defines beans using `@Bean` methods.
4. `MainApp` – Initializes Spring context, retrieves the `Student` bean, and displays info.

## 🧠 Output Example
```
Student Name: Aayush
Course Name: Java Programming
```

## 🛠️ Run Instructions
1. Open project in **ByteXL** or **Eclipse/IntelliJ**.
2. Run Maven build:
   ```bash
   mvn clean install
   mvn exec:java -Dexec.mainClass="com.example.springdi.MainApp"
   ```
3. Observe Spring DI in action.

## 📘 Dependencies
- Spring Context 6.1.2
- JDK 17+
- Maven 3.8+

---
This example highlights **Java-based Spring configuration**—no XML required 🎉
