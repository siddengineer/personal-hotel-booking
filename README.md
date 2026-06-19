# Pötli – Full of Foods | Full-Stack Web Application

Spring Boot REST API + HTML/CSS/JS Frontend for Pötli restaurant, Pune.

---

## ⚡ QUICK START (3 commands)

```cmd
cd potli-fullstack\backend
mvn clean install -DskipTests
mvn spring-boot:run
```

Then open `frontend\index.html` in your browser.
API runs at: http://localhost:8080/api

> ⚠️ IMPORTANT: Always run Maven commands from inside the `backend` folder,
> NOT from the root `potli-fullstack` folder.

---

## 📁 Folder Structure

```
potli-fullstack\
├── backend\           ← Spring Boot (run Maven from HERE)
│   ├── pom.xml
│   ├── src\
│   └── Dockerfile
├── frontend\          ← HTML website (open index.html in browser)
│   ├── index.html
│   ├── menu.html
│   ├── buffet.html
│   ├── catering.html
│   ├── book.html
│   ├── about.html
│   ├── contact.html
│   ├── admin.html     ← Admin dashboard
│   ├── css\style.css
│   └── js\
│       ├── main.js
│       ├── layout.js
│       └── api.js
├── docker-compose.yml
├── nginx.conf
└── README.md          ← You are here
```

---

## 🚀 Running the Backend

### Step 1 — Navigate into backend folder
```cmd
cd C:\path\to\potli-fullstack\backend
```

### Step 2 — Build (skip tests for faster startup)
```cmd
mvn clean install -DskipTests
```

### Step 3 — Run
```cmd
mvn spring-boot:run
```

You will see:
```
Started PotliApplication in X.XXX seconds
```

API is live at **http://localhost:8080/api**

H2 Console (dev database UI): http://localhost:8080/api/h2-console
- JDBC URL: `jdbc:h2:mem:potlidb`
- Username: `sa`  |  Password: (leave blank)

---

## 🔐 Admin Login

Open `frontend\admin.html` in your browser.

| Username | Password          | Role  |
|----------|-------------------|-------|
| admin    | potli@admin2026   | Admin |
| staff    | potli@staff2026   | Staff |

> Change these before going live!

---

## 📋 API Endpoints (Public)

| Method | URL | Description |
|--------|-----|-------------|
| POST | /api/bookings | Create table booking |
| GET  | /api/bookings/reference/{ref} | Track booking |
| POST | /api/bookings/{ref}/cancel | Cancel booking |
| POST | /api/catering-enquiries | Submit catering enquiry |
| GET  | /api/catering-enquiries/reference/{ref} | Track enquiry |
| POST | /api/contact | Send contact message |
| GET  | /api/menu | Full menu (grouped by category) |
| GET  | /api/menu/search?q=paneer | Search menu |
| GET  | /api/menu/buffet | Buffet items |
| GET  | /api/menu/jain | Jain-friendly items |
| POST | /api/auth/login | Admin login → JWT |

## 📋 API Endpoints (Admin — needs JWT)

| Method | URL | Description |
|--------|-----|-------------|
| GET  | /api/admin/dashboard | Stats & today's bookings |
| GET  | /api/bookings | All bookings (paginated) |
| GET  | /api/bookings/upcoming | Future bookings |
| PATCH | /api/bookings/{id}/status?status=CONFIRMED | Update status |
| GET  | /api/catering-enquiries | All enquiries |
| PATCH | /api/catering-enquiries/{id}/status | Update status |
| GET  | /api/contact | Contact messages |
| PATCH | /api/contact/{id}/read | Mark as read |

---

## 📧 Email Setup

Edit `backend\src\main\resources\application.properties`:

```properties
spring.mail.username=your-gmail@gmail.com
spring.mail.password=your-16-char-app-password
app.mail.from=noreply@potli.in
app.mail.restaurant=restaurant@potli.in
```

Get Gmail App Password: Google Account → Security → 2-Step Verification → App Passwords

---

## 🐳 Docker (optional)

```cmd
docker-compose up --build
```

Frontend → http://localhost
API → http://localhost/api (proxied by Nginx)

---

## 🛠 Tech Stack

| Layer | Technology |
|-------|-----------|
| Backend | Java 17+, Spring Boot 3.2, Spring Security, JPA |
| Auth | JWT (HMAC-SHA256) |
| Database | H2 (dev) / MySQL 8 (prod) |
| Email | Spring Mail + Gmail SMTP |
| Frontend | HTML5, CSS3, Vanilla JS |
| Deploy | Nginx + Docker Compose |

---

## 📞 Restaurant Contact

- Dining: 
- Catering: 
- Address: Majestique Memories, Mohammadwadi, Pune – 411060


<img width="1366" height="630" alt="image" src="https://github.com/user-attachments/assets/2ab0923c-162a-43dd-8e52-fad512b1889d" />
<img width="1311" height="567" alt="image" src="https://github.com/user-attachments/assets/68b7a399-3236-45e8-b0f7-87e80858cd16" />
<img width="1356" height="440" alt="image" src="https://github.com/user-attachments/assets/a7f1c63a-6711-48d4-b96e-49d55c6d85e1" />
<img width="1087" height="313" alt="image" src="https://github.com/user-attachments/assets/cc0b3bf1-b253-4833-8468-e7d9769c7749" />
<img width="1330" height="547" alt="image" src="https://github.com/user-attachments/assets/27cc064b-9d03-4225-8595-68574bad2b26" />
