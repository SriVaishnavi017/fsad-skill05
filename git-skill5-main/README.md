# Spring Autowiring Demo

## 📋 Overview
Demonstrates Spring Autowiring using the `@Autowired` annotation with **user input functionality**. The application accepts student and course details at runtime using Scanner.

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
Marks the class as a Spring-managed bean. Spring automatically creates an instance.

### 2. **@Autowired Annotation**
Tells Spring to inject the dependency automatically. No need to manually create objects.

### 3. **Component Scanning**
The XML configuration tells Spring to scan the `com.klu` package and find all classes with `@Component`.

### 4. **Dependency Injection Flow**
1. Spring scans com.klu package
2. Finds Course with @Component → creates Course bean
3. Finds Student with @Component → creates Student bean
4. Sees @Autowired in Student → injects Course bean
5. Application gets fully configured Student object

