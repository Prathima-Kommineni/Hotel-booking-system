import { useState } from 'react';
import { useNavigate, Link } from 'react-router-dom';
import { useAuth } from '../AuthContext';
import * as api from '../api';

export default function RegisterPage() {
  const [form, setForm] = useState({
    name: '', email: '', mobile: '', password: '', userId: '', role: 'USER'
  });
  const [error, setError] = useState('');
  const [loading, setLoading] = useState(false);
  const { loginUser } = useAuth();
  const navigate = useNavigate();

  const handleSubmit = async (e) => {
    e.preventDefault();
    setError('');
    setLoading(true);
    try {
      const res = await api.register(form);
      loginUser(res.data);
      navigate('/hotels');
    } catch (err) {
      setError(err.response?.data?.error || 'Registration failed');
    } finally {
      setLoading(false);
    }
  };

  return (
    <div className="auth-page">
      <div className="auth-card">
        <div className="auth-header">
          <h1>Create Account</h1>
          <p>Join StayEase today</p>
        </div>
        {error && <div className="alert alert-error">{error}</div>}
        <form onSubmit={handleSubmit} className="auth-form">
          <div className="form-row">
            <div className="form-group">
              <label>Full Name</label>
              <input type="text" placeholder="Your full name" required
                value={form.name} onChange={e => setForm({...form, name: e.target.value})} />
            </div>
            <div className="form-group">
              <label>User ID</label>
              <input type="text" placeholder="Choose a unique ID" required
                value={form.userId} onChange={e => setForm({...form, userId: e.target.value})} />
            </div>
          </div>
          <div className="form-group">
            <label>Email</label>
            <input type="email" placeholder="your@email.com" required
              value={form.email} onChange={e => setForm({...form, email: e.target.value})} />
          </div>
          <div className="form-row">
            <div className="form-group">
              <label>Mobile Number</label>
              <input type="tel" placeholder="10-digit mobile" required
                value={form.mobile} onChange={e => setForm({...form, mobile: e.target.value})} />
            </div>
            <div className="form-group">
              <label>Register as</label>
              <select value={form.role} onChange={e => setForm({...form, role: e.target.value})}>
                <option value="USER">Guest / User</option>
                <option value="OWNER">Hotel Owner</option>
              </select>
            </div>
          </div>
          <div className="form-group">
            <label>Password</label>
            <input type="password" placeholder="Min 6 characters" required minLength={6}
              value={form.password} onChange={e => setForm({...form, password: e.target.value})} />
          </div>
          <button type="submit" className="btn-primary btn-full" disabled={loading}>
            {loading ? 'Creating Account...' : 'Create Account'}
          </button>
        </form>
        <p className="auth-footer">
          Already have an account? <Link to="/login">Sign in</Link>
        </p>
      </div>
    </div>
  );
}
