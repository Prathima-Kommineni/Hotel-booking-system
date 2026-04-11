import { Link, useNavigate } from 'react-router-dom';
import { useAuth } from '../AuthContext';
import { useState } from 'react';

export default function Navbar() {
  const { user, logout } = useAuth();
  const navigate = useNavigate();
  const [menuOpen, setMenuOpen] = useState(false);

  const handleLogout = () => {
    logout();
    navigate('/');
    setMenuOpen(false);
  };

  return (
    <nav className="navbar">
      <div className="nav-container">
        <Link to="/" className="nav-logo" onClick={() => setMenuOpen(false)}>
          <span className="logo-icon">🏨</span>
          <span className="logo-text">StayEase</span>
        </Link>

        <button className="nav-toggle" onClick={() => setMenuOpen(!menuOpen)}>
          <span></span><span></span><span></span>
        </button>

        <div className={`nav-links ${menuOpen ? 'active' : ''}`}>
          <Link to="/hotels" className="nav-link" onClick={() => setMenuOpen(false)}>Hotels</Link>

          {user ? (
            <>
              <Link to="/my-bookings" className="nav-link" onClick={() => setMenuOpen(false)}>My Bookings</Link>
              {user.role === 'ADMIN' && (
                <Link to="/admin" className="nav-link" onClick={() => setMenuOpen(false)}>Admin</Link>
              )}
              {(user.role === 'OWNER' || user.role === 'ADMIN') && (
                <Link to="/owner" className="nav-link" onClick={() => setMenuOpen(false)}>Dashboard</Link>
              )}
              <div className="nav-user">
                <span className="nav-user-name">{user.name}</span>
                <span className="nav-role-badge">{user.role}</span>
                <button className="btn-logout" onClick={handleLogout}>Logout</button>
              </div>
            </>
          ) : (
            <div className="nav-auth">
              <Link to="/login" className="btn-nav-login" onClick={() => setMenuOpen(false)}>Login</Link>
              <Link to="/register" className="btn-nav-register" onClick={() => setMenuOpen(false)}>Register</Link>
            </div>
          )}
        </div>
      </div>
    </nav>
  );
}
