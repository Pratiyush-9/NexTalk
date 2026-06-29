# 💬 NexTalk
![Java](https://img.shields.io/badge/Java-21-blue)
![JavaFX](https://img.shields.io/badge/JavaFX-21-purple)
![SQLite](https://img.shields.io/badge/SQLite-green)
![Maven](https://img.shields.io/badge/Maven-Build-red)
![License](https://img.shields.io/badge/License-Educational-orange)

A modern desktop chat application built with JavaFX, Java Socket Programming and SQLite.

---
# ✨ Features

- 🔐 User Registration & Login
- 🔒 Secure Password Hashing (BCrypt)
- 💾 SQLite Database Integration
- ⚡ Real-Time Messaging using Java Sockets
- 👥 Online Users List
- 💬 Persistent Chat History
- 🎨 Modern JavaFX User Interface
- 🚪 Secure Logout
- 📂 Maven Project Structure

---

# 🛠️ Tech Stack

| Technology | Purpose |
|------------|---------|
| Java 21 | Core Programming |
| JavaFX | Desktop GUI |
| SQLite | Database |
| JDBC | Database Connectivity |
| Java Socket Programming | Real-Time Communication |
| BCrypt | Password Encryption |
| Maven | Dependency Management |

---

# 📁 Project Structure

```
NexTalk
│
├── src
│   └── main
│       ├── java
│       │   └── com.nextalk.nextalk
│       │       ├── client
│       │       ├── controller
│       │       ├── database
│       │       ├── model
│       │       ├── server
│       │       └── App.java
│       │
│       └── resources
│
├── pom.xml
├── nextalk.db
└── README.md
```

---

# ⚙️ Installation

## Clone the Repository

```bash
git clone https://github.com/Pratiyush-9/NexTalk.git
cd NexTalk
```

---

# ▶️ Running the Project

## Method 1 (Recommended - IntelliJ IDEA)

1. Open the project in **IntelliJ IDEA**
2. Wait for Maven to download all dependencies.
3. Run **App.java**.

---

## Method 2 (Using Terminal)

```bash
mvn javafx:run
```

---

# 🧪 Testing Real-Time Chat

To test messaging between two users:

1. Run the first instance of the application.
2. Login using one account (e.g. **pratiyush**).
3. Start a second instance (using IntelliJ, `mvn javafx:run`, or both).
4. Login using another account (e.g. **rahul**).
5. Start chatting in real time.

---

# 📦 Maven Dependencies

- JavaFX
- SQLite JDBC
- BCrypt
- SLF4J

---

# 🗄️ Database

NexTalk uses **SQLite** for persistent storage.

## Users Table

| Column | Type |
|---------|------|
| id | INTEGER |
| username | TEXT |
| password | TEXT |
| created_at | DATETIME |

---

## Messages Table

| Column | Type |
|---------|------|
| id | INTEGER |
| sender | TEXT |
| room | TEXT |
| content | TEXT |
| sent_at | DATETIME |

---

# 🔐 Authentication

Passwords are **never stored in plain text**.

NexTalk uses **BCrypt hashing** before storing passwords in the SQLite database.

---

# 💬 Chat Features

- Real-Time Client-Server Communication
- Multiple Users
- Online User Tracking
- Persistent Message History
- Instant Message Delivery

---

# 📷 Screenshots

## Login Page

![LoginPage.png](screenshots/LoginPage.png)

---

## Registration Page

![RegistrationPage.png](screenshots/RegistrationPage.png)

---

## Chat Window

![ChatWindow.png](screenshots/ChatWindow.png)

---

# 🚀 Future Improvements

- Group Chat Rooms
- File Sharing
- Emoji Support
- User Profiles
- Message Search
- Dark Mode

---

# 👨‍💻 Author

**Pratiyush Kumar**

- LinkedIn: https://www.linkedin.com/in/pratiyush-kumar-318435284/
- GitHub: https://github.com/Pratiyush-9

---

# 📄 License

This project is developed for educational purposes.
