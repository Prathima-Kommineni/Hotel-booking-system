import { useState, useEffect } from 'react';
import { useParams, useNavigate } from 'react-router-dom';
import { useAuth } from '../AuthContext';
import * as api from '../api';

export default function BookingPage() {
  const { hotelId, roomId } = useParams();
  const { user } = useAuth();
  const navigate = useNavigate();
  const [hotel, setHotel] = useState(null);
  const [room, setRoom] = useState(null);
  const [loading, setLoading] = useState(true);
  const [submitting, setSubmitting] = useState(false);
  const [totalPrice, setTotalPrice] = useState(0);
  const [form, setForm] = useState({
    guestName: user?.name || '',
    email: user?.email || '',
    phone: '',
    checkIn: '',
    checkOut: '',
    numPersons: 1,
  });

  useEffect(() => {
    fetchData();
  }, [hotelId, roomId]);

  useEffect(() => {
    if (room && form.checkIn && form.checkOut) {
      const start = new Date(form.checkIn);
      const end = new Date(form.checkOut);
      const nights = Math.ceil((end - start) / (1000 * 60 * 60 * 24));
      if (nights > 0) {
        setTotalPrice(room.pricePerNight * nights);
      } else {
        setTotalPrice(0);
      }
    }
  }, [form.checkIn, form.checkOut, room]);

  const fetchData = async () => {
    try {
      const res = await api.getHotel(hotelId);
      setHotel(res.data);
      const r = res.data.roomCategories?.find(rc => rc.id === Number(roomId));
      setRoom(r);
    } catch (err) {
      console.error(err);
    } finally {
      setLoading(false);
    }
  };

  const handleSubmit = async (e) => {
    e.preventDefault();
    if (totalPrice <= 0) {
      alert('Please select valid check-in and check-out dates');
      return;
    }
    if (form.numPersons > room.maxPersons) {
      alert(`Maximum ${room.maxPersons} persons allowed for this room`);
      return;
    }
    setSubmitting(true);
    try {
      await api.createBooking({
        hotelId: Number(hotelId),
        roomCategoryId: Number(roomId),
        ...form,
        numPersons: Number(form.numPersons),
      });
      alert('🎉 Booking confirmed! Check your bookings for details.');
      navigate('/my-bookings');
    } catch (err) {
      alert(err.response?.data?.error || 'Booking failed');
    } finally {
      setSubmitting(false);
    }
  };

  const today = new Date().toISOString().split('T')[0];

  if (loading) return <div className="loading-screen"><div className="spinner"></div></div>;
  if (!hotel || !room) return <div className="empty-state"><h3>Room not found</h3></div>;

  const nights = form.checkIn && form.checkOut
    ? Math.max(0, Math.ceil((new Date(form.checkOut) - new Date(form.checkIn)) / (1000 * 60 * 60 * 24)))
    : 0;

  return (
    <div className="booking-page">
      <div className="booking-container">
        {/* Booking Form */}
        <div className="booking-form-section">
          <h1>Complete Your Booking</h1>
          <div className="booking-hotel-info">
            <h3>{hotel.name}</h3>
            <p>📍 {hotel.location} · {room.name} · {room.acType === 'AC' ? '❄️ AC' : '🌀 Non-AC'}</p>
          </div>

          <form onSubmit={handleSubmit} className="booking-form">
            <div className="form-group">
              <label>Guest Name *</label>
              <input type="text" required placeholder="Full name as per ID"
                value={form.guestName} onChange={e => setForm({...form, guestName: e.target.value})} />
            </div>
            <div className="form-row">
              <div className="form-group">
                <label>Email *</label>
                <input type="email" required placeholder="your@email.com"
                  value={form.email} onChange={e => setForm({...form, email: e.target.value})} />
              </div>
              <div className="form-group">
                <label>Phone Number *</label>
                <input type="tel" required placeholder="10-digit number"
                  value={form.phone} onChange={e => setForm({...form, phone: e.target.value})} />
              </div>
            </div>
            <div className="form-row">
              <div className="form-group">
                <label>Check-in Date *</label>
                <input type="date" required min={today}
                  value={form.checkIn} onChange={e => setForm({...form, checkIn: e.target.value})} />
              </div>
              <div className="form-group">
                <label>Check-out Date *</label>
                <input type="date" required min={form.checkIn || today}
                  value={form.checkOut} onChange={e => setForm({...form, checkOut: e.target.value})} />
              </div>
            </div>
            <div className="form-group">
              <label>Number of Persons * (Max: {room.maxPersons})</label>
              <select required value={form.numPersons}
                onChange={e => setForm({...form, numPersons: e.target.value})}>
                {Array.from({ length: room.maxPersons }, (_, i) => (
                  <option key={i + 1} value={i + 1}>{i + 1}</option>
                ))}
              </select>
            </div>

            <button type="submit" className="btn-primary btn-full btn-lg" disabled={submitting || totalPrice <= 0}>
              {submitting ? 'Processing...' : `Confirm Booking · ₹${totalPrice.toLocaleString()}`}
            </button>
          </form>
        </div>

        {/* Price Summary */}
        <div className="booking-summary">
          <div className="summary-card">
            <img src={room.images?.split(',')[0] || 'https://images.unsplash.com/photo-1631049307264-da0ec9d70304?w=400'}
              alt={room.name} className="summary-img" />
            <h3>{room.name}</h3>
            <p className="summary-hotel">{hotel.name}</p>

            <div className="summary-divider"></div>

            <div className="summary-row">
              <span>Room Rate</span>
              <span>₹{room.pricePerNight?.toLocaleString()} / night</span>
            </div>
            <div className="summary-row">
              <span>AC Type</span>
              <span>{room.acType === 'AC' ? '❄️ AC' : '🌀 Non-AC'}</span>
            </div>
            <div className="summary-row">
              <span>Max Persons</span>
              <span>👥 {room.maxPersons}</span>
            </div>
            {nights > 0 && (
              <div className="summary-row">
                <span>Duration</span>
                <span>{nights} night{nights !== 1 ? 's' : ''}</span>
              </div>
            )}
            <div className="summary-row">
              <span>Availability</span>
              <span className={room.availableRooms > 0 ? 'text-green' : 'text-red'}>
                {room.availableRooms} rooms left
              </span>
            </div>

            <div className="summary-divider"></div>

            <div className="summary-total">
              <span>Total Amount</span>
              <span className="total-price">₹{totalPrice.toLocaleString()}</span>
            </div>
          </div>
        </div>
      </div>
    </div>
  );
}
