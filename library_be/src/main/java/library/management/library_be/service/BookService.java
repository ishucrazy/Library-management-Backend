package library.management.library_be.service;

import library.management.library_be.model.Book;
import library.management.library_be.repository.BookRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class BookService {
     @Autowired
    private BookRepository bookRepository;

    public Book saveBook(Book book) {
        book.setQuantity(book.getQuantity());
        return bookRepository.save(book);
    }

   
    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }
    
    public Book getBookById(Long id) {
        return bookRepository.findById(id).orElse(null);
    }
    
    public Book updateBook(Long id, Book book) {
        Book existingBook = bookRepository.findById(id).orElse(null);
        if (existingBook != null) {
            existingBook.setTitle(book.getTitle());
            existingBook.setAuthor(book.getAuthor());
            existingBook.setCategory(book.getCategory());
            existingBook.setQuantity(book.getQuantity());
            return bookRepository.save(existingBook);
        } else {
            return null;
        }
    }
    
    public void deleteBook(Long id) {
        bookRepository.deleteById(id);
    }
    
    
}

