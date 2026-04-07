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

  return (
    <div className="fines-container">
      <h2>My Fines</h2>

      <button className="issue-test-fine-btn" onClick={issueTestFine}>
         Generate Test Fine ($10.00)
      </button>

      {fines.length === 0 ? (
        <p>No fines.</p>
      ) : (
        <div className="fines-grid">
          {fines.map((fine) => (
            <div className="fine-card" key={fine.fineId}>
              <p><strong>Amount:</strong> ${fine.amount.toFixed(2)}</p>
              <p><strong>Status:</strong> {fine.status}</p>
              {fine.status === 'UNPAID' && (
                <button onClick={() => payFine(fine.fineId)}>Pay Now</button>
              )}
            </div>
          ))}
        </div>
      )}
    </div>
  );
};

export default MyFines;