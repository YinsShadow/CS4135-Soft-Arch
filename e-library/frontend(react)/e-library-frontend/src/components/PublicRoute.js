import React from 'react';
import { Navigate } from 'react-router-dom';
import { useAuth } from '../context/AuthContext';

const PublicRoute = ({ children }) => {
  const { user } = useAuth();

  // If user is logged in, redirect to home (or dashboard)
  if (user) {
    // You could also check for admin and redirect differently if you want
    return <Navigate to={user.role === "ADMIN" ? "/admin" : "/"} />;
  }

  return children;
};

export default PublicRoute;