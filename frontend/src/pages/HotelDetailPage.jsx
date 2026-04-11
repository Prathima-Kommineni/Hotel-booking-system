import { useState, useEffect } from 'react';
import { useParams, useNavigate } from 'react-router-dom';
import { useAuth } from '../AuthContext';
import * as api from '../api';

export default function HotelDetailPage() {
  const { id } = useParams();
  const { user } = useAuth();
  const navigate = useNavigate();
  const [hotel, setHotel] = useState(null);
  const [loading, setLoading] = useState(true);
  const [reviewForm, setReviewForm] = useState({ rating: 5, comment: '' });
  const [submittingReview, setSubmittingReview] = useState(false);
  const [showReviewForm, setShowReviewForm] = useState(false);

  useEffect(() => {
    fetchHotel();
  }, [id]);

  const fetchHotel = async () => {
    setLoading(true);
    try {
      const res = await api.getHotel(id);
      setHotel(res.data);
    } catch (err) {
      console.error(err);
    } finally {
      setLoading(false);
    }
  };

  const handleBookNow = (roomId) => {
    if (!user) {
      navigate('/login');
      return;
    }
    navigate(`/book/${id}/${roomId}`);
  };

  const handleReview = async (e) => {
    e.preventDefault();
    if (!user) { navigate('/login'); return; }
    setSubmittingReview(true);
    try {
      await api.createReview({ hotelId: Number(id), ...reviewForm });
      setReviewForm({ rating: 5, comment: '' });
      setShowReviewForm(false);
      fetchHotel();
    } catch (err) {
      alert(err.response?.data?.error || 'Failed to submit review');
    } finally {
      setSubmittingReview(false);
    }
  };

  const renderStars = (rating) => {
    return Array.from({ length: 5 }, (_, i) => (
      <span key={i} className={`star ${i < Math.round(rating) ? 'filled' : ''}`}>★</span>
    ));
  };

  if (loading) return <div className="loading-screen"><div className="spinner"></div></div>;
  if (!hotel) return <div className="empty-state"><h3>Hotel not found</h3></div>;

  return (
    <div className="hotel-detail-page">
      {/* Hero */}
      <div className="detail-hero">
        <img src={hotel.imageUrl || 'https://images.unsplash.com/photo-1566073771259-6a8506099945?w=1200'}
          alt={hotel.name} className="detail-hero-img" />
        <div className="detail-hero-overlay">
          <div className="detail-hero-content">
            <h1>{hotel.name}</h1>
            <p className="detail-location">📍 {hotel.location}</p>
            <div className="detail-rating">
              {renderStars(hotel.rating)}
              <span className="rating-value">{hotel.rating?.toFixed(1) || 'New'}</span>
              <span className="review-count">({hotel.reviews?.length || 0} reviews)</span>
            </div>
          </div>
        </div>
      </div>

      <div className="detail-body">
        {/* Description */}
        <section className="detail-section">
          <h2>About This Hotel</h2>
          <p className="detail-description">{hotel.description}</p>
        </section>

        {/* Amenities */}
        {hotel.amenities?.length > 0 && (
          <section className="detail-section">
            <h2>Amenities & Facilities</h2>
            <div className="amenities-grid">
              {hotel.amenities.map(a => (
                <div key={a.id} className="amenity-chip">
                  <span className="amenity-icon">✓</span>
                  <span>{a.name}</span>
                </div>
              ))}
            </div>
          </section>
        )}

        {/* Room Categories */}
        <section className="detail-section">
          <h2>Room Categories & Pricing</h2>
          <div className="rooms-grid">
            {hotel.roomCategories?.map(room => (
              <div key={room.id} className="room-card">
                <div className="room-card-img-wrapper">
                  <img src={room.images?.split(',')[0] || 'https://images.unsplash.com/photo-1631049307264-da0ec9d70304?w=500'}
                    alt={room.name} className="room-card-img" />
                  <span className={`ac-badge ${room.acType === 'AC' ? 'ac' : 'non-ac'}`}>
                    {room.acType === 'AC' ? '❄️ AC' : '🌀 Non-AC'}
                  </span>
                </div>
                <div className="room-card-body">
                  <h3>{room.name}</h3>
                  <p className="room-desc">{room.description}</p>
                  <div className="room-details">
                    <span>👥 Max {room.maxPersons} persons</span>
                    <span className={`avail ${room.availableRooms > 0 ? 'available' : 'unavailable'}`}>
                      {room.availableRooms > 0 ? `${room.availableRooms} rooms left` : 'Sold Out'}
                    </span>
                  </div>
                  <div className="room-card-footer">
                    <div className="room-price">
                      <span className="price-amount">₹{room.pricePerNight?.toLocaleString()}</span>
                      <span className="price-unit">/night</span>
                    </div>
                    <button
                      className="btn-primary btn-book"
                      disabled={room.availableRooms <= 0}
                      onClick={() => handleBookNow(room.id)}>
                      {room.availableRooms > 0 ? 'Book Now' : 'Sold Out'}
                    </button>
                  </div>
                </div>
              </div>
            ))}
          </div>
        </section>

        {/* Reviews */}
        <section className="detail-section">
          <div className="reviews-header">
            <h2>Guest Reviews</h2>
            {user && (
              <button className="btn-secondary" onClick={() => setShowReviewForm(!showReviewForm)}>
                {showReviewForm ? 'Cancel' : '✍️ Write a Review'}
              </button>
            )}
          </div>

          {showReviewForm && (
            <form onSubmit={handleReview} className="review-form">
              <div className="form-group">
                <label>Rating</label>
                <div className="star-selector">
                  {[1, 2, 3, 4, 5].map(s => (
                    <span key={s} className={`star-select ${s <= reviewForm.rating ? 'active' : ''}`}
                      onClick={() => setReviewForm({ ...reviewForm, rating: s })}>★</span>
                  ))}
                </div>
              </div>
              <div className="form-group">
                <label>Your Review</label>
                <textarea placeholder="Share your experience..." rows={4}
                  value={reviewForm.comment}
                  onChange={e => setReviewForm({ ...reviewForm, comment: e.target.value })} />
              </div>
              <button type="submit" className="btn-primary" disabled={submittingReview}>
                {submittingReview ? 'Submitting...' : 'Submit Review'}
              </button>
            </form>
          )}

          {hotel.reviews?.length > 0 ? (
            <div className="reviews-list">
              {hotel.reviews.map(r => (
                <div key={r.id} className="review-card">
                  <div className="review-card-header">
                    <div className="review-user">
                      <div className="review-avatar">{r.userName?.charAt(0)}</div>
                      <div>
                        <strong>{r.userName}</strong>
                        <span className="review-date">{r.createdAt ? new Date(r.createdAt).toLocaleDateString() : ''}</span>
                      </div>
                    </div>
                    <div className="review-stars">{renderStars(r.rating)}</div>
                  </div>
                  <p className="review-comment">{r.comment}</p>
                </div>
              ))}
            </div>
          ) : (
            <p className="no-reviews">No reviews yet. Be the first to review!</p>
          )}
        </section>
      </div>
    </div>
  );
}
