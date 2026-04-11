import { useState, useEffect } from 'react';
import { useAuth } from '../AuthContext';
import * as api from '../api';

export default function OwnerDashboard() {
  const { user } = useAuth();
  const [hotels, setHotels] = useState([]);
  const [selectedHotel, setSelectedHotel] = useState(null);
  const [bookings, setBookings] = useState([]);
  const [loading, setLoading] = useState(true);
  const [showForm, setShowForm] = useState(false);
  const [hotelForm, setHotelForm] = useState({ name: '', location: '', description: '', imageUrl: '' });
  const [roomForm, setRoomForm] = useState({ name: 'Standard', acType: 'AC', pricePerNight: '', maxPersons: 2, totalRooms: '', images: '', description: '' });
  const [showRoomForm, setShowRoomForm] = useState(false);

  useEffect(() => { fetchHotels(); }, []);

  const fetchHotels = async () => {
    try {
      const res = await api.getOwnerHotels();
      setHotels(res.data);
    } catch (err) { console.error(err); }
    finally { setLoading(false); }
  };

  const fetchBookings = async (hotelId) => {
    try {
      const res = await api.getOwnerBookings(hotelId);
      setBookings(res.data);
      setSelectedHotel(hotelId);
    } catch (err) { console.error(err); }
  };

  const handleCreateHotel = async (e) => {
    e.preventDefault();
    try {
      await api.createHotel(hotelForm);
      setShowForm(false);
      setHotelForm({ name: '', location: '', description: '', imageUrl: '' });
      fetchHotels();
    } catch (err) { alert(err.response?.data?.error || 'Failed to create hotel'); }
  };

  const handleAddRoom = async (e) => {
    e.preventDefault();
    try {
      await api.addRoom(selectedHotel, { ...roomForm, pricePerNight: Number(roomForm.pricePerNight), totalRooms: Number(roomForm.totalRooms), maxPersons: Number(roomForm.maxPersons) });
      setShowRoomForm(false);
      setRoomForm({ name: 'Standard', acType: 'AC', pricePerNight: '', maxPersons: 2, totalRooms: '', images: '', description: '' });
      alert('Room added successfully!');
    } catch (err) { alert(err.response?.data?.error || 'Failed to add room'); }
  };

  if (loading) return <div className="loading-screen"><div className="spinner"></div></div>;

  return (
    <div className="dashboard-page">
      <div className="dashboard-header">
        <h1>Owner Dashboard</h1>
        <button className="btn-primary" onClick={() => setShowForm(!showForm)}>
          {showForm ? 'Cancel' : '+ Add Hotel'}
        </button>
      </div>

      {showForm && (
        <form onSubmit={handleCreateHotel} className="dashboard-form">
          <h3>Add New Hotel</h3>
          <div className="form-row">
            <div className="form-group"><label>Hotel Name</label>
              <input required value={hotelForm.name} onChange={e => setHotelForm({...hotelForm, name: e.target.value})} /></div>
            <div className="form-group"><label>Location</label>
              <input required value={hotelForm.location} onChange={e => setHotelForm({...hotelForm, location: e.target.value})} /></div>
          </div>
          <div className="form-group"><label>Description</label>
            <textarea rows={3} value={hotelForm.description} onChange={e => setHotelForm({...hotelForm, description: e.target.value})} /></div>
          <div className="form-group"><label>Image URL</label>
            <input value={hotelForm.imageUrl} onChange={e => setHotelForm({...hotelForm, imageUrl: e.target.value})} /></div>
          <button type="submit" className="btn-primary">Create Hotel</button>
        </form>
      )}

      <div className="owner-hotels-grid">
        {hotels.length === 0 ? (
          <div className="empty-state"><h3>No hotels yet</h3><p>Click "Add Hotel" to get started.</p></div>
        ) : hotels.map(h => (
          <div key={h.id} className="owner-hotel-card">
            <img src={h.imageUrl || 'https://images.unsplash.com/photo-1566073771259-6a8506099945?w=400'} alt={h.name} />
            <div className="owner-hotel-info">
              <h3>{h.name}</h3>
              <p>📍 {h.location} · ⭐ {h.rating?.toFixed(1) || 'New'}</p>
              <div className="owner-hotel-actions">
                <button className="btn-secondary btn-sm" onClick={() => fetchBookings(h.id)}>View Bookings</button>
                <button className="btn-secondary btn-sm" onClick={() => { setSelectedHotel(h.id); setShowRoomForm(!showRoomForm); }}>Add Room</button>
              </div>
            </div>
          </div>
        ))}
      </div>

      {showRoomForm && selectedHotel && (
        <form onSubmit={handleAddRoom} className="dashboard-form">
          <h3>Add Room Category</h3>
          <div className="form-row">
            <div className="form-group"><label>Category</label>
              <select value={roomForm.name} onChange={e => setRoomForm({...roomForm, name: e.target.value})}>
                <option>Standard</option><option>Deluxe</option><option>Royal Suite</option><option>Premium</option>
              </select></div>
            <div className="form-group"><label>AC Type</label>
              <select value={roomForm.acType} onChange={e => setRoomForm({...roomForm, acType: e.target.value})}>
                <option value="AC">AC</option><option value="NON_AC">Non-AC</option>
              </select></div>
          </div>
          <div className="form-row">
            <div className="form-group"><label>Price/Night (₹)</label>
              <input type="number" required value={roomForm.pricePerNight} onChange={e => setRoomForm({...roomForm, pricePerNight: e.target.value})} /></div>
            <div className="form-group"><label>Max Persons</label>
              <input type="number" required value={roomForm.maxPersons} onChange={e => setRoomForm({...roomForm, maxPersons: e.target.value})} /></div>
            <div className="form-group"><label>Total Rooms</label>
              <input type="number" required value={roomForm.totalRooms} onChange={e => setRoomForm({...roomForm, totalRooms: e.target.value})} /></div>
          </div>
          <div className="form-group"><label>Description</label>
            <textarea rows={2} value={roomForm.description} onChange={e => setRoomForm({...roomForm, description: e.target.value})} /></div>
          <button type="submit" className="btn-primary">Add Room</button>
        </form>
      )}

      {selectedHotel && bookings.length > 0 && (
        <div className="table-wrapper" style={{marginTop:'2rem'}}>
          <h3>Bookings for Selected Hotel</h3>
          <table className="data-table">
            <thead><tr><th>Guest</th><th>Room</th><th>Check-in</th><th>Check-out</th><th>Persons</th><th>Amount</th><th>Status</th></tr></thead>
            <tbody>
              {bookings.map(b => (
                <tr key={b.id}>
                  <td>{b.guestName}</td><td>{b.roomCategory}</td><td>{b.checkIn}</td><td>{b.checkOut}</td>
                  <td>{b.numPersons}</td><td>₹{b.totalPrice?.toLocaleString()}</td>
                  <td><span className={`status-badge status-${b.status.toLowerCase()}`}>{b.status}</span></td>
                </tr>
              ))}
            </tbody>
          </table>
        </div>
      )}
    </div>
  );
}
