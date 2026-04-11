import { useState, useEffect } from 'react';
import * as api from '../api';

export default function MyBookingsPage() {
  const [bookings, setBookings] = useState([]);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    fetchBookings();
  }, []);

  const fetchBookings = async () => {
    try {
      const res = await api.getMyBookings();
      setBookings(res.data);
    } catch (err) {
      console.error(err);
    } finally {
      setLoading(false);
    }
  };

  const handleCancel = async (id) => {
    if (!window.confirm('Are you sure you want to cancel this booking?')) return;
    try {
      await api.cancelBooking(id);
      fetchBookings();
    } catch (err) {
      alert(err.response?.data?.error || 'Failed to cancel');
    }
  };

  const getStatusClass = (status) => {
    switch (status) {
      case 'CONFIRMED': return 'status-confirmed';
      case 'CANCELLED': return 'status-cancelled';
      case 'COMPLETED': return 'status-completed';
      default: return 'status-pending';
    }
  };

  if (loading) return <div className="loading-screen"><div className="spinner"></div></div>;

  return (
    <div className="my-bookings-page">
      <h1>My Bookings</h1>
      {bookings.length === 0 ? (
        <div className="empty-state">
          <span className="empty-icon">📋</span>
          <h3>No bookings yet</h3>
          <p>Start exploring hotels and make your first booking!</p>
          <a href="/hotels" className="btn-primary">Browse Hotels</a>
        </div>
      ) : (
        <div className="bookings-list">
          {bookings.map(b => (
            <div key={b.id} className="booking-item">
              <div className="booking-item-header">
                <div>
                  <h3>{b.hotelName}</h3>
                  <p className="booking-room">{b.roomCategoryName}</p>
                </div>
                <span className={`status-badge ${getStatusClass(b.status)}`}>{b.status}</span>
              </div>
              <div className="booking-item-details">
                <div className="booking-detail">
                  <span className="detail-label">Guest</span>
                  <span>{b.guestName}</span>
                </div>
                <div className="booking-detail">
                  <span className="detail-label">Check-in</span>
                  <span>{new Date(b.checkIn).toLocaleDateString()}</span>
                </div>
                <div className="booking-detail">
                  <span className="detail-label">Check-out</span>
                  <span>{new Date(b.checkOut).toLocaleDateString()}</span>
                </div>
                <div className="booking-detail">
                  <span className="detail-label">Persons</span>
                  <span>{b.numPersons}</span>
                </div>
                <div className="booking-detail">
                  <span className="detail-label">Total</span>
                  <span className="booking-price">₹{b.totalPrice?.toLocaleString()}</span>
                </div>
              </div>
              {b.status === 'CONFIRMED' && (
                <button className="btn-danger btn-sm" onClick={() => handleCancel(b.id)}>
                  Cancel Booking
                </button>
              )}
            </div>
          ))}
        </div>
      )}
    </div>
  );
}
