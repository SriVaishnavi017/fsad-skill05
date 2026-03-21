# Spring Autowiring Demo

## 📋 Overview
Shows how Spring Autowiring works using the @Autowired annotation along with user input handling. The application dynamically takes student and course details at runtime through the Scanner class, instead of hardcoding values.

## 🎯 Concepts Covered
- ✅ @Component annotation
- ✅ @Autowired annotation
- ✅ Component scanning
- ✅ Dependency Injection
- ✅ XML + Annotation mixed configuration
- ✅ User input handling with Scanner
- ✅ Getters and Setters
- ✅ Constructor overloading

## 🛠️ Technologies
- Java 21
- Spring Boot 3.5.11
- Spring Context 6.x
- Maven
- Scanner (User Input)

## 🚀 How to Run
```bash
# Navigate to project
cd Spring-Autowiring

# Run application
mvn spring-boot:run
```

## 📊 Sample Output

### User Input:
```
========== Spring Autowiring Demo ==========
Enter Student Details:
==========================================

Enter Student ID: 25
Enter Student Name: John Doe
Enter Gender: Male

Enter Course Details:
Enter Course ID: 101
Enter Course Name: Advanced Spring
Enter Date of Completion (DD-MMM-YYYY): 15-Mar-2026
```

### Application Output:
```
=== Student Information ===
Student ID   : 25
Student Name : John Doe
Gender       : Male
Course Details: Course [id=101, course=Advanced Spring, dateOfCompletion=15-Mar-2026]
===========================
```

## 📂 Project Structure
```
com.klu
├── Course.java (Bean with @Component)
├── Student.java (Bean with @Component & @Autowired)
└── SpringAutowiringApplication.java

src/main/resources
└── applicationContext.xml (Component scanning enabled)
```

## 🎓 Key Concepts

### 1. **@Component Annotation**
Marks a class as a Spring-managed bean so that it is automatically detected during component scanning. When Spring finds this annotation, it creates and manages an instance of the class in the IoC container. This removes the need for manual object creation and enables better lifecycle management.

### 2. **@Autowired Annotation**
Indicates that a dependency should be automatically injected by Spring. It performs dependency injection by type, meaning Spring looks for a matching bean in the container and injects it. It can be used on fields, constructors, or setter methods, reducing boilerplate code and improving maintainability.

### 3. **Component Scanning**
This is the process where Spring scans specified packages (like com.klu) to detect classes annotated with @Component (and related annotations like @Service, @Repository, @Controller). The configuration (XML or Java-based) tells Spring where to scan, and all detected classes are automatically registered as beans in the application context.

###4. **Dependency Injection Flow**
Spring scans the com.klu package
Detects Course class annotated with @Component → creates a Course bean
Detects Student class annotated with @Component → creates a Student bean
Encounters @Autowired inside Student → injects the Course bean into Student
The application context provides a fully initialized Student object with its dependency (Course) injected

