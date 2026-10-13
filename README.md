# 🔴 PROG-PokedexJava
 
**Pokédex Project on a Local Database**
 
A Java desktop application to manage a Pokédex stored in an Oracle database, with a graphical interface built with Swing.

**Authors:** Marina Rodríguez and Mariana Nieto

> 🌐 **Language note:** class, method and package names in the source code are written in **Spanish** (e.g. `Métodos`, `pagina_1`). This README is in English for documentation purposes only.

---

## 📑 Table of Contents

- [General Description](#-general-description)
- [Project Architecture](#-project-architecture)
- [Application Flow](#-application-flow)
- [Oracle Database](#-oracle-database)
- [Key Technical Features](#-key-technical-features)
- [User Interface](#-user-interface)
- [How to Run](#-how-to-run)
- [Requirements](#-requirements)
- [Future Improvements](#-future-improvements)

---

## 🧩 General Description

This project is a **Java (Swing) desktop application** for managing a Pokédex stored in an **Oracle database**.

It includes:

- Login with an SQL user
- Main menu
- Advanced Pokémon search
- Editing and deleting Pokémon
- Registration of new Pokémon
- Direct connection to Oracle through JDBC
- Full graphical interface with several windows

The goal is to offer a simple, visual and functional tool to interact with the database without having to use SQL Developer.

## 🏗️ Project Architecture

```
src/
 ├── App/
 │    └── Métodos.java
 ├── Conexion/
 │    └── ConexionMySQL.java
 └── pokemon/
      ├── pagina_1.java
      ├── pagina_2.java
      ├── pagina_3.java
      ├── pagina_4.java
      ├── pagina_6.java
```

### `App.Métodos`

Contains all the business logic:

- Connecting and disconnecting
- Adding a Pokémon
- Searching for Pokémon
- Modifying a Pokémon
- Deleting a Pokémon
- Displaying results

### `Conexion.ConexionMySQL`

Class in charge of:

- Registering the Oracle driver
- Creating the JDBC connection
- Running `SELECT` queries
- Running `INSERT` / `UPDATE` / `DELETE` statements

### `pokemon` package

Contains all the Swing windows:

| Class | Purpose |
|-------|---------|
| `pagina_1` | Login |
| `pagina_2` | Main menu |
| `pagina_3` | Search |
| `pagina_4` | Modify / Delete |
| `pagina_6` | Create Pokémon |

## 🖥️ Application Flow

**`pagina_1`**
The user enters their SQL username and the app tries to connect to Oracle.

**`pagina_2`**
Main menu with three options:

1. Search Pokémon
2. Modify / Delete
3. Create Pokémon

**`pagina_3`**
Search screen with filters by:

- Name
- Type
- ID

Results are shown in a scrollable `JTextArea`.

**`pagina_4`**
Allows the user to:

- Modify a Pokémon's name
- Delete a Pokémon (with confirmation)

**`pagina_6`**
Full form to register a Pokémon:

- Stats
- Types
- Optional second type
- Centered and formatted type cheat sheet

## 🗄️ Oracle Database

The project works with the following tables:

- `pokemon`
- `poke_type`
- `TYPE`

The connection is made through:

```
jdbc:oracle:thin:@localhost:1521/XEPDB1
```

The user is entered in the first window.

## 🔧 Key Technical Features

- JDBC for Oracle
- Swing windows with absolute layout
- Threads to avoid freezing the interface during searches
- `StringBuilder` to format results
- Exception handling and error messages
- Clear separation between:
  - **Logic** (`Métodos`)
  - **Connection** (`ConexionMySQL`)
  - **Interface** (the `pagina_*` windows)

## 🎨 User Interface

- Clean and organized windows
- Large, centered buttons
- Pokémon-themed colors
- Type cheat sheet in a monospaced font
- Scrolling for results
- Pop-up messages (`JOptionPane`)

## 🚀 How to Run

1. Open the project in Eclipse or IntelliJ.
2. Make sure `ojdbc17.jar` is added to the Build Path.
3. Start the application by running:
   ```java
   pagina_1.main()
   ```
4. Enter a valid SQL user.
5. Navigate through the menu.

## 🛡️ Requirements

- Java 17+
- Oracle Database XE / 21c
- JDBC driver `ojdbc17.jar`
- XAMPP is **not** needed (the project uses Oracle, not MySQL)

## 📌 Future Improvements

- Advanced field validation
- Display Pokémon sprites
- Export results to CSV
- Add pagination to the search
- Implement a role system
- Expand the database
- Move the database to the cloud

