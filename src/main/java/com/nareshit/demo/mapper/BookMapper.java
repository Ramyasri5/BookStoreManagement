package com.nareshit.demo.mapper;

import com.nareshit.demo.dto.BookDto;
import com.nareshit.demo.entity.Book;

public class BookMapper {

    public static BookDto MaptoDto(Book book) {
    	BookDto dto = new BookDto();
        dto.setId(book.getId());
        dto.setName(book.getName());
        dto.setAuthor(book.getAuthor());
        dto.setPrice(book.getPrice());
        return dto;
    }

    public static Book MaptoEntity(BookDto dto) {
        Book book = new Book();
        book.setId(dto.getId());
        book.setName(dto.getName());
        book.setAuthor(dto.getAuthor());
        book.setPrice(dto.getPrice());
        return book;
    }
}
