import React, { useEffect, useState } from 'react';
import { bookApi } from '../api';
import './AdminDashboard.css';

const AdminDashboard = () => {
  const [activeSection, setActiveSection] = useState('users');

  // ─── USERS ─────────────────────────
  const [users, setUsers] = useState([]);
  const [userError, setUserError] = useState('');

  useEffect(() => {
    if (activeSection === 'users') fetchUsers();
  }, [activeSection]);

  const fetchUsers = async () => {
    try {
      const response = await fetch('http://localhost:8081/auth/users?role=ADMIN');
      if (!response.ok) throw new Error('Failed to fetch users');
      const data = await response.json();
      setUsers(data);
      setUserError('');
    } catch (err) {
      setUserError(err.message);
    }
  };

  const deleteUser = async (userId) => {
    if (!window.confirm('Delete this user?')) return;
    try {
      await fetch(`http://localhost:8081/auth/users/${userId}`, { method: 'DELETE' });
      fetchUsers();
    } catch {
      alert('Failed to delete user');
    }
  };

  const changeRole = async (userId) => {
    if (!window.confirm("Change this user's role?")) return;

    try {
      await fetch(`http://localhost:8081/auth/users/${userId}/role`, {
        method: "POST"
      });

      fetchUsers();
    } catch {
      alert("Failed to update role");
    }
  };

  // ─── BOOKS ─────────────────────────
  const [books, setBooks] = useState([]);
  const [bookError, setBookError] = useState('');

  useEffect(() => {
    if (activeSection === 'books') fetchBooks();
  }, [activeSection]);

  const fetchBooks = async () => {
    try {
      const res = await bookApi.get('/books');
      setBooks(res.data);
      setBookError('');
    } catch {
      setBookError('Failed to fetch books');
    }
  };

  const addBook = async () => {
    const bookId = prompt('Enter Book ID:');
    const title = prompt('Enter book title:');
    const author = prompt('Enter author name:');
    const quantityStr = prompt('Enter quantity:');
    const numberOfBooks = parseInt(quantityStr, 10);

    if (!bookId || !title || !author || isNaN(numberOfBooks)) return;

    try {
      await bookApi.post('/books', {
        bookId,
        title,
        author,
        numberOfBooks,
        availabilityStatus: numberOfBooks > 0 ? 'AVAILABLE' : 'UNAVAILABLE'
      });
      fetchBooks();
    } catch {
      alert('Failed to add book');
    }
  };

  const editBookQuantity = async (bookId) => {
    const book = books.find((b) => b.bookId === bookId);
    if (!book) return;

    const quantityStr = prompt('Enter new quantity:', book.numberOfBooks);
    const numberOfBooks = parseInt(quantityStr, 10);
    if (isNaN(numberOfBooks)) return;

    try {
      await bookApi.post(`/books/${bookId}/quantity`, { quantity: numberOfBooks });
      fetchBooks();
    } catch {
      alert('Failed to update quantity');
    }
  };

  const deleteBook = async (bookId) => {
    if (!window.confirm('Delete this book?')) return;
    try {
      await bookApi.delete(`/books/${bookId}`);
      fetchBooks();
    } catch {
      alert('Failed to delete book');
    }
  };

  // ─── RENDER SECTION ─────────────────
  const renderSection = () => {
    switch (activeSection) {
      case 'users':
        return (
          <div>
            <h2>User Management</h2>
            {userError && <p className="error">{userError}</p>}
            <table className="admin-table">
              <thead>
                <tr>
                  <th>User ID</th>
                  <th>Email</th>
                  <th>Role</th>
                  <th>Actions</th>
                </tr>
              </thead>
              <tbody>
                {users.map((u) => (
                  <tr key={u.userId}>
                    <td>{u.userId}</td>
                    <td>{u.email}</td>
                    <td>{u.role}</td>
                    <td>
                      <button
                        className="edit"
                        onClick={() => changeRole(u.userId)}
                      >
                        {u.role === "ADMIN" ? "Make User" : "Make Admin"}
                      </button>

                      <button
                        className="delete"
                        onClick={() => deleteUser(u.userId)}
                      >
                        Delete
                      </button>
                    </td>
                  </tr>
                ))}
              </tbody>
            </table>
          </div>
        );

      case 'books':
        return (
          <div>
            <h2>Books Management</h2>
            {bookError && <p className="error">{bookError}</p>}
            <button className="add" onClick={addBook}>Add New Book</button>

            <table className="admin-table">
              <thead>
                <tr>
                  <th>Book ID</th>
                  <th>Title</th>
                  <th>Author</th>
                  <th>Status</th>
                  <th>Quantity</th>
                  <th>Actions</th>
                </tr>
              </thead>
              <tbody>
                {books.map((b) => (
                  <tr key={b.bookId}>
                    <td>{b.bookId}</td>
                    <td>{b.title}</td>
                    <td>{b.author}</td>
                    <td>{b.availabilityStatus}</td>
                    <td>{b.numberOfBooks}</td>
                    <td>
                      <button className="edit" onClick={() => editBookQuantity(b.bookId)}>Edit quantity</button>
                      <button className="delete" onClick={() => deleteBook(b.bookId)}>Delete</button>
                    </td>
                  </tr>
                ))}
              </tbody>
            </table>
          </div>
        );

      case 'borrowings':
        return <p>Borrowings / Loans (coming soon)</p>;

      case 'fines':
        return <p>Fines / Payments (coming soon)</p>;

      case 'stats':
        return <p>Dashboard Stats (coming soon)</p>;

      default:
        return null;
    }
  };

  return (
    <div className="admin-dashboard">
      <div className="sidebar">
        <h2>E-Library Admin</h2>
        <nav>
          <button onClick={() => setActiveSection('users')}>User Management</button>
          {/* <button onClick={() => setActiveSection('books')}>Books Management</button>
          <button onClick={() => setActiveSection('borrowings')}>Borrowings / Loans</button>
          <button onClick={() => setActiveSection('fines')}>Fines / Payments</button>
          <button onClick={() => setActiveSection('stats')}>Dashboard Stats</button> */}
        </nav>
      </div>

      <div className="dashboard-content">
        {renderSection()}
      </div>
    </div>
  );
};

export default AdminDashboard;