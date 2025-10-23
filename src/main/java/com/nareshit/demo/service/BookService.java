package com.nareshit.demo.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nareshit.demo.dto.BookDto;
import com.nareshit.demo.entity.Book;
import com.nareshit.demo.mapper.BookMapper;
import com.nareshit.demo.repository.BookRepo;

@Service
public class BookService {

    @Autowired
    private BookRepo bookRepo;

    // Save or update a book
    public void saveBook(BookDto dto) {
        Book book = BookMapper.MaptoEntity(dto);
        bookRepo.save(book);
    }

    // Get all books
    public List<BookDto> getAllBooks() {
        return bookRepo.findAll()
                .stream()
                .map(BookMapper::MaptoDto)
                .collect(Collectors.toList());
    }

    // Get a book by ID
    public BookDto getBookById(Long id) {
        Book book = bookRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Book not found with ID: " + id));
        return BookMapper.MaptoDto(book);
    }

    // Delete a book by ID
    public void deleteBookById(Long id) {
        if (!bookRepo.existsById(id)) {
            throw new RuntimeException("Book not found with ID: " + id);
        }
        bookRepo.deleteById(id);
    }
}
