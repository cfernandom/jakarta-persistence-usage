package com.uptc.frw.model;

import jakarta.persistence.*;

@Entity
@Table(name = "LIBROS")
public class Book {
    @Id
    @Column(name = "ID_LIBRO")
    private long id;
    @Column(name = "TITULO")
    private String title;
    @Column(name = "PRECIO")
    private double price;
    @OneToOne(mappedBy = "book")
    private Edition edition;

    public Book() {}

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public Edition getEdition() {
        return edition;
    }

    public void setEdition(Edition edition) {
        this.edition = edition;
    }

    @Override
    public String toString() {
        return "Book{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", price=" + price +
                '}';
    }
}
