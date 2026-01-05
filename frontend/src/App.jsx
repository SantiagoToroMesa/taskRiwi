import { useEffect, useState, useCallback } from 'react';
import api from './api/axios';
import Login from './Components/login.jsx';
import Register from './Components/register.jsx'; // Import the new component

function App() {
    const [projects, setProjects] = useState([]);
    const [newProjectName, setNewProjectName] = useState('');
    const [isAuthenticated, setIsAuthenticated] = useState(!!localStorage.getItem('token'));
    const [isRegistering, setIsRegistering] = useState(false); // State to toggle Login/Register
    const [selectedProjectId, setSelectedProjectId] = useState(null);
    const [tasks, setTasks] = useState([]);
    const [newTaskTitle, setNewTaskTitle] = useState('');

    const handleLogout = () => {
        localStorage.removeItem('token');
        setIsAuthenticated(false);
        setSelectedProjectId(null);
    };

    const fetchProjects = useCallback(async () => {
        try {
            const res = await api.get('/projects');
            setProjects(res.data);
        } catch (err) {
            console.error("Error loading projects:", err);
        }
    }, []);

    const fetchTasks = useCallback(async (projectId) => {
        if (!projectId) return;
        try {
            const res = await api.get(`/projects/${projectId}/tasks`);
            setTasks(Array.isArray(res.data) ? res.data : []);
        } catch (err) {
            console.error("Error loading tasks:", err);
            setTasks([]);
        }
    }, []);

// Reemplaza el useEffect antiguo por este:
    useEffect(() => {
        const initializeData = async () => {
            if (isAuthenticated) {
                await fetchProjects();
            }
        };
        initializeData();
    }, [isAuthenticated, fetchProjects]);

    const handleSubmitProject = async (e) => {
        e.preventDefault();
        try {
            await api.post('/projects', { name: newProjectName });
            setNewProjectName('');
            fetchProjects();
        } catch (err) { console.error(err); }
    };

    const handleDeleteProject = async (id) => {
        if (!window.confirm("Delete project?")) return;
        try {
            await api.delete(`/projects/${id}`);
            if (selectedProjectId === id) setSelectedProjectId(null);
            fetchProjects();
        } catch (err) { console.error(err); }
    };

    const handleViewTasks = (projectId) => {
        setSelectedProjectId(projectId);
        fetchTasks(projectId);
    };

    const handleCreateTask = async (e) => {
        e.preventDefault();
        if (!newTaskTitle.trim()) return;
        try {
            await api.post(`/projects/${selectedProjectId}/tasks`, { title: newTaskTitle, completed: false });
            setNewTaskTitle('');
            fetchTasks(selectedProjectId);
        } catch (err) { console.error(err); }
    };

    const handleToggleTask = async (task) => {
        if (task.completed) return;
        try {
            await api.patch(`/tasks/${task.id}/complete`);
            fetchTasks(selectedProjectId);
        } catch (err) { console.error(err); }
    };

    const handleDeleteTask = async (taskId) => {
        try {
            await api.delete(`/tasks/${taskId}`);
            fetchTasks(selectedProjectId);
        } catch (err) { console.error(err); }
    };

    // --- AUTHENTICATION LOGIC ---
    if (!isAuthenticated) {
        return isRegistering ? (
            <Register
                onRegisterSuccess={() => setIsRegistering(false)}
                onSwitchToLogin={() => setIsRegistering(false)}
            />
        ) : (
            <Login
                onLoginSuccess={() => setIsAuthenticated(true)}
                onSwitchToRegister={() => setIsRegistering(true)} // Ensure Login has this prop
            />
        );
    }

    return (
        <div className="bg-light min-vh-100 pb-5">
            <nav className="navbar navbar-dark bg-dark mb-4 shadow">
                <div className="container">
                    <span className="navbar-brand fw-bold">Riwi Task Manager</span>
                    <button className="btn btn-outline-danger btn-sm" onClick={handleLogout}>Logout</button>
                </div>
            </nav>

            <div className="container">
                <div className="row g-4">
                    {/* Projects List */}
                    <div className="col-md-5">
                        <div className="card shadow-sm mb-4 border-0">
                            <div className="card-body">
                                <h5 className="fw-bold mb-3">New Project</h5>
                                <form onSubmit={handleSubmitProject} className="d-flex gap-2">
                                    <input type="text" className="form-control" value={newProjectName} onChange={(e) => setNewProjectName(e.target.value)} required />
                                    <button type="submit" className="btn btn-primary">Add</button>
                                </form>
                            </div>
                        </div>

                        <div className="list-group">
                            {projects.map(p => (
                                <div key={p.id} className={`list-group-item d-flex justify-content-between align-items-center mb-1 shadow-sm border rounded ${selectedProjectId === p.id ? 'bg-primary text-white' : 'bg-white'}`}>
                                    <span style={{cursor: 'pointer', flex: 1}} onClick={() => handleViewTasks(p.id)}>{p.name}</span>
                                    <button className="btn btn-sm btn-outline-danger border-0" onClick={() => handleDeleteProject(p.id)}>×</button>
                                </div>
                            ))}
                        </div>
                    </div>

                    {/* Tasks List */}
                    <div className="col-md-7">
                        {selectedProjectId ? (
                            <div className="card shadow-sm border-0 p-3">
                                <h5 className="fw-bold mb-4">Tasks</h5>
                                <form onSubmit={handleCreateTask} className="input-group mb-4">
                                    <input type="text" className="form-control" value={newTaskTitle} onChange={(e) => setNewTaskTitle(e.target.value)} required />
                                    <button className="btn btn-success" type="submit">Add</button>
                                </form>
                                <ul className="list-group list-group-flush">
                                    {tasks.map(t => (
                                        <li key={t.id} className="list-group-item d-flex justify-content-between align-items-center px-0">
                                            <div className="d-flex align-items-center gap-3">
                                                <input className="form-check-input" type="checkbox" checked={t.completed} disabled={t.completed} onChange={() => handleToggleTask(t)} />
                                                <span style={{ textDecoration: t.completed ? 'line-through' : 'none', color: t.completed ? 'gray' : 'black' }}>{t.title}</span>
                                            </div>
                                            <button className="btn btn-sm text-danger" onClick={() => handleDeleteTask(t.id)}>Delete</button>
                                        </li>
                                    ))}
                                </ul>
                            </div>
                        ) : (
                            <div className="h-100 d-flex align-items-center justify-content-center border border-2 border-dashed rounded bg-white p-5 text-muted">Select a project.</div>
                        )}
                    </div>
                </div>
            </div>
        </div>
    );
}

export default App;