import { useEffect, useState } from 'react';
import api from './api/axios';
import Login from './Components/login.jsx'

function App() {
    const [projects, setProjects] = useState([]);
    const [isAuthenticated, setIsAuthenticated] = useState(!!localStorage.getItem('token'));

    const handleLogout = () => {
        localStorage.removeItem('token');
        setIsAuthenticated(false);
    };

    useEffect(() => {
        if (isAuthenticated) {
            api.get('/api/projects')
                .then(res => setProjects(res.data))
                .catch(err => console.error(err));
        }
    }, [isAuthenticated]);

    if (!isAuthenticated) return <Login onLoginSuccess={() => setIsAuthenticated(true)} />;

    return (
        <div className="bg-light vh-100">
            {/* Navbar */}
            <nav className="navbar navbar-dark bg-dark mb-4">
                <div className="container">
                    <span className="navbar-brand">Riwi Projects</span>
                    <button className="btn btn-outline-light btn-sm" onClick={handleLogout}>Cerrar Sesión</button>
                </div>
            </nav>

            <div className="container">
                <div className="card shadow-sm">
                    <div className="card-body">
                        <h4 className="card-title mb-4">Lista de Proyectos</h4>
                        <table className="table table-hover">
                            <thead className="table-light">
                            <tr>
                                <th>ID</th>
                                <th>Nombre del Proyecto</th>
                                <th>Estado</th>
                            </tr>
                            </thead>
                            <tbody>
                            {projects.map(proj => (
                                <tr key={proj.id}>
                                    <td>{proj.id}</td>
                                    <td>{proj.name}</td>
                                    <td><span className="badge bg-success">Activo</span></td>
                                </tr>
                            ))}
                            </tbody>
                        </table>
                        {projects.length === 0 && <p className="text-center">No hay proyectos registrados.</p>}
                    </div>
                </div>
            </div>
        </div>
    );
}

export default App;