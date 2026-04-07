import React, { useState, useEffect } from 'react';
import { paymentApi } from '../api';
import './MyFines.css';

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
      fetchFines();
    } catch (error) {
      alert(error.response?.data || "Failed to pay fine");
    }
  };

  const issueTestFine = async () => {
    try {
      await paymentApi.post(`/fines/issue?amount=10.00`);
      fetchFines();
    } catch (error) {
      alert("Failed to issue test fine");
    }
  };

  const unpaidFines = fines.filter(fine => fine.status === 'UNPAID');
  const paidFines = fines.filter(fine => fine.status === 'PAID');

return (
  <div className="fines-container">
    <h2>My Fines</h2>

    <button className="issue-test-fine-btn" onClick={issueTestFine}>
      Generate Test Fine ($10.00)
    </button>

    {fines.length === 0 ? (
      <p>No fines.</p>
    ) : (
      <>
        {/* UNPAID FINES */}
        <h3>Unpaid Fines</h3>
        {unpaidFines.length === 0 ? (
          <p>No unpaid fines 🎉</p>
        ) : (
          <div className="fines-grid">
            {unpaidFines.map((fine) => (
              <div className="fine-card unpaid" key={fine.fineId}>
                <p><strong>Amount:</strong> ${fine.amount.toFixed(2)}</p>
                <p><strong>Status:</strong> {fine.status}</p>
                <button onClick={() => payFine(fine.fineId)}>
                  Pay Now
                </button>
              </div>
            ))}
          </div>
        )}

        {/* PAID FINES */}
        <h3>Paid Fines</h3>
        {paidFines.length === 0 ? (
          <p>No paid fines yet.</p>
        ) : (
          <div className="fines-grid">
            {paidFines.map((fine) => (
              <div className="fine-card paid" key={fine.fineId}>
                <p><strong>Amount:</strong> ${fine.amount.toFixed(2)}</p>
                <p><strong>Status:</strong> {fine.status}</p>
              </div>
            ))}
          </div>
        )}
      </>
    )}
  </div>
);
};

export default MyFines;