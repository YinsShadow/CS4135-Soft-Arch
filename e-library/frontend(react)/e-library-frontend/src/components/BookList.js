import React, { useState, useEffect } from 'react';
import { bookApi } from '../api';
import { useAuth } from '../context/AuthContext';

const BookList = () => {
    const [books, setBooks] = useState([]);
    const { user } = useAuth();

    useEffect(() => {
        fetchBooks();
    }, []);

    const fetchBooks = async () => {
        try {
            const response = await bookApi.get('/books');
            setBooks(response.data);
        } catch (error) {
            console.error("Failed to fetch books:", error);
        }
    };

    const borrowBook = async (bookId) => {
        try {
            await bookApi.post(`/borrow/${bookId}`);
            alert('Book borrowed successfully!');
            fetchBooks(); // Refresh the list to show it's now BORROWED
        } catch (error) {
            alert(error.response?.data || 'Could not borrow book');
        }
    };

// const returnBook = async (borrowId) => {
// try {
// await bookApi.post(/borrow/${borrowId}/return);
// alert('Book returned successfully!');
// fetchBooks(); // refresh list
// } catch (error) {
// alert(error.response?.data || 'Could not return book');
// }
// };

  return (
    <div className="book-container">
      <h1 className="title">Welcome to the E-Library</h1>
      <h2 className="subtitle">Book Catalogue</h2>

      <div className="book-grid">
        {books.map((book) => (
          <div key={book.bookId} className="book-card">
            <h3 className="book-title">{book.title}</h3>
            <p className="book-author">by {book.author}</p>

            <p className="book-status">
              Status: <span>{book.availabilityStatus}</span>
            </p>

            {user && book.availabilityStatus === 'AVAILABLE' && (
              <button
                className="borrow-btn"
                onClick={() => borrowBook(book.bookId)}
              >
                Borrow
              </button>
            )}
          </div>
        ))}
      </div>
    </div>
  );
};

export default BookList;