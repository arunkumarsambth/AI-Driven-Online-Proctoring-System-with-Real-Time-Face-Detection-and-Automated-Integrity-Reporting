# Real-Time Online Proctoring System - Final Project Report

## 1. Project Architecture
The system follows a standard **Layered Architecture**:

1.  **Frontend (Presentation Layer)**:
    -   Built with **HTML5, Bootstrap, and JavaScript**.
    -   Uses **Face-API.js (TensorFlow.js based)** for client-side face detection.
    -   Connects to the backend via **SockJS & STOMP** for real-time WebSocket communication.
2.  **Backend (Business & API Layer)**:
    -   **Spring Boot** application exposing REST APIs.
    -   **Spring Security** with **JWT** for stateless authentication.
    -   **WebSocket Config** (`/ws`) for handling violation events.
    -   **Services**: `ProctoringService` (Scoring), `ExamService` (Logic), `AuthService` (Security).
3.  **Database (Persistence Layer)**:
    -   **MySQL** storing Users, Exams, Sessions, and Violation Logs.
    -   Accessed via **Spring Data JPA**.

## 2. Database Schema
-   **User**: `id, username, password, role`
-   **Exam**: `id, title, access_code, start_time, end_time`
-   **ExamSession**: `id, user_id, exam_id, score, integrity_score, status`
-   **ViolationLog**: `id, session_id, violation_type, message, timestamp`

## 3. Sample Violation Flow
1.  **Event**: Student looks away from the screen.
2.  **Detection**: Frontend `face-api.js` detects `faces.length === 0`.
3.  **Action**: JS calls `sendViolation('FACE_NOT_FOUND', ...)` via WebSocket.
4.  **Transmission**: JSON payload sent to `/app/violation`.
5.  **Processing**: backend `ProctoringService` receives message.
    -   Reduces `integrityScore` by 5 points.
    -   Saves `ViolationLog` to DB.
    -   Broadcasts alert to Examiner at `/topic/exam/{id}/alerts`.

## 4. API Endpoints
-   `POST /api/auth/login`: Authenticate and get JWT.
-   `POST /api/auth/register`: Create new user.
-   `POST /api/exams`: Create exam (Examiner).
-   `POST /api/exams/start`: Start exam session (Student).
-   `POST /api/exams/{id}/submit`: End exam.
-   `WS /ws`: WebSocket connection point.

## 5. Limitations & Future Enhancements
**Limitations**:
-   Relies on client-side detection (can be tampered with by advanced users).
-   Lighting conditions affect face detection accuracy.
-   No gaze tracking (only face presence).

**Enhancements**:
-   Server-side validation of frames (send snapshots to server).
-   AI-based audio analysis for voice detection.
-   Screen recording and playback.

## 6. Viva Questions & Answers
**Q1: Why did you use WebSockets?**
A: HTTP is request-response based and too slow for real-time alerts. WebSockets provide a full-duplex communication channel, allowing the server to receive violations instantly and push alerts to the examiner without polling.

**Q2: How do you handle network disconnection during an exam?**
A: The frontend has a reconnection logic (handled by SockJS). The exam timer continues on the server. We could implement local storage buffering for logs to sync when online.

**Q3: Is the JWT secure?**
A: Yes, it is signed with a secret key. Since we use HTTPS (in production), the token cannot be intercepted. It allows stateless authentication, reducing server memory usage.

**Q4: Why face-api.js instead of Python OpenCV?**
A: Running CV on the server requires sending video streams usage high bandwidth and processing power. Client-side JS moves the computation to the user's device (Edge Computing), making the system scalable.
