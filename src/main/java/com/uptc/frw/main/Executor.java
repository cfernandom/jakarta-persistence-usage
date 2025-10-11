package com.uptc.frw.main;

import com.uptc.frw.conf.PersistenceUtil;
import com.uptc.frw.model.*;
import com.uptc.frw.model.key.BookKey;
import jakarta.persistence.EntityManager;

import java.util.Date;

public class Executor {
    public static void main(String[] args) {
        EntityManager em = PersistenceUtil.getEntityManager();

        createNationalityPerson();
    }

    public static void createPerson() {
        EntityManager em = PersistenceUtil.getEntityManager();

        Person person = new Person();
        person.setName("Jorge");
        person.setLastName("Rodriguez");
        em.getTransaction().begin();
        em.persist(person);
        em.getTransaction().commit();
    }

    public static void createNationality() {
        EntityManager em = PersistenceUtil.getEntityManager();

        Nationality nationality = new Nationality();
        nationality.setName("Colombia");

        em.getTransaction().begin();
        em.persist(nationality);
        em.getTransaction().commit();
    }

    public static  void createBook() {
        EntityManager em = PersistenceUtil.getEntityManager();

        Book book = new Book();
        book.setIsbn("AAA");
        book.setTitle("Libro de prueba 1");
        book.setPrice(9.99);

        em.getTransaction().begin();
        em.persist(book);
        em.getTransaction().commit();
    }

    public static void createNationalityPerson() {
        EntityManager em = PersistenceUtil.getEntityManager();

        Nationality nationality = new Nationality();
        nationality.setName("Brasil");

        Person person = new Person();
        person.setName("JUAN");
        person.setLastName("ALBORADO");

        NationalityPerson nationalityPerson = new NationalityPerson();
        nationalityPerson.setNationality(nationality);
        nationalityPerson.setPerson(person);
        nationalityPerson.setYear(2025);

        em.getTransaction().begin();
        em.persist(nationalityPerson);
        em.getTransaction().commit();
    }

    public static void getBook() {
        EntityManager em = PersistenceUtil.getEntityManager();

        BookKey bookKey = new BookKey(5001, "AAA");

        Book book = em.find(Book.class, bookKey);
        System.out.println(book);
    }
}