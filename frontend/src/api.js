import axios from 'axios';

const API = axios.create({
  baseURL: 'http://localhost:8080/api',
});

API.interceptors.request.use((config) => {
  const token = localStorage.getItem('token');
  if (token) {
    config.headers.Authorization = `Bearer ${token}`;
  }
  return config;
});

// Auth
export const register = (data) => API.post('/auth/register', data);
export const login = (data) => API.post('/auth/login', data);

// Hotels
export const getHotels = (params) => API.get('/hotels', { params });
export const getHotel = (id) => API.get(`/hotels/${id}`);
export const getLocations = () => API.get('/hotels/locations');
export const createHotel = (data) => API.post('/hotels', data);
export const updateHotel = (id, data) => API.put(`/hotels/${id}`, data);
export const deleteHotel = (id) => API.delete(`/hotels/${id}`);

// Rooms
export const getRooms = (hotelId) => API.get(`/rooms/hotel/${hotelId}`);
export const addRoom = (hotelId, data) => API.post(`/rooms/hotel/${hotelId}`, data);
export const updateRoom = (roomId, data) => API.put(`/rooms/${roomId}`, data);
export const deleteRoom = (roomId) => API.delete(`/rooms/${roomId}`);

// Bookings
export const createBooking = (data) => API.post('/bookings/simple', data);
export const getMyBookings = () => API.get('/bookings/my');
export const cancelBooking = (id) => API.put(`/bookings/${id}/cancel`);
export const calculatePrice = (roomCategoryId, checkIn, checkOut) =>
  API.get('/bookings/calculate-price', { params: { roomCategoryId, checkIn, checkOut } });

// Reviews
export const getReviews = (hotelId) => API.get(`/reviews/hotel/${hotelId}`);
export const createReview = (data) => API.post('/reviews', data);

// Admin
export const getAdminUsers = () => API.get('/admin/users');
export const getAdminBookings = () => API.get('/admin/bookings');
export const getAdminStats = () => API.get('/admin/stats');
export const deleteUser = (id) => API.delete(`/admin/users/${id}`);

// Owner
export const getOwnerHotels = () => API.get('/owner/hotels');
export const getOwnerBookings = (hotelId) => API.get(`/owner/bookings/${hotelId}`);

export default API;
