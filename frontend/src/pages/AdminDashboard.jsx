import { useState, useEffect } from 'react';
import * as api from '../api';

export default function AdminDashboard() {
  const [stats, setStats] = useState({});
  const [users, setUsers] = useState([]);
  const [bookings, setBookings] = useState([]);
  const [activeTab, setActiveTab] = useState('stats');
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    fetchData();
  }, []);

  const fetchData = async () => {
    try {
      const [statsRes, usersRes, bookingsRes] = await Promise.all([
        api.getAdminStats(),
        api.getAdminUsers(),
        api.getAdminBookings(),
      ]);
      setStats(statsRes.data);
      setUsers(usersRes.data);
      setBookings(bookingsRes.data);
    } catch (err) {
      console.error(err);
    } finally {
      setLoading(false);
    }
  };

  const handleDeleteUser = async (id) => {
    if (!window.confirm('Delete this user?')) return;
    try {
      await api.deleteUser(id);
      setUsers(users.filter(u => u.id !== id));
    } catch (err) {
      alert('Failed to delete user');
    }
  };

  if (loading) return <div className="loading-screen"><div className="spinner"></div></div>;

  return (
    <div className="dashboard-page">
      <h1>Admin Dashboard</h1>

      {/* Stats Cards */}
      <div className="stats-grid">
        <div className="stat-card"><span className="stat-icon">👥</span><span className="stat-value">{stats.totalUsers}</span><span className="stat-title">Total Users</span></div>
        <div className="stat-card"><span className="stat-icon">🏨</span><span className="stat-value">{stats.totalHotels}</span><span className="stat-title">Total Hotels</span></div>
        <div className="stat-card"><span className="stat-icon">📋</span><span className="stat-value">{stats.totalBookings}</span><span className="stat-title">Total Bookings</span></div>
        <div className="stat-card stat-confirmed"><span className="stat-icon">✅</span><span className="stat-value">{stats.confirmedBookings}</span><span className="stat-title">Confirmed</span></div>
        <div className="stat-card stat-cancelled"><span className="stat-icon">❌</span><span className="stat-value">{stats.cancelledBookings}</span><span className="stat-title">Cancelled</span></div>
      </div>

      {/* Tabs */}
      <div className="dashboard-tabs">
        <button className={`tab ${activeTab === 'stats' ? 'active' : ''}`} onClick={() => setActiveTab('stats')}>Overview</button>
        <button className={`tab ${activeTab === 'users' ? 'active' : ''}`} onClick={() => setActiveTab('users')}>Users</button>
        <button className={`tab ${activeTab === 'bookings' ? 'active' : ''}`} onClick={() => setActiveTab('bookings')}>Bookings</button>
      </div>

      {activeTab === 'users' && (
        <div className="table-wrapper">
          <table className="data-table">
            <thead>
              <tr><th>Name</th><th>Email</th><th>Mobile</th><th>Role</th><th>Actions</th></tr>
            </thead>
            <tbody>
              {users.map(u => (
                <tr key={u.id}>
                  <td>{u.name}</td>
                  <td>{u.email}</td>
                  <td>{u.mobile}</td>
                  <td><span className={`role-badge role-${u.role.toLowerCase()}`}>{u.role}</span></td>
                  <td><button className="btn-danger btn-sm" onClick={() => handleDeleteUser(u.id)}>Delete</button></td>
                </tr>
              ))}
            </tbody>
          </table>
        </div>
      )}

      {activeTab === 'bookings' && (
        <div className="table-wrapper">
          <table className="data-table">
            <thead>
              <tr><th>Guest</th><th>Hotel</th><th>Room</th><th>Check-in</th><th>Check-out</th><th>Amount</th><th>Status</th></tr>
            </thead>
            <tbody>
              {bookings.map(b => (
                <tr key={b.id}>
                  <td>{b.guestName}</td>
                  <td>{b.hotelName}</td>
                  <td>{b.roomCategory}</td>
                  <td>{b.checkIn}</td>
                  <td>{b.checkOut}</td>
                  <td>₹{b.totalPrice?.toLocaleString()}</td>
                  <td><span className={`status-badge status-${b.status.toLowerCase()}`}>{b.status}</span></td>
                </tr>
              ))}
            </tbody>
          </table>
        </div>
      )}

      {activeTab === 'stats' && (
        <div className="overview-section">
          <h3>Quick Summary</h3>
          <p>Welcome to the admin dashboard. Use the tabs above to manage users and view bookings.</p>
          <div className="overview-grid">
            <div className="overview-card">
              <h4>Recent Users</h4>
              {users.slice(0, 5).map(u => (
                <div key={u.id} className="overview-item">
                  <span>{u.name}</span>
                  <span className={`role-badge role-${u.role.toLowerCase()}`}>{u.role}</span>
                </div>
              ))}
            </div>
            <div className="overview-card">
              <h4>Recent Bookings</h4>
              {bookings.slice(0, 5).map(b => (
                <div key={b.id} className="overview-item">
                  <span>{b.guestName} - {b.hotelName}</span>
                  <span>₹{b.totalPrice?.toLocaleString()}</span>
                </div>
              ))}
            </div>
          </div>
        </div>
      )}
    </div>
  );
}
