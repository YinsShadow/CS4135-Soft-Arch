import React, { useState, useEffect } from 'react';
import { bookApi } from '../api';
import './MyBorrowings.css';

const MyBorrowings = () => {
  const [borrowings, setBorrowings] = useState([]);

  useEffect(() => {
    fetchBorrowings();
  }, []);

  const fetchBorrowings = async () => {
    try {
      const response = await bookApi.get('/borrow/me');
      setBorrowings(response.data);
    } catch (error) {
      console.error('Failed to fetch borrowings:', error);
    }
  };

  const returnBook = async (borrowId) => {
    try {
      await bookApi.post(`/borrow/${borrowId}/return`);
      fetchBorrowings(); // refresh
    } catch (error) {
      alert(error.response?.data || 'Could not return book');
    }
  };

  return (
    <div className="borrowings-container">
      <h2>My Borrowings</h2>
      {borrowings.length === 0 ? (
        <p>No active borrowings.</p>
      ) : (
        <div className="borrowings-grid">
          {borrowings.map((b) => (
            <div className="borrow-card" key={b.borrowId}>
              <p><strong>Book ID:</strong> {b.bookId}</p>
              <p><strong>Due:</strong> {b.dueDate}</p>
              <p><strong>Status:</strong> {b.status}</p>
              {b.status === 'ACTIVE' && (
                <button onClick={() => returnBook(b.borrowId)}>Return</button>
              )}
            </div>
          ))}
        </div>
      )}
    </div>
  );
};

export default MyBorrowings;