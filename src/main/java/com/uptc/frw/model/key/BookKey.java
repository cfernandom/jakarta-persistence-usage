package com.uptc.frw.model.key;


import jakarta.persistence.Embeddable;

import java.io.Serializable;

@Embeddable
public class BookKey implements Serializable {
    private long id;
    private String isbn;

    public BookKey() {}

    public BookKey(long id, String isbn) {
        this.id = id;
        this.isbn = isbn;
    }
}
