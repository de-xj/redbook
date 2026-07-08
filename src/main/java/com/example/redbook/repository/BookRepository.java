package com.example.redbook.repository;

import com.example.redbook.entity.Book;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;

public interface BookRepository extends JpaRepository<Book, Long> {

    // ---- 无分页（保留，用于后台管理或侧边栏） ----
    @Query("SELECT b FROM Book b WHERE b.title LIKE %:keyword% OR b.summary LIKE %:keyword%")
    List<Book> searchByKeyword(@Param("keyword") String keyword);

    List<Book> findByCategoryContaining(String category);

    // ---- 分页方法 ----
    @Query("SELECT b FROM Book b WHERE b.title LIKE %:keyword% OR b.summary LIKE %:keyword%")
    Page<Book> searchByKeyword(@Param("keyword") String keyword, Pageable pageable);

    Page<Book> findByCategoryContaining(String category, Pageable pageable);
}