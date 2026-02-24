📅✨ Scheduling Appointments API

A RESTful API built with Java & Spring Boot to manage appointments in a simple, clean, and organized way.
Ideal for clinics, offices, or any service that needs scheduling ⏰💼

🚀 Tech Stack

🧠 Backend

☕ Java 17+

🌱 Spring Boot

🗄️ Spring Data JPA / Hibernate

📦 Maven

🧩 Lombok

🛢️ Database

H2 (development)

MySQL / PostgreSQL (production ready)

📂 Project Structure
src/main/java/com/tidev/scheduling_appointments
├── controller        👉 REST endpoints
├── infrastructure
│   ├── entity        👉 JPA entities
│   ├── repository    👉 Data access layer
│   └── service       👉 Business rules
└── SchedulingAppointmentsApplication.java
🧠 Business Rules

✔ Each appointment lasts 1 hour
✔ No overlapping appointments allowed
✔ Full CRUD support
✔ Organized layered architecture

🔗 API Endpoints
➕ Create Appointment

POST /agenda

{
  "service": "Consultation",
  "professional": "Dr. John",
  "dateTimeAppointment": "2026-03-01T10:00",
  "customer": "Maria Silva",
  "customerPhone": "11999999999"
}
📅 Get Appointments by Day

GET /agenda?date=2026-03-01

✏ Update Appointment

PUT /agenda?customer=Maria Silva&dateTimeAppointment=2026-03-01T10:00

{
  "service": "Follow-up",
  "professional": "Dr. John",
  "dateTimeAppointment": "2026-03-01T11:00",
  "customer": "Maria Silva",
  "customerPhone": "11999999999"
}
❌ Cancel Appointment

DELETE /agenda/cancel?customer=Maria Silva&dateTimeAppointment=2026-03-01T10:00

🗄️ Entity Model

📌 Scheduling

🆔 id

🛠️ service

👨‍⚕️ professional

⏰ dateTimeAppointment

👤 customer

📞 customerPhone

🕒 insertionDate

▶️ How to Run

1️⃣ Clone the repository

git clone https://github.com/your-username/scheduling-appointments.git

2️⃣ Access the project folder

cd scheduling-appointments

3️⃣ Run the application

mvn spring-boot:run

4️⃣ Open in your browser

http://localhost:8080
🧪 API Testing

🧰 You can test the API using:

Postman

Insomnia

Swagger (future implementation)



👨‍💻 Author

💙 Eduardo Fagundes
Software Engineering student focused on Java backend development and Spring Boot.
