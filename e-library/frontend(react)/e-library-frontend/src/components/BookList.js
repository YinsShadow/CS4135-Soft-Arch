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
    const response = await bookApi.get('/books');
    setBooks(response.data);
  };

  const borrowBook = async (bookId) => {
    try {
      await bookApi.post(`/borrow/${bookId}`);
      alert('Book borrowed successfully!');
      fetchBooks(); // refresh list
    } catch (error) {
      alert(error.response?.data || 'Could not borrow book');
    }
  };

  // const returnBook = async (borrowId) => {
  //   try {
  //     await bookApi.post(`/borrow/${borrowId}/return`);
  //     alert('Book returned successfully!');
  //     fetchBooks(); // refresh list
  //   } catch (error) {
  //     alert(error.response?.data || 'Could not return book');
  //   }
  // };

  return (
    <div>
      <h1>Welcome to the E-Library</h1>
      <h2>Book Catalogue (BookList.js)</h2>
      <ul>
        {books.map((book) => (
          <li key={book.bookId}>
            <strong>{book.title}</strong> by {book.author}<br />
            Status: {book.availabilityStatus}
            {user && book.availabilityStatus === 'AVAILABLE' && (
              <button onClick={() => borrowBook(book.bookId)}>Borrow</button>
            )}
          </li>
        ))}
      </ul>
    </div>
  );
};

export default BookList;