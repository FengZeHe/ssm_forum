package org.example.eneity;

import java.time.LocalDateTime;

public class Book {
    private Integer id;
    private String name;
    private String author;
    private String price;
    private LocalDateTime createdAt;
    private LocalDateTime updateAt;
    private Integer createBy;
    private Integer updateBy;

    public Book(){}

    public Book(LocalDateTime updateAt, Integer id, String name, String author, String price, LocalDateTime createdAt, Integer createBy, Integer updateBy) {
        this.updateAt = updateAt;
        this.id = id;
        this.name = name;
        this.author = author;
        this.price = price;
        this.createdAt = createdAt;
        this.createBy = createBy;
        this.updateBy = updateBy;
    }

    @Override
    public String toString() {
        return "Book{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", author='" + author + '\'' +
                ", price='" + price + '\'' +
                ", createdAt=" + createdAt +
                ", updateAt=" + updateAt +
                ", createBy=" + createBy +
                ", updateBy=" + updateBy +
                '}';
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getPrice() {
        return price;
    }

    public void setPrice(String price) {
        this.price = price;
    }

    public LocalDateTime getUpdateAt() {
        return updateAt;
    }

    public void setUpdateAt(LocalDateTime updateAt) {
        this.updateAt = updateAt;
    }

    public Integer getCreateBy() {
        return createBy;
    }

    public void setCreateBy(Integer createBy) {
        this.createBy = createBy;
    }

    public Integer getUpdateBy() {
        return updateBy;
    }

    public void setUpdateBy(Integer updateBy) {
        this.updateBy = updateBy;
    }
}
