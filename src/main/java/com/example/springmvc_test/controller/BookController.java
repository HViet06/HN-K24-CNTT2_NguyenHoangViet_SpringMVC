package com.example.springmvc_test.controller;

import com.example.springmvc_test.model.Book;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import java.util.List;
@Controller
public class BookController {
    @GetMapping("/")
    public String redirectToBooks() {
        return "redirect:/books";
    }
    @GetMapping("/books")
    public String showBooks(Model model) {
        model.addAttribute("books", sampleBooks());
        return "books/list";
    }

    @GetMapping("/books/{id}")
    public String showBookDetail(@PathVariable int id, Model model) {
        Book book = sampleBooks().stream().filter(item -> item.getId() == id).findFirst().orElse(null);
        if (book == null) {
            return "redirect:/books";
        }
        model.addAttribute("book", book);
        return "books/detail";
    }

    private List<Book> sampleBooks() {
        return List.of(
                new Book(1, "Lap trinh C", "Nguyen Van A", 420000),
                new Book(2, "Lap trinh C#", "Nguyen Van B", 315000),
                new Book(3, "Lap trinh C++", "Nguyen Van C", 275000),
                new Book(4, "Lap trinh C nang cap", "Nguyen Van D", 390000),
                new Book(4, "Lap trinh Python", "Nguyen Van E", 290000)
        );
    }
}
