import { useState, useEffect } from 'react';
import { useSearchParams, useNavigate } from 'react-router-dom';
import * as api from '../api';

export default function HotelsPage() {
  const [hotels, setHotels] = useState([]);
  const [loading, setLoading] = useState(true);
  const [searchParams] = useSearchParams();
  const navigate = useNavigate();

  const [filters, setFilters] = useState({
    location: searchParams.get('location') || '',
    minPrice: '',
    maxPrice: '',
    minRating: '',
    persons: '',
    category: '',
    acType: '',
  });

  useEffect(() => {
    fetchHotels();
  }, []);

  useEffect(() => {
    const loc = searchParams.get('location');
    if (loc) {
      setFilters(f => ({ ...f, location: loc }));
      fetchHotels({ location: loc });
    }
  }, [searchParams]);

  const fetchHotels = async (customFilters) => {
    setLoading(true);
    try {
      const params = {};
      const f = customFilters || filters;
      if (f.location) params.location = f.location;
      if (f.minPrice) params.minPrice = f.minPrice;
      if (f.maxPrice) params.maxPrice = f.maxPrice;
      if (f.minRating) params.minRating = f.minRating;
      if (f.persons) params.persons = f.persons;
      if (f.category) params.category = f.category;
      if (f.acType) params.acType = f.acType;

      const res = await api.getHotels(params);
      setHotels(res.data);
    } catch (err) {
      console.error(err);
    } finally {
      setLoading(false);
    }
  };

  const handleFilter = (e) => {
    e.preventDefault();
    fetchHotels();
  };

  const clearFilters = () => {
    setFilters({ location: '', minPrice: '', maxPrice: '', minRating: '', persons: '', category: '', acType: '' });
    fetchHotels({ location: '', minPrice: '', maxPrice: '', minRating: '', persons: '', category: '', acType: '' });
  };

  const renderStars = (rating) => {
    const stars = [];
    for (let i = 1; i <= 5; i++) {
      stars.push(<span key={i} className={`star ${i <= Math.round(rating || 0) ? 'filled' : ''}`}>★</span>);
    }
    return stars;
  };

  return (
    <div className="hotels-page">
      {/* Filter Sidebar */}
      <aside className="filter-sidebar">
        <div className="filter-header">
          <h3>🔍 Filters</h3>
          <button className="btn-clear" onClick={clearFilters}>Clear All</button>
        </div>
        <form onSubmit={handleFilter} className="filter-form">
          <div className="filter-group">
            <label>Location</label>
            <input type="text" placeholder="City or area"
              value={filters.location} onChange={e => setFilters({...filters, location: e.target.value})} />
          </div>
          <div className="filter-group">
            <label>Price Range (₹/night)</label>
            <div className="filter-row">
              <input type="number" placeholder="Min"
                value={filters.minPrice} onChange={e => setFilters({...filters, minPrice: e.target.value})} />
              <input type="number" placeholder="Max"
                value={filters.maxPrice} onChange={e => setFilters({...filters, maxPrice: e.target.value})} />
            </div>
          </div>
          <div className="filter-group">
            <label>Min Rating</label>
            <select value={filters.minRating} onChange={e => setFilters({...filters, minRating: e.target.value})}>
              <option value="">Any</option>
              <option value="3">3+ Stars</option>
              <option value="4">4+ Stars</option>
              <option value="4.5">4.5+ Stars</option>
            </select>
          </div>
          <div className="filter-group">
            <label>Number of Persons</label>
            <select value={filters.persons} onChange={e => setFilters({...filters, persons: e.target.value})}>
              <option value="">Any</option>
              <option value="1">1</option>
              <option value="2">2</option>
              <option value="3">3</option>
              <option value="4">4+</option>
            </select>
          </div>
          <div className="filter-group">
            <label>Room Category</label>
            <select value={filters.category} onChange={e => setFilters({...filters, category: e.target.value})}>
              <option value="">All Categories</option>
              <option value="Standard">Standard</option>
              <option value="Deluxe">Deluxe</option>
              <option value="Royal Suite">Royal Suite</option>
            </select>
          </div>
          <div className="filter-group">
            <label>AC Type</label>
            <select value={filters.acType} onChange={e => setFilters({...filters, acType: e.target.value})}>
              <option value="">Any</option>
              <option value="AC">AC</option>
              <option value="NON_AC">Non-AC</option>
            </select>
          </div>
          <button type="submit" className="btn-primary btn-full">Apply Filters</button>
        </form>
      </aside>

      {/* Hotel Listing */}
      <div className="hotels-content">
        <div className="hotels-header">
          <h1>Available Hotels</h1>
          <p>{hotels.length} hotel{hotels.length !== 1 ? 's' : ''} found</p>
        </div>

        {loading ? (
          <div className="loading-container"><div className="spinner"></div><p>Loading hotels...</p></div>
        ) : hotels.length === 0 ? (
          <div className="empty-state">
            <span className="empty-icon">🏨</span>
            <h3>No hotels found</h3>
            <p>Try adjusting your filters or search for a different location.</p>
            <button className="btn-primary" onClick={clearFilters}>Clear Filters</button>
          </div>
        ) : (
          <div className="hotels-grid">
            {hotels.map(hotel => (
              <div key={hotel.id} className="hotel-card" onClick={() => navigate(`/hotels/${hotel.id}`)}>
                <div className="hotel-card-img-wrapper">
                  <img src={hotel.imageUrl || 'https://images.unsplash.com/photo-1566073771259-6a8506099945?w=600'}
                    alt={hotel.name} className="hotel-card-img" />
                  <div className="hotel-card-badge">
                    <span className="rating-badge">⭐ {hotel.rating?.toFixed(1) || 'New'}</span>
                  </div>
                </div>
                <div className="hotel-card-body">
                  <h3 className="hotel-card-name">{hotel.name}</h3>
                  <p className="hotel-card-location">📍 {hotel.location}</p>
                  <p className="hotel-card-desc">{hotel.description?.substring(0, 100)}...</p>
                  <div className="hotel-card-footer">
                    <span className="hotel-card-price">View Details →</span>
                  </div>
                </div>
              </div>
            ))}
          </div>
        )}
      </div>
    </div>
  );
}
