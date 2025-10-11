package com.uptc.frw.main;

import com.uptc.frw.conf.PersistenceUtil;
import com.uptc.frw.model.*;
import com.uptc.frw.model.key.BookKey;
import jakarta.persistence.EntityManager;

import java.util.ArrayList;
import java.util.Date;

public class Executor {
    public static void main(String[] args) {
        EntityManager em = PersistenceUtil.getEntityManager();
        //Person persona1 = em.find(Person.class, 6001);
        //System.out.println(persona1);
        //System.out.println(persona1.getBills());

        Bill bill1 = em.find(Bill.class, 2010);
        System.out.println(bill1);
        System.out.println(bill1.getPerson()); // Cargas Eager

        Person persona1 = em.find(Person.class, 6001);
        System.out.println(persona1); // Cargas Eager
    }

    public static void deleteBill() {
        EntityManager em = PersistenceUtil.getEntityManager();

        Bill bill = em.find(Bill.class, 2001);
        em.getTransaction().begin();
        em.remove(bill);
        em.getTransaction().commit();
    }

    public static void createBill() {
        EntityManager em = PersistenceUtil.getEntityManager();

        Person person1 = em.getReference(Person.class, 6001);

        BookKey bookKey = new BookKey(5001, "AAA");
        // Book book = em.find(Book.class, bookKey);
        Book book = em.getReference(Book.class, bookKey);

        Bill bill = new Bill();
        bill.setDate(new Date());
        bill.setPerson(person1);

        bill.setBillDetails(new ArrayList<>());

        for (int i = 0; i < 100; i++) {
            BillDetail billDetail = new BillDetail();
            billDetail.setBook(book);
            billDetail.setQuantity(i+1);
            billDetail.setBill(bill);
            bill.getBillDetails().add(billDetail);
        }

        em.getTransaction().begin();
        em.persist(bill);
        em.getTransaction().commit();

        System.out.println(person1); // Lazy load
        System.out.println(book); // lazy load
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