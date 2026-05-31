package com.example.session04.service;

import com.example.session04.model.dto.BookRequest;
import com.example.session04.model.entity.Author;
import com.example.session04.model.entity.Book;
import com.example.session04.repository.AuthorRepository;
import com.example.session04.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class BookService {
    @Autowired
    private BookRepository bookRepository;
    @Autowired
    private AuthorRepository authorRepository;

    public ResponseEntity<?> addBook(BookRequest bookRequest){
        Author author = authorRepository.findById(bookRequest.getAuthorId()).orElse(null);
        if(author == null){
            return new ResponseEntity<>("Tác giả không tồn tại", HttpStatus.BAD_REQUEST);
        }else {
            Book newBook = new Book();
            newBook.setAuthor(author);
            newBook.setTitle(bookRequest.getTitle());
            newBook.setPrice(bookRequest.getPrice());
            return new ResponseEntity<>(bookRepository.save(newBook), HttpStatus.CREATED);
        }
    }

    public List<Book> findAllBooks(){
        return bookRepository.findAll();
    }

    public Book findBookById(Long id){
        return bookRepository.findById(id).orElse(null);
    }

    public List<Book> searchByTitle(String keyword) {
        return bookRepository.findByTitleContainingIgnoreCase(keyword);
    }

    public List<Book> getPremiumBooks() {
        return bookRepository.findBooksAboveAveragePrice();
    }

    public List<Map<String, Object>> getAuthorStats() {
        return bookRepository.countBooksByAuthor();
    }
}