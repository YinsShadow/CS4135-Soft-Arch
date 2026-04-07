import React from 'react';
import { BrowserRouter as Router, Routes, Route, Link } from 'react-router-dom';
import { useAuth } from './context/AuthContext';
import PublicRoute from './components/PublicRoute';
import ProtectedRoute from './components/ProtectedRoute';
import AdminDashboard from './pages/AdminDashboard';
import Login from './pages/Login';
import Register from './pages/Register';
import BookList from './components/BookList';
import MyBorrowings from './components/MyBorrowings';
import MyFines from './components/MyFines';
import './App.css';

const Navbar = () => {
  const { user, logout } = useAuth();

  if (!user) return null;

  return (
    <nav className="nav">
      <div className="nav-left">
        <h2 className="logo">E-Library</h2>
      </div>

      <div className="nav-center">
        <Link to="/" className="nav-link">Books</Link>
        <Link to="/borrowings" className="nav-link">My Borrowings</Link>
        <Link to="/fines" className="nav-link">My Fines</Link>

        {user.role === "ADMIN" && (
          <Link to="/admin" className="nav-link">Admin Dashboard</Link>
        )}

      </div>

      <div className="nav-right">
        <button onClick={logout} className="logout-btn">Logout</button>
      </div>
    </nav>
  );
};

function App() {
  return (
    <Router>
      <Navbar />
      <Routes>
        <Route 
        path="/login" 
        element={
          <PublicRoute>
          <Login />
          </PublicRoute>
        } />
        <Route 
        path="/register" 
        element={
          <PublicRoute>
          <Register />
          </PublicRoute>
        } />
        <Route
          path="/"
          element={
            <ProtectedRoute>
              <BookList />
            </ProtectedRoute>
          }
        />
        <Route
          path="/borrowings"
          element={
            <ProtectedRoute>
              <MyBorrowings />
            </ProtectedRoute>
          }
        />
        <Route
          path="/fines"
          element={
            <ProtectedRoute>
              <MyFines />
            </ProtectedRoute>
          }
        />
        <Route
          path="/admin"
          element={
            <ProtectedRoute adminOnly={true}>
              <AdminDashboard />
            </ProtectedRoute>
          }
        />
      </Routes>
    </Router>
  );
}

export default App;