# 📝 Riwi Task Manager — Project Overview

A web-based task management app (To‑Do) organized by projects. Frontend built with React (Vite) and designed to communicate with a REST API.

## 🚀 Run the project

Requirements:
- Docker & Docker Compose (for backend)
- Node.js >=16 and npm (for frontend)
- Linux (instructions targeted to Linux)

1) Backend (Docker)
```bash
# from the project root (or the taskRiwi folder)
cd taskRiwi
docker-compose up -d
```
This starts the API and its database in containers.

2) Frontend
```bash
cd frontend
npm install
# ensure API base URL is set in src/api/axios.js:
# baseURL: 'http://localhost:8080/api'
npm run dev
```
Vite dev server typically runs at http://localhost:5173.

## 🛠 Tech stack
- React + Vite
- Axios (with interceptors and JWT handling)
- Bootstrap
- React Hooks: useState, useEffect, useCallback

## 🔐 Authentication
- JWT stored in localStorage.
- If a valid token exists, the user is redirected to their projects.
- Login and Register views are available to authenticate.

## 📁 Project management
- Loads all projects for the authenticated user.
- Create and delete projects (deleting a project cascades its tasks).

## 📋 Task management (CRUD)
- When a project is selected, tasks for that projectId are fetched.
- Create tasks (default status: pending).
- Mark task as complete via PATCH.
- Delete individual tasks.

## 🔄 UI refresh strategy
After successful POST, PATCH or DELETE requests, the app triggers the appropriate fetch (fetchProjects or fetchTasks) to keep the UI in sync with the server without requiring a manual page reload.

## 🔗 API endpoints (summary)
| Action   | Method | Endpoint |
|----------|--------|----------|
| Register | POST   | /auth/register |
| Login    | POST   | /auth/login |
| Projects | GET/POST | /projects |
| Tasks for project | GET/POST | /projects/{id}/tasks |
| Complete task | PATCH | /tasks/{id}/complete |

## 📸 Screenshots
Add screenshots for login, register and dashboard here.

### Login

![alt text](image.png)

### Register

![alt text](image-1.png)

### Dashboard / Projects

![alt text](image-2.png)

## Contributing
Pull requests welcome. Open an issue to discuss significant changes.

## License
Specify the project license here (if applicable).
...existing code...
{ changed code }