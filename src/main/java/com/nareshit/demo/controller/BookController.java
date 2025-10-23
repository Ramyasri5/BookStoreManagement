package com.nareshit.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.nareshit.demo.dto.BookDto;
import com.nareshit.demo.dto.MyBookDto;
import com.nareshit.demo.service.BookService;
import com.nareshit.demo.service.MyBookService;

@Controller
public class BookController {

    @Autowired
    private BookService bookService;

    @Autowired
    private MyBookService myBookService;

    // Home page
    @GetMapping({"/", "/home"})
    public String home() {
        return "index";
    }

    // Book registration page
    @GetMapping("/book_register")
    public String bookRegister(Model model) {
        model.addAttribute("book", new BookDto());
        return "book_register";
    }

    // Save new book
    @PostMapping("/save")
    public String addBook(@ModelAttribute("book") BookDto dto) {
        bookService.saveBook(dto);
        return "redirect:/available_books";
    }

    // List all available books
    @GetMapping("/available_books")
    public String getAllBooks(Model model) {
        model.addAttribute("books", bookService.getAllBooks());
        return "available_books";
    }

    // Delete a book from available books
    @GetMapping("/deleteBook/{id}")
    public String deleteBook(@PathVariable Long id) {
        bookService.deleteBookById(id);
        return "redirect:/available_books";
    }

    // Add book to MyBooks
    @GetMapping("/addToMyBooks/{id}")
    public String addToMyBooks(@PathVariable Long id) {
        BookDto dto = bookService.getBookById(id);

        MyBookDto myBook = new MyBookDto();
        myBook.setName(dto.getName());
        myBook.setAuthor(dto.getAuthor());
        myBook.setPrice(dto.getPrice());

        myBookService.saveMyBook(myBook);

        // Remove from available books
        bookService.deleteBookById(id);

        return "redirect:/my_books";
    }

    // List all MyBooks
    @GetMapping("/my_books")
    public String myBooks(Model model) {
        model.addAttribute("myBooks", myBookService.getAllMyBooks());
        return "my_books";
    }

    // Delete from MyBooks and return to available books
    @GetMapping("/deleteMyBook/{id}")
    public String deleteMyBook(@PathVariable Long id) {
        // Get MyBook details
        MyBookDto myBook = myBookService.getAllMyBooks()
                .stream()
                .filter(b -> b.getId().equals(id))
                .findFirst()
                .orElse(null);

        if (myBook != null) {
            // Add back to available books
            BookDto bookDto = new BookDto();
            bookDto.setName(myBook.getName());
            bookDto.setAuthor(myBook.getAuthor());
            bookDto.setPrice(myBook.getPrice());
            bookService.saveBook(bookDto);

            // Delete from MyBooks
            myBookService.deleteMyBookById(id);
        }

        return "redirect:/my_books";
    }
}
