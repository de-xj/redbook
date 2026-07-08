package com.example.redbook.controller;

import com.example.redbook.entity.Book;
import com.example.redbook.service.BookService;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;
import java.util.List;

@Controller
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private BookService bookService;

    // ------ 原有方法：列表、新增、编辑、删除（保持不变） ------
    @GetMapping("/books")
    public String list(Model model) {
        model.addAttribute("books", bookService.findAll());
        return "admin/list";
    }

    @GetMapping("/add")
    public String addForm(Model model) {
        model.addAttribute("book", new Book());
        return "admin/add";
    }

    @PostMapping("/add")
    public String addSubmit(Book book) {
        book.setCreateTime(LocalDateTime.now());
        bookService.save(book);
        return "redirect:/admin/books";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        model.addAttribute("book", bookService.findById(id));
        return "admin/edit";
    }

    @PostMapping("/edit")
    public String editSubmit(Book book) {
        bookService.save(book);
        return "redirect:/admin/books";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        bookService.delete(id);
        return "redirect:/admin/books";
    }

    // ========== 新增：批量导入相关 ==========

    @GetMapping("/upload")
    public String uploadPage() {
        return "admin/upload";
    }

    // 处理粘贴的 JSON 数据
    @PostMapping("/upload")
    public String uploadJson(@RequestParam String jsonData,
                             @RequestParam(required = false, defaultValue = "false") Boolean clearFirst,
                             Model model) {
        try {
            ObjectMapper mapper = new ObjectMapper();
            // 解析JSON，获取books数组
            var root = mapper.readTree(jsonData);
            var booksNode = root.get("books");
            List<Book> books = mapper.convertValue(booksNode, new TypeReference<List<Book>>() {});

            if (clearFirst) {
                bookService.deleteAll();
            }
            for (Book b : books) {
                b.setCreateTime(LocalDateTime.now());
                bookService.save(b);
            }
            model.addAttribute("message", "✅ 成功导入 " + books.size() + " 本书！");
        } catch (Exception e) {
            model.addAttribute("message", "❌ 导入失败：" + e.getMessage());
        }
        return "admin/upload";
    }

    // 处理文件上传
    @PostMapping("/uploadFile")
    public String uploadFile(@RequestParam("file") MultipartFile file,
                             @RequestParam(required = false, defaultValue = "false") Boolean clearFirst,
                             Model model) {
        try {
            String content = new String(file.getBytes(), StandardCharsets.UTF_8);
            ObjectMapper mapper = new ObjectMapper();
            var root = mapper.readTree(content);
            var booksNode = root.get("books");
            List<Book> books = mapper.convertValue(booksNode, new TypeReference<List<Book>>() {});

            if (clearFirst) {
                bookService.deleteAll();
            }
            for (Book b : books) {
                b.setCreateTime(LocalDateTime.now());
                bookService.save(b);
            }
            model.addAttribute("message", "✅ 成功导入 " + books.size() + " 本书！");
        } catch (Exception e) {
            model.addAttribute("message", "❌ 导入失败：" + e.getMessage());
        }
        return "admin/upload";
    }

    // 下载模板（可选）
    @GetMapping("/template")
    public void downloadTemplate(jakarta.servlet.http.HttpServletResponse response) throws IOException {
        // 这里你可以直接返回一个包含所有书数据的JSON，或者返回空模板。
        // 简单起见，返回一个示例结构：
        String template = "{\"books\": [{\"title\":\"示例书名\",\"category\":\"分类\",\"summary\":\"梗概\",\"eraValue\":\"时代价值\",\"spirit\":\"精神内核\",\"youthInsight\":\"青年启示\"}]}";
        response.setContentType("application/json");
        response.setHeader("Content-Disposition", "attachment; filename=books_template.json");
        response.getWriter().write(template);
    }
}