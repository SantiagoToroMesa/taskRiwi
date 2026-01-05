import { useState } from 'react';
import api from '../api/axios';

const Login = ({ onLoginSuccess, onSwitchToRegister }) => {
    const [credentials, setCredentials] = useState({ email: '', password: '' });
    const [error, setError] = useState('');

    const handleChange = (e) => {
        setCredentials({ ...credentials, [e.target.name]: e.target.value });
    };

    const handleSubmit = async (e) => {
        e.preventDefault();
        setError('');
        try {
            const response = await api.post('/auth/login', credentials);
            const token = response.data.token || response.data;

            if (token) {
                localStorage.setItem('token', token);
                onLoginSuccess();
            } else {
                setError('Error: The server did not return a valid token');
            }
        } catch (err) {
            setError('Invalid credentials or user not found');
            console.error('Login Error:', err.response?.data || err.message);
        }
    };

    return (
        <div className="container d-flex justify-content-center align-items-center vh-100">
            <div className="card p-4 shadow" style={{ width: '100%', maxWidth: '400px' }}>
                <h3 className="text-center mb-4">Task Riwi Login</h3>
                <form onSubmit={handleSubmit}>
                    <div className="mb-3">
                        <label className="form-label">Email Address</label>
                        <input
                            name="email"
                            type="email"
                            className="form-control"
                            placeholder="example@mail.com"
                            onChange={handleChange}
                            required
                        />
                    </div>
                    <div className="mb-3">
                        <label className="form-label">Password</label>
                        <input
                            name="password"
                            type="password"
                            className="form-control"
                            placeholder="Enter your password"
                            onChange={handleChange}
                            required
                        />
                    </div>
                    {error && <div className="alert alert-danger py-2 small">{error}</div>}
                    <button type="submit" className="btn btn-primary w-100 mb-2">Log In</button>

                    {/* BUTTON TO SWITCH TO REGISTER */}
                    <button
                        type="button"
                        className="btn btn-link w-100 text-decoration-none"
                        onClick={onSwitchToRegister}
                    >
                        Don't have an account? Register here
                    </button>
                </form>
            </div>
        </div>
    );
};

export default Login;