import { useNavigate } from 'react-router-dom';
import { useState } from 'react';

export default function LandingPage() {
  const [search, setSearch] = useState('');
  const navigate = useNavigate();

  const handleSearch = (e) => {
    e.preventDefault();
    navigate(`/hotels?location=${encodeURIComponent(search)}`);
  };

  const destinations = [
    { name: 'Mumbai', img: 'https://images.unsplash.com/photo-1570168007204-dfb528c6958f?w=400', hotels: 12 },
    { name: 'Goa', img: 'https://images.unsplash.com/photo-1512343879784-a960bf40e7f2?w=400', hotels: 18 },
    { name: 'Jaipur', img: 'https://images.unsplash.com/photo-1477587458883-47145ed94245?w=400', hotels: 10 },
    { name: 'Kerala', img: 'https://images.unsplash.com/photo-1602216056096-3b40cc0c9944?w=400', hotels: 15 },
    { name: 'Manali', img: 'https://images.unsplash.com/photo-1626621341517-bbf3d9990a23?w=400', hotels: 8 },
    { name: 'Ooty', img: 'https://images.unsplash.com/photo-1585409677983-0f6c41ca9c3b?w=400', hotels: 7 },
  ];

  return (
    <div className="landing-page">
      {/* Hero */}
      <section className="hero">
        <div className="hero-overlay"></div>
        <div className="hero-content">
          <h1 className="hero-title">
            Discover Your Perfect <span className="gradient-text">Stay</span>
          </h1>
          <p className="hero-subtitle">
            Browse luxury hotels, compare rooms, and book your dream getaway — all in one place.
          </p>
          <form onSubmit={handleSearch} className="hero-search">
            <div className="search-input-wrapper">
              <span className="search-icon">📍</span>
              <input
                type="text"
                placeholder="Where do you want to go?"
                value={search}
                onChange={e => setSearch(e.target.value)}
                className="search-input"
              />
            </div>
            <button type="submit" className="btn-search">Search Hotels</button>
          </form>
          <div className="hero-stats">
            <div className="stat"><span className="stat-number">500+</span><span className="stat-label">Hotels</span></div>
            <div className="stat"><span className="stat-number">50K+</span><span className="stat-label">Happy Guests</span></div>
            <div className="stat"><span className="stat-number">100+</span><span className="stat-label">Destinations</span></div>
          </div>
        </div>
      </section>

      {/* Destinations */}
      <section className="section destinations-section">
        <h2 className="section-title">Popular Destinations</h2>
        <p className="section-subtitle">Explore the most sought-after locations across India</p>
        <div className="destinations-grid">
          {destinations.map(d => (
            <div key={d.name} className="destination-card"
              onClick={() => navigate(`/hotels?location=${d.name}`)}>
              <img src={d.img} alt={d.name} className="destination-img" />
              <div className="destination-overlay">
                <h3>{d.name}</h3>
                <p>{d.hotels} Hotels</p>
              </div>
            </div>
          ))}
        </div>
      </section>

      {/* Features */}
      <section className="section features-section">
        <h2 className="section-title">Why Choose StayEase?</h2>
        <div className="features-grid">
          <div className="feature-card">
            <div className="feature-icon">🔍</div>
            <h3>Smart Search</h3>
            <p>Filter by location, price, rating, room type, amenities, and more.</p>
          </div>
          <div className="feature-card">
            <div className="feature-icon">💰</div>
            <h3>Best Prices</h3>
            <p>Compare room categories and find the perfect deal for your budget.</p>
          </div>
          <div className="feature-card">
            <div className="feature-icon">🔒</div>
            <h3>Secure Booking</h3>
            <p>Book with confidence through our secure, verified payment system.</p>
          </div>
          <div className="feature-card">
            <div className="feature-icon">⭐</div>
            <h3>Real Reviews</h3>
            <p>Read genuine feedback from verified guests before you book.</p>
          </div>
        </div>
      </section>

      {/* Footer */}
      <footer className="footer">
        <div className="footer-content">
          <div className="footer-brand">
            <span className="logo-icon">🏨</span>
            <span className="logo-text">StayEase</span>
            <p>Your trusted partner for hotel bookings across India.</p>
          </div>
          <div className="footer-links">
            <h4>Quick Links</h4>
            <a href="/hotels">Browse Hotels</a>
            <a href="/register">Register</a>
            <a href="/login">Login</a>
          </div>
          <div className="footer-links">
            <h4>Support</h4>
            <a href="#">Help Center</a>
            <a href="#">Contact Us</a>
            <a href="#">Terms of Service</a>
          </div>
        </div>
        <div className="footer-bottom">
          <p>© 2026 StayEase. All rights reserved.</p>
        </div>
      </footer>
    </div>
  );
}
