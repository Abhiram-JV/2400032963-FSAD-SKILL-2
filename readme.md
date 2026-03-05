import jakarta.persistence.*;

@Entity
@Table(name="student")
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String name;
    private int age;

    public Student(){}

    public Student(String name, int age){
        this.name=name;
        this.age=age;
    }

    // getters and setters
}
CRUD Example

MainApp.java

Session session = factory.openSession();
Transaction tx = session.beginTransaction();

Student s = new Student("Abhiram",21);
session.save(s);

tx.commit();
session.close();
# Hibernate CRUD Operations

## Objective
To perform Create, Read, Update, and Delete operations using Hibernate ORM framework.

## Technologies
- Java
- Hibernate
- MySQL

## Features
- Insert student record
- Retrieve student details
- Update student information
- Delete student record

## Outcome
Implemented CRUD operations using Hibernate Session API.
