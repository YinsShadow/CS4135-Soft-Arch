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

    return (
        <div>
            <h1>Welcome to the E-Library</h1>
            <h2>Book Catalogue</h2>

            <div style={{ display: 'flex', flexDirection: 'column', gap: '10px', maxWidth: '400px' }}>
                {books.map((book) => (
                    <div key={book.bookId} style={{ border: '1px solid #ccc', padding: '10px', borderRadius: '5px' }}>
                        <strong>{book.title}</strong> by {book.author}<br />
                        <span style={{ color: book.availabilityStatus === 'AVAILABLE' ? 'green' : 'red' }}>
              Status: {book.availabilityStatus}
            </span>
                        <br />
                        {user && book.availabilityStatus === 'AVAILABLE' && (
                            <button
                                onClick={() => borrowBook(book.bookId)}
                                style={{ marginTop: '10px', padding: '5px 10px', cursor: 'pointer' }}
                            >
                                Borrow Book
                            </button>
                        )}
                    </div>
                ))}
            </div>
        </div>
    );
};

export default BookList;