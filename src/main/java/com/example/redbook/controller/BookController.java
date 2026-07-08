package com.example.redbook.controller;

import com.example.redbook.entity.Book;
import com.example.redbook.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@Controller
public class BookController {

    @Autowired
    private BookService bookService;

    @GetMapping("/")
    public String index(@RequestParam(required = false) String category,
                        @RequestParam(required = false) String keyword,
                        @RequestParam(defaultValue = "0") int page,
                        Model model) {

        Pageable pageable = PageRequest.of(page, 12); // 每页12本
        Page<Book> bookPage;

        if (keyword != null && !keyword.isEmpty()) {
            bookPage = bookService.search(keyword, pageable);
        } else if (category != null && !category.isEmpty()) {
            bookPage = bookService.findByCategory(category, pageable);
        } else {
            bookPage = bookService.findAll(pageable);
        }

        // 获取所有分类（用于侧边栏）
        List<String> categories = bookService.findAll().stream()
                .map(Book::getCategory)
                .distinct()
                .collect(Collectors.toList());

        model.addAttribute("books", bookPage.getContent());
        model.addAttribute("categories", categories);
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", bookPage.getTotalPages());
        model.addAttribute("totalElements", bookPage.getTotalElements());
        model.addAttribute("keyword", keyword);
        model.addAttribute("selectedCategory", category);

        return "index";
    }

    @GetMapping("/book/{id}")
    public String detail(@PathVariable Long id, Model model) {
        Book book = bookService.findById(id);
        model.addAttribute("book", book);
        return "detail";
    }
    @GetMapping("/test")
@ResponseBody
public String test() {
    return "Hello, Redbook!";
}
}