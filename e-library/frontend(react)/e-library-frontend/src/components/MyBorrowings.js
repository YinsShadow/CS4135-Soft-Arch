import React, { useState, useEffect } from 'react';
import { bookApi } from '../api';
import { useAuth } from '../context/AuthContext';
import './MyBorrowings.css';

const MyBorrowings = () => {
    const [borrowings, setBorrowings] = useState([]);
    const { user } = useAuth();

    useEffect(() => {
        if (user) {
            fetchBorrowings();
        }
    }, [user]);

    const fetchBorrowings = async () => {
        try {
            const response = await bookApi.get(`/borrow/me?userId=${user.userId}`);
            setBorrowings(response.data);
        } catch (error) {
            console.error('Failed to fetch borrowings:', error);
        }
    };

    const returnBook = async (borrowId) => {
        try {
            await bookApi.post('/borrow/return', {
                userId: user.userId,
                borrowId: borrowId
            });
            fetchBorrowings();
        } catch (error) {
            alert(error.response?.data || 'Could not return book');
        }
    };

    const activeBorrowings = [...borrowings].reverse().filter(b => b.status === 'ACTIVE');
    const returnedBorrowings = [...borrowings].reverse().filter(b => b.status === 'RETURNED');

    return (
        <div className="borrowings-container">
            <h2>My Borrowings</h2>

            {borrowings.length === 0 ? (
                <p>No borrowing history.</p>
            ) : (
                <>
                    <h3>Active Borrowings</h3>
                    {activeBorrowings.length === 0 ? (
                        <p>No active borrowed books.</p>
                    ) : (
                        <div className="borrowings-grid">
                            {activeBorrowings.map((b) => (
                                <div className="borrow-card active" key={b.borrowId}>
                                    <p><strong>Book:</strong> {b.bookTitle}</p>
                                    <p><strong>Due:</strong> {b.dueDate}</p>
                                    <p><strong>Status:</strong> {b.status}</p>
                                    <button onClick={() => returnBook(b.borrowId)}>Return</button>
                                </div>
                            ))}
                        </div>
                    )}

                    <h3>Returned Books</h3>
                    {returnedBorrowings.length === 0 ? (
                        <p>No returned books yet.</p>
                    ) : (
                        <div className="borrowings-grid">
                            {returnedBorrowings.map((b) => (
                                <div className="borrow-card returned" key={b.borrowId}>
                                    <p><strong>Book:</strong> {b.bookTitle}</p>
                                    <p><strong>Returned On:</strong> {b.dueDate}</p> {/* Reusing dueDate field for simplicity */}
                                    <p><strong>Status:</strong> {b.status}</p>
                                </div>
                            ))}
                        </div>
                    )}
                </>
            )}
        </div>
    );
};

export default MyBorrowings;