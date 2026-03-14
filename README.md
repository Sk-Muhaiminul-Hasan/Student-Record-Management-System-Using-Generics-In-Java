# Lab Report: Student Record Management System

**Course:** Object Oriented Concepts (OOC) Lab  
**Lab No:** 12  
**Report By:** Shaikh Muhaiminul Hasan  
**ID:** 2330042113  
**Lab Group:** A  

## 1. Introduction
This project was developed for OOC Lab 12 to demonstrate the practical application of advanced Java concepts. The system is a Student Record Management application designed to store, organize, and manipulate student data efficiently. The implementation focuses on three core Java features: Generics, the Collections Framework, and Stream API, ensuring the system is type-safe, modular, and scalable.

## 2. System Architecture
The project follows a clean, decoupled architecture:

- **Student Class:** A data model representing a student entity with attributes: id, name, gpa, and gender.
- **Collection<T>:** A reusable, generic wrapper class. By using Java Generics, this class provides a type-safe environment for storing any object type within an internal ArrayList.
- **Main Class:** The entry point of the application that integrates the data store with business logic such as sorting, searching, and mapping.

## 3. Key Implementation Details

### Data Storage & Generics
The Collection<T> class utilizes the <T> placeholder to ensure compile-time type safety. This architectural choice prevents ClassCastException and allows the data structure to be reused for different data types (e.g., Faculty or Staff) without code duplication.

### Sorting with Custom Comparators
The system implements a custom Comparator to sort students based on their Grade Point Average (GPA).

- **Logic:** The Double.compare(s1.getGpa(), s2.getGpa()) method is used for stable sorting.
- **Flexibility:** The system is currently configured for ascending order, but can be easily toggled to descending order by swapping the comparison parameters.

### Efficient Searching via Stream API
The search functionality utilizes the Java Stream API for a functional approach to data retrieval:

- **.filter():** Narrows down the collection based on the student's name.
- **.findFirst():** A short-circuiting operation that improves performance by stopping the search as soon as a match is found.
- **Null-Safety:** The implementation uses .orElse(null) to handle cases where the target student does not exist, preventing runtime crashes.

### Data Grouping (Categorization)
To satisfy the requirement of grouping students by gender, the Map API is used. The Collectors.groupingBy method transforms the flat list into a Map<String, List<Student>>, allowing for efficient categorization and reporting of data.

## 4. How to Run
Ensure you have JDK 8 or higher installed.

Compile the files:

```bash
javac org/example/*.java
```

Run the Main class:

```bash
java org.example.Main
```

## 5. Conclusion
This lab exercise successfully demonstrates how Generics and Streams simplify complex data manipulation tasks in Java. By separating the storage logic from the data model, the system remains maintainable and adheres to the principles of Object-Oriented Programming.