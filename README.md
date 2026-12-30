<div align="center">

# ☕ Java SE 17 — Part 15: Database Connectivity

### Master JDBC: connections, PreparedStatement, ResultSet, stored procedures & transactions and prepare for the OCP 1Z0-829 certification

**Source code for the video course by _ADC with Mounir_**

[![Java](https://img.shields.io/badge/Java-SE%2017-58A6FF?style=for-the-badge&logo=openjdk&logoColor=white)](https://openjdk.org/projects/jdk/17/)
[![YouTube](https://img.shields.io/badge/Watch%20on-YouTube-FF0000?style=for-the-badge&logo=youtube&logoColor=white)](https://tinyurl.com/java17fundamental)

</div>

---

## 📖 About this repository

This repository contains **all the code examples** shown in **Part 15 — Database Connectivity** of the *Java SE 17 Full Course* on the **ADC with Mounir** YouTube channel.

Every folder matches one video. Open the folder, follow along with the video, run the code, break it, fix it — that is the fastest way to really learn Java.

All examples are built around the same **streaming-platform project** as the rest of the course (catalog, player, ratings, recommendations…), so every table has a real job: the movies get their ratings, a search box survives an attack, a like is counted inside the database, and coins travel safely from one wallet to another.

---

## 🎯 Who is this for?

| | Profile | How to use this repo |
|---|---|---|
| 🟢 | **Learners who finished Parts 1 to 14** — comfortable with exceptions and try-with-resources | Follow the folders in order, one video at a time |
| 🔵 | **Developers coming from JavaScript, Python, C# or Kotlin** | Jump to the topics you need — `PreparedStatement`, `ResultSet` and the cursor are the Java way to talk to a database |
| 🟠 | **OCP 1Z0-829 candidates** | Focus on the 🎓 exam traps and practice questions in each video — `execute` vs `executeQuery` vs `executeUpdate`, bind variables, `next()`, `prepareCall` and savepoints are heavily tested |

---

## 🗂️ Course content

| # | Folder | Video topic | What you'll learn | Status |
|:-:|---|---|---|:-:|
| 1 | `Part_15_1_Database_Connectivity` | **Where your app keeps its data** | Tables, rows, primary and compound keys, `SELECT`, `INSERT`, `UPDATE`, `DELETE`, `WHERE` | ✅ |
| 2 | `Part_15_2_Database_Connectivity` | **Five interfaces between Java and your data** | `Driver`, `Connection`, `PreparedStatement`, `CallableStatement`, `ResultSet` and the driver JAR | ✅ |
| 3 | `Part_15_3_Database_Connectivity` | **Opening the door to your database** | The JDBC URL, `DriverManager.getConnection`, users and passwords, "No suitable driver found" | ✅ |
| 4 | `Part_15_4_Database_Connectivity` | **Sending SQL safely to the database** | `PreparedStatement`, bind variables, SQL injection, `executeUpdate`, `executeQuery`, `execute` | ✅ |
| 5 | `Part_15_5_Database_Connectivity` | **Reading query results row by row** | `ResultSet`, `next()`, columns by name or number, `NULL`, `wasNull`, rows to records | ✅ |
| 6 | `Part_15_6_Database_Connectivity` | **Running code that lives in the database** | `CallableStatement`, `prepareCall`, `IN`, `OUT` and `INOUT` parameters, `ResultSet` options | 🔜 |
| 7 | `Part_15_7_Database_Connectivity` | **Save everything or nothing** | `setAutoCommit`, `commit`, `rollback`, `Savepoint` | 🔜 |
| 8 | `Part_15_8_Database_Connectivity` | **Leaving the database cleanly** | Resource leaks, closing order, `getMessage`, `getSQLState`, `getErrorCode` | 🔜 |
| 9 | NO LABS (see the video) | **Chapter Review & Practice Questions** | Summary, exam essentials and OCP-style practice questions | 🔜 |

> ✅ Available · 🔜 Coming soon — the repo is updated as new videos are released.

---

## 🎓 OCP 1Z0-829 objectives covered

- **Accessing Databases using JDBC**
  - Create connections, create and execute basic, prepared and callable statements, process query results and control transactions using JDBC API

---

## 🛠️ Prerequisites

- **JDK 17** installed ([Eclipse Temurin](https://adoptium.net/) or [Oracle JDK](https://www.oracle.com/java/technologies/downloads/#java17))
- A code editor — the course uses **VS Code** with the *Extension Pack for Java*, but any IDE works (IntelliJ IDEA, Eclipse…)
- The **basics of Java**: syntax (covered in [Part 1](https://github.com/adcwithmounir/Java17_Part_1_Fundamentals_Core_Syntax)) and exceptions with try-with-resources (covered in [Part 11](https://github.com/adcwithmounir/Java17_Part_11_Error_Handling_I18n))
- **No database to install**: the labs use [HyperSQL](https://hsqldb.org/), a database written in Java that lives in memory. Its driver, `hsqldb-2.7.4.jar`, is already in the `lib` folder of each lab

Check your installation:

```bash
javac -version   # should print 17.x
java  -version   # should print 17.x
```

---

## 🚀 Getting started

```bash
# 1. Clone the repository
git clone https://github.com/adcwithmounir/Java17_Part_15_Database_Connectivity.git
cd Java17_Part_15_Database_Connectivity

# 2. Open the folder of the video you are watching
cd Part_15_1_Database_Connectivity
```

Each folder is independent. Compile and run the class with the `main` method (its name is shown in the video), for example in `Part_15_1_Database_Connectivity`:

```bash
javac MovieTable.java
java -cp "lib/*:." MovieTable      # macOS, Linux
java -cp "lib/*;." MovieTable      # Windows
```

> In VS Code, the *Extension Pack for Java* finds the driver in `lib` by itself: open the folder of the lab and click **Run**. If the driver is missing from the class path, you get `No suitable driver found`. That is one of the lessons of this part.

---

## 📺 Watch the course

| Resource | Link |
|---|---|
| 📃 Part 15 playlist | [Java SE 17 (Part 15) Database Connectivity](https://www.youtube.com/playlist?list=PLJ3v_CdiCoiw) |
| 📃 Part 1 playlist (start here if you're new) | [tinyurl.com/java17fundamental](https://tinyurl.com/java17fundamental) |
| 📃 All the course playlists | [youtube.com/@ADCWithMounir/playlists](https://www.youtube.com/@ADCWithMounir/playlists) |
| 💻 Source code (this repo) | [github.com/adcwithmounir/Java17_Part_15_Database_Connectivity](https://github.com/adcwithmounir/Java17_Part_15_Database_Connectivity) |

---

## 🧭 Course roadmap

This repository is **Part 15** of a complete Java SE 17 course. Each part has its own repository.

| Part | Topic | Status |
|:-:|---|:-:|
| 1 | [Java Fundamentals / Core Syntax](https://github.com/adcwithmounir/Java17_Part_1_Fundamentals_Core_Syntax) | ✅ |
| 2 | [Expressions & Computations](https://github.com/adcwithmounir/Java17_Part_2_Expressions_Computations) | ✅ |
| 3 | [Control Flow & Conditionals](https://github.com/adcwithmounir/Java17_Part_3_Control_Flow_Conditionals) | ✅ |
| 4 | [Essential Java Libraries](https://github.com/adcwithmounir/Java17_Part_4_Essential_Java_Libraries) | ✅ |
| 5 | [Functions & Parameters](https://github.com/adcwithmounir/Java17_Part_5_Functions_Parameters) | ✅ |
| 6 | [Object-Oriented Basics](https://github.com/adcwithmounir/Java17_Part_6_Object_Oriented_Basics) | ✅ |
| 7 | [Interfaces & Abstract Types](https://github.com/adcwithmounir/Java17_Part_7_Interfaces_Abstract_Types) | ✅ |
| 8 | [Functional Programming](https://github.com/adcwithmounir/Java17_Part_8_Functional_Programming) | ✅ |
| 9 | [Data Structures & Type Safety](https://github.com/adcwithmounir/Java17_Part_9_Data_Structures_Type_Safety) | ✅ |
| 10 | [Data Processing Pipelines](https://github.com/adcwithmounir/Java17_Part_10_Data_Processing_Pipelines) | ✅ |
| 11 | [Error Handling & i18n](https://github.com/adcwithmounir/Java17_Part_11_Error_Handling_I18n) | ✅ |
| 12 | [Java Module System (JPMS)](https://github.com/adcwithmounir/Java17_Part_12_Java_Module_System) | ✅ |
| 13 | [Multithreading & Parallelism](https://github.com/adcwithmounir/Java17_Part_13_Multithreading_Parallelism) | ✅ |
| 14 | [File & Stream Operations](https://github.com/adcwithmounir/Java17_Part_14_File_Stream_Operations) | ✅ |
| 15 | [Database Connectivity](https://github.com/adcwithmounir/Java17_Part_15_Database_Connectivity) | 🚧 |

> ✅ Available · 🚧 In progress · 🔜 Coming soon

---

## 📚 Recommended reading

This course is inspired by, and complements, the official study guide:

> **OCP Oracle Certified Professional Java SE 17 Developer Study Guide: Exam 1Z0-829**
> Scott Selikoff & Jeanne Boyarsky — Sybex

The course does not replace the book. All code, explanations and practice questions in this repository are original.

---

## 🤝 Contributing

Found a typo, a bug, or have an idea for a better example?
Feel free to [open an issue](https://github.com/adcwithmounir/Java17_Part_15_Database_Connectivity/issues) or submit a pull request. Questions about the videos are welcome in the YouTube comments too.

---

## 📄 License

This project is licensed under the [MIT License](./LICENSE) — use the code freely to learn and practice. The HyperSQL driver in the `lib` folders is made by The HSQL Development Group and has its own [BSD-style licence](https://hsqldb.org/web/hsqlLicense.html).

---

<div align="center">

**⭐ If this repository helps you learn Java, give it a star — it helps other learners find it!**

Made with ☕ by **ADC with Mounir**

</div>
