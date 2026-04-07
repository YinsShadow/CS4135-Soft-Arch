import React, { useState, useEffect } from 'react';
import { bookApi } from '../api';
import { useAuth } from '../context/AuthContext'; // 🔹 1. Import Auth Context
import './MyBorrowings.css';

const MyBorrowings = () => {
    const [borrowings, setBorrowings] = useState([]);
    const { user } = useAuth(); // 🔹 2. Get the logged-in user

    useEffect(() => {
        // Only fetch if a user is actually logged in
        if (user) {
            fetchBorrowings();
        }
    }, [user]);

    const fetchBorrowings = async () => {
        try {
            //3. Pass the userId as a query parameter so the backend knows whose books to fetch
            const response = await bookApi.get(`/borrow/me?userId=${user.userId}`);
            setBorrowings(response.data);
        } catch (error) {
            console.error('Failed to fetch borrowings:', error);
        }
    };

    const returnBook = async (borrowId) => {
        try {
            //4. Send both the userId and borrowId in the body to match BookController
            await bookApi.post('/borrow/return', {
                userId: user.userId,
                borrowId: borrowId
            });
            fetchBorrowings(); // Refresh the list after returning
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
                            <p><strong>Book:</strong> {b.bookTitle}</p>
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