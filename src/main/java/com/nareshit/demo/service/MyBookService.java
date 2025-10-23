package com.nareshit.demo.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nareshit.demo.dto.MyBookDto;
import com.nareshit.demo.entity.MyBook;
import com.nareshit.demo.repository.MyBookRepo;

@Service
public class MyBookService {

    @Autowired
    private MyBookRepo myBookRepo;

    // Save a book to MyBooks
    public void saveMyBook(MyBookDto dto) {
        MyBook myBook = new MyBook();
        // Let DB generate ID automatically
        myBook.setName(dto.getName());
        myBook.setAuthor(dto.getAuthor());
        myBook.setPrice(dto.getPrice());
        myBookRepo.save(myBook);
    }

    // Get all MyBooks
    public List<MyBookDto> getAllMyBooks() {
        return myBookRepo.findAll()
                .stream()
                .map(book -> {
                    MyBookDto dto = new MyBookDto();
                    dto.setId(book.getId());
                    dto.setName(book.getName());
                    dto.setAuthor(book.getAuthor());
                    dto.setPrice(book.getPrice());
                    return dto;
                })
                .collect(Collectors.toList());
    }

    // Delete a book from MyBooks
    public void deleteMyBookById(Long id) {
        if (!myBookRepo.existsById(id)) {
            throw new RuntimeException("MyBook not found with ID: " + id);
        }
        myBookRepo.deleteById(id);
    }
}
