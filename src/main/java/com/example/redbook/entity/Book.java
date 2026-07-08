package com.example.redbook.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class Book {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String subtitle;
    private String category;

    @Column(columnDefinition = "TEXT")
    private String summary;

    @Column(columnDefinition = "TEXT")
    private String eraValue;

    @Column(columnDefinition = "TEXT")
    private String spirit;

    @Column(columnDefinition = "TEXT")
    private String youthInsight;

    private String coverUrl;
    private LocalDateTime createTime;

    // 手动生成 Getter 和 Setter（或者安装 Lombok 插件后用 @Data）
    // 为了让你零报错，我先把 Getter/Setter 补全（如果装了 Lombok 可省略）
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getSubtitle() { return subtitle; }
    public void setSubtitle(String subtitle) { this.subtitle = subtitle; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public String getSummary() { return summary; }
    public void setSummary(String summary) { this.summary = summary; }

    public String getEraValue() { return eraValue; }
    public void setEraValue(String eraValue) { this.eraValue = eraValue; }

    public String getSpirit() { return spirit; }
    public void setSpirit(String spirit) { this.spirit = spirit; }

    public String getYouthInsight() { return youthInsight; }
    public void setYouthInsight(String youthInsight) { this.youthInsight = youthInsight; }

    public String getCoverUrl() { return coverUrl; }
    public void setCoverUrl(String coverUrl) { this.coverUrl = coverUrl; }

    public LocalDateTime getCreateTime() { return createTime; }
    public void setCreateTime(LocalDateTime createTime) { this.createTime = createTime; }
}
