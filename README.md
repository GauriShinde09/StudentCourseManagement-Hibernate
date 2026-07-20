# 🎓 Student Course Management System (Hibernate 6)

A Java-based **Student Course Management System** developed using **Hibernate ORM 6**, **MySQL**, and **Maven**. This project demonstrates CRUD operations, HQL, and entity relationships using **One-to-Many** and **Many-to-One** mapping.

---

## 🚀 Features

- ➕ Add Course
- 📋 View All Courses
- 👨‍🎓 Add Student
- 📄 View All Students
- 🔍 Search Student by ID
- ✏️ Update Student Details
- ❌ Delete Student
- 🗃️ HQL Queries for Data Retrieval
- ⚠️ Custom Exception Handling

---

## 🛠️ Tech Stack

- Java 17
- Hibernate ORM 6
- MySQL
- Maven
- Eclipse IDE
- Git & GitHub

---

## 📚 Hibernate Concepts Covered

- Entity Mapping
- `@Entity`
- `@Table`
- `@Id`
- `@GeneratedValue`
- `@Column`
- `@OneToMany`
- `@ManyToOne`
- `@JoinColumn`
- HQL (Hibernate Query Language)
- Session & Transaction Management
- CRUD Operations
- Custom Exceptions

---

## 📂 Project Structure

```
StudentCourseManagement
│
├── src/main/java
│   ├── com.dao
│   ├── com.entity
│   ├── com.exception
│   ├── com.main
│   └── com.util
│
├── src/main/resources
│   └── hibernate.cfg.xml
│
└── pom.xml
```

---

## 🗄️ Database Schema

### Course

| Column | Type |
|---------|------|
| courseId | INT (PK) |
| coursename | VARCHAR |
| duration | INT |
| fees | INT |

### Student

| Column | Type |
|---------|------|
| studentId | INT (PK) |
| studentName | VARCHAR |
| email | VARCHAR |
| phone | BIGINT |
| courseId | INT (FK) |

---

## 🔗 Entity Relationship

```
Course (1)
     │
     │ One-To-Many
     │
     ▼
Student (Many)
```

- One Course can have multiple Students.
- One Student belongs to one Course.

---

## 💻 HQL Used

### View All Courses

```java
session.createQuery("FROM Course", Course.class).getResultList();
```

### Search Course

```java
session.createQuery("FROM Course WHERE courseId=:id", Course.class)
       .setParameter("id", courseId)
       .uniqueResult();
```

### View All Students

```java
session.createQuery("FROM Student", Student.class).getResultList();
```

### Search Student

```java
session.createQuery("FROM Student WHERE studentId=:id", Student.class)
       .setParameter("id", studentId)
       .uniqueResult();
```

---

## ▶️ How to Run

1. Clone the repository

```bash
git clone https://github.com/GauriShinde09/StudentCourseManagement-Hibernate.git
```

2. Open the project in Eclipse.

3. Create a MySQL database.

```sql
CREATE DATABASE studentcourse;
```

4. Update database credentials in `hibernate.cfg.xml`.

5. Run `StudentCourseApp.java`.

---

## 📸 Console Menu

```
===== Student Course Management System =====

1. Add Course
2. View Courses
3. Add Student
4. View Students
5. Search Student
6. Update Student
7. Delete Student
8. Exit
```

---

## 🎯 Learning Outcomes

- Hibernate ORM 6
- HQL (Hibernate Query Language)
- Entity Relationships
- CRUD Operations
- Maven Project Structure
- Session & Transaction Handling
- Exception Handling
- Git & GitHub

---

## 👩‍💻 Author

**Gauri Shinde**

- GitHub: https://github.com/GauriShinde09

---

⭐ If you found this project useful, don't forget to star the repository!
