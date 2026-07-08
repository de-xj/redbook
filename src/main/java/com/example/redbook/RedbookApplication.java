package com.example.redbook;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class RedbookApplication {

    public static void main(String[] args) {
        SpringApplication.run(RedbookApplication.class, args);
    }

    // ==========================================
    // 以下 initData 方法已被注释掉，
    // 防止每次启动时自动插入测试数据，导致已有数据丢失。
    // 如需恢复，取消注释并确保导入了相关类。
    // ==========================================
    // @Bean
    // public CommandLineRunner initData(BookService bookService) {
    //     return args -> {
    //         if (bookService.findAll().isEmpty()) {
    //             Book book = new Book();
    //             book.setTitle("红星照耀中国");
    //             book.setCategory("第一辑 革命纪实");
    //             book.setSummary("美国记者斯诺突破封锁进入陕北根据地...");
    //             book.setEraValue("让世界看见真实的中国革命...");
    //             book.setSpirit("坚定信仰、乐观奋斗、为民初心");
    //             book.setYouthInsight("身处和平年代，更应坚守理想...");
    //             book.setCreateTime(LocalDateTime.now());
    //             bookService.save(book);
    //             System.out.println("✅ 初始化测试数据插入成功！");
    //         }
    //     };
    // }
}