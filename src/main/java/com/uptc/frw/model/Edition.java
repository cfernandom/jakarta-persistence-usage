package com.uptc.frw.model;

import com.uptc.frw.model.key.BookKey;
import jakarta.persistence.*;

@Entity
@Table(name = "EDICIONES")
public class Edition {
    @EmbeddedId
    private BookKey bookKey;
    @Column(name = "ANIO_PUBLICACION")
    private int year;
    @Column(name = "NUMERO")
    private long number;
    @Column(name = "DESCRIPCION")
    private String description;
    @OneToOne
    @MapsId
    @JoinColumns({
            @JoinColumn(name = "ID_LIBRO"),
            @JoinColumn(name = "ISBN")
    })
    private Book book;

    public Edition() {
    }

    public BookKey getBookKey() {
        return bookKey;
    }

    public void setBookKey(BookKey bookKey) {
        this.bookKey = bookKey;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public long getNumber() {
        return number;
    }

    public void setNumber(long number) {
        this.number = number;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Book getBook() {
        return book;
    }

    public void setBook(Book book) {
        this.book = book;
    }

    @Override
    public String toString() {
        return "Edition{" +
                ", year=" + year +
                ", number=" + number +
                ", description='" + description + '\'' +
                '}';
    }
}
