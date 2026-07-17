# Course Registration System - Technical Specification

## Tech Stack
- **Frontend:** HTML5, CSS3 (Tailwind CSS), Vanilla JavaScript
- **Backend:** Node.js with Express.js
- **Database:** SQLite (SQL-based relational structure)

## Database Schema

### `students`
- `id`: INTEGER PRIMARY KEY
- `name`: TEXT
- `email`: TEXT UNIQUE
- `password`: TEXT (Hashed)

### `courses`
- `id`: INTEGER PRIMARY KEY
- `code`: TEXT UNIQUE (e.g., CS101)
- `name`: TEXT
- `instructor`: TEXT
- `schedule`: TEXT
- `seats_available`: INTEGER
- `credits`: INTEGER

### `enrollments`
- `id`: INTEGER PRIMARY KEY
- `student_id`: INTEGER (FK students.id)
- `course_id`: INTEGER (FK courses.id)
- `enrollment_date`: DATETIME DEFAULT CURRENT_TIMESTAMP

## API Routes (Express)

### Auth
- `POST /api/auth/register`: Create student
- `POST /api/auth/login`: Authenticate student

### Courses
- `GET /api/courses`: Fetch all courses
- `POST /api/courses`: (Admin) Add new course
- `PUT /api/courses/:id`: (Admin) Update course
- `DELETE /api/courses/:id`: (Admin) Delete course

### Enrollments
- `GET /api/enrollments/:student_id`: View my courses
- `POST /api/enrollments`: Register for course (Transaction: check seats -> insert enrollment -> decrement seats)
- `DELETE /api/enrollments/:id`: Drop course (Transaction: delete enrollment -> increment seats)

### Profile
- `PUT /api/students/:id`: Update profile details
