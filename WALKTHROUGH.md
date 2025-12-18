# How to Run the Project

## Prerequisites
-   Java 17+ (JDK)
-   Maven
-   MySQL Server running on localhost:3306

## 1. Database Setup
1.  Open MySQL Workbench or Command Line.
2.  Create database: `CREATE DATABASE proctor_db;`
3.  Update `src/main/resources/application.properties` with your username/password.

## 2. Backend Setup
1.  Navigate to `s:\project_test1\backend`.
2.  Run `mvn clean install`.
3.  Run `mvn spring-boot:run`.
4.  Server will start on `http://localhost:8080`.

## 3. Frontend Setup
1.  Navigate to `s:\project_test1\frontend`.
2.  No build required. Simply serve the files.
    -   You can use VS Code "Live Server" extension.
    -   OR use python: `python -m http.server 5500`.
3.  Open `http://localhost:5500/index.html`.

## 4. Usage Flow
1.  **Register/Login** (Use Postman to register first or add a register UI, or use the populated data).
    -   *Note: Since there is no Register UI in the basic frontend, use Postman to POST /api/auth/register or insert to DB manually.*
2.  **Create Exam**: Use Postman/Curl to create an exam as Examiner.
3.  **Start Exam**: Login as Student on Frontend, enter Access Code.
4.  **Test Proctoring**: Move your face away or switch tabs to see logs.

## Troubleshooting
-   **CORS Error**: Ensure `@CrossOrigin` or Global CORS config is correct (it is configured in SecurityConfig).
-   **WebSocket Error**: Check if backend is running.
-   **Camera Error**: Allow browser permission.
