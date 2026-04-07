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
        if (!user) return alert("Please login first!");

        try {
            // 🔹 Make sure we pass the userId!
            await bookApi.post('/borrow', {
                userId: user.userId,
                bookId: bookId
            });
            alert('Book borrowed successfully!');
            fetchBooks();
        } catch (error) {
            alert(error.response?.data || 'Could not borrow book');
        }
    };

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
                        <p className="book-quantity">
                            Quantity Left: <span>{book.numberOfBooks}</span>
                        </p>

                        {user && book.availabilityStatus === 'AVAILABLE' && book.numberOfBooks > 0 && (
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