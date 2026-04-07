import React, { useState, useEffect } from 'react';
import { paymentApi } from '../api';

const MyFines = () => {
    const [fines, setFines] = useState([]);

    useEffect(() => {
        fetchFines();
    }, []);

    const fetchFines = async () => {
        try {
            const response = await paymentApi.get('/fines/me');
            setFines(response.data);
        } catch (error) {
            console.error("Failed to fetch fines:", error);
        }
    };

    const payFine = async (fineId) => {
        try {
            await paymentApi.post(`/fines/${fineId}/pay`);
            fetchFines(); // Refresh to show it as PAID
        } catch (error) {
            alert(error.response?.data || "Failed to pay fine");
        }
    };

    // 🔹 TEST FUNCTION: Generate a $10 fine manually
    const issueTestFine = async () => {
        try {
            await paymentApi.post(`/fines/issue?amount=10.00`);
            fetchFines();
        } catch (error) {
            alert("Failed to issue test fine");
        }
    };

    return (
        <div>
            <h2>My Fines</h2>

            {/* Test Button for Admin/Debugging */}
            <button
                onClick={issueTestFine}
                style={{ marginBottom: '20px', background: '#fed7d7', border: 'none', padding: '8px', cursor: 'pointer' }}
            >
                🐛 Generate Test Fine ($10.00)
            </button>

            {fines.length === 0 ? (
                <p>No fines.</p>
            ) : (
                <ul style={{ listStyle: 'none', padding: 0 }}>
                    {fines.map((fine) => (
                        <li key={fine.fineId} style={{ borderBottom: '1px solid #eee', padding: '10px 0' }}>
                            <strong>Amount:</strong> ${fine.amount.toFixed(2)} | <strong>Status:</strong> {fine.status}
                            {' '}
                            {fine.status === 'UNPAID' && (
                                <button onClick={() => payFine(fine.fineId)} style={{ marginLeft: '10px' }}>
                                    Pay Now
                                </button>
                            )}
                        </li>
                    ))}
                </ul>
            )}
        </div>
    );
};

export default MyFines;