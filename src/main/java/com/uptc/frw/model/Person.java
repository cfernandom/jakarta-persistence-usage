package com.uptc.frw.model;

import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "PERSONAS")
public class Person {
    @Id
    @Column(name = "ID_PERSONA")
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "person")
    @SequenceGenerator(name = "person", sequenceName = "PERSONAS_SEQ", allocationSize = 1)
    private long id;
    @Column(name = "NOMBRES")
    private String name;
    @Column(name = "APELLIDOS")
    private String lastName;
    @OneToMany(mappedBy = "person")
    private List<Bill> bills;
    @ManyToMany(mappedBy = "authors")
    private List<Book> books;
    @OneToMany (mappedBy = "person")
    private List<NationalityPerson> nationalityPersonList;

    public Person() {
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public List<Bill> getBills() {
        return bills;
    }

    public void setBills(List<Bill> bills) {
        this.bills = bills;
    }

    public List<Book> getBooks() {
        return books;
    }

    public void setBooks(List<Book> books) {
        this.books = books;
    }

    public List<NationalityPerson> getNationalityPersonList() {
        return nationalityPersonList;
    }

    public void setNationalityPersonList(List<NationalityPerson> nationalityPersonList) {
        this.nationalityPersonList = nationalityPersonList;
    }

    @Override
    public String toString() {
        return "Person{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", lastName='" + lastName + '\'' +
                '}';
    }
}
