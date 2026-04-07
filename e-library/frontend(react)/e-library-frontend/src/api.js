import axios from 'axios';

// Create ONE base axios instance
const createApi = (baseURL) => {
  const instance = axios.create({
    baseURL,
  });

  // Request interceptor (attach JWT)
  instance.interceptors.request.use(
    (config) => {
      const token = localStorage.getItem('token');
      if (token) {
        config.headers.Authorization = `Bearer ${token}`;
      }
      return config;
    },
    (error) => Promise.reject(error)
  );

  // Response interceptor (handle auth errors)
  instance.interceptors.response.use(
    (response) => response,
    (error) => {
      if (error.response && error.response.status === 401) {
        localStorage.removeItem('token');
        window.location.href = '/login';
      }
      return Promise.reject(error);
    }
  );

  return instance;
};

// Create APIs for each service
export const userApi = createApi('http://localhost:8081');
export const bookApi = createApi('http://localhost:8082');
export const paymentApi = createApi('http://localhost:8083');