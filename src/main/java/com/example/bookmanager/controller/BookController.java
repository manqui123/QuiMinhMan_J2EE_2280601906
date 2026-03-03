package com.example.bookmanager.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import com.example.bookmanager.entity.Book;
import com.example.bookmanager.repository.BookRepository;

@Controller
public class BookController {

    private final BookRepository repo;

    public BookController(BookRepository repo) {
        this.repo = repo;
    }

    // Hiển thị danh sách
    @GetMapping("/")
    public String viewHome(Model model) {
        model.addAttribute("books", repo.findAll());
        return "index";
    }

    // Form thêm
    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("book", new Book());
        return "add";
    }

    // Lưu sách
    @PostMapping("/save")
    public String saveBook(@ModelAttribute Book book) {
        repo.save(book);
        return "redirect:/";
    }

    // Xóa sách
    @GetMapping("/delete/{id}")
    public String deleteBook(@PathVariable Long id) {
        repo.deleteById(id);
        return "redirect:/";
    }

    // Form sửa
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        Book book = repo.findById(id).orElse(null);
        model.addAttribute("book", book);
        return "edit";
    }
}