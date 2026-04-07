import React, { useState, useEffect } from 'react';
import { bookApi } from '../api';
import { useAuth } from '../context/AuthContext';

const MyBorrowings = () => {
    const [borrowings, setBorrowings] = useState([]);
    const { user } = useAuth();

    useEffect(() => {
        if (user) fetchBorrowings();
    }, [user]);

    const fetchBorrowings = async () => {
        try {
            const response = await bookApi.get(`/borrow/me?userId=${user.userId}`);
            setBorrowings(response.data);
        } catch (error) {
            console.error("Failed to fetch borrowings");
        }
    };

    const returnBook = async (borrowId) => {
        try {
            await bookApi.post(`/borrow/return`, {
                userId: user.userId,
                borrowId: borrowId
            });
            fetchBorrowings(); // refresh
        } catch (error) {
            alert(error.response?.data);
        }
    };

    return (
        <div>
            <h2>My Borrowings</h2>
            {borrowings.length === 0 ? (
                <p>No active borrowings.</p>
            ) : (
                <ul>
                    {borrowings.map((b) => (
                        <li key={b.borrowId}>
                            Book ID: {b.bookId} - Due: {b.dueDate}
                            {b.status === 'ACTIVE' && (
                                <button onClick={() => returnBook(b.borrowId)}>Return</button>
                            )}
                        </li>
                    ))}
                </ul>
            )}
        </div>
    );
};

export default MyBorrowings;