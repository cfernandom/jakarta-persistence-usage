package com.uptc.frw.main;

import com.uptc.frw.conf.PersistenceUtil;
import com.uptc.frw.model.*;
import jakarta.persistence.EntityManager;

import java.util.Date;

public class Executor {
    public static void main(String[] args) {
        EntityManager em = PersistenceUtil.getEntityManager();

        em.getTransaction().begin();

        Person person = new Person();
        person.setId(3);
        person.setName("Felipe");
        person.setLastName("Moreno");
        person.setNationality("Colombia");
        em.persist(person);

        Bill bill = new Bill();
        bill.setId(3);
        bill.setDate(new Date());
        bill.setPerson(person);
        em.persist(bill);

        em.getTransaction().commit();
    }

    public static void testEntity() {
        EntityManager em = PersistenceUtil.getEntityManager();

        Person person = em.find(Person.class, 1);
        System.out.println(person);

        Book book = em.find(Book.class, 1);
        System.out.println(book);

        Edition edition = em.find(Edition.class, 1);
        System.out.println(edition);

        Bill bill = em.find(Bill.class, 1);
        System.out.println(bill);

        BillDetail billDetail = em.find(BillDetail.class, 1);
        System.out.println(billDetail);
    }

    public static void createPerson() {
        EntityManager em = PersistenceUtil.getEntityManager();

        Person person = new Person();
        person.setId(2);
        person.setName("Gabriel");
        person.setLastName("García Marquez");
        person.setNationality("Colombia");
        em.getTransaction().begin();
        em.persist(person);
        em.getTransaction().commit();
        System.out.println(person);
    }

    public static void refreshPerson() {
        EntityManager em = PersistenceUtil.getEntityManager();

        Person person = em.find(Person.class, 1);
        em.getTransaction().begin();
        person.setName("Cristhian Fernando");
        em.refresh(person);
        em.getTransaction().commit();
    }

    public static void deletePerson() {
        EntityManager em = PersistenceUtil.getEntityManager();

        Person person = em.find(Person.class, 2);
        em.getTransaction().begin();
        em.remove(person);
        em.getTransaction().commit();
    }

    public static void removeAndPersistPerson() {
        EntityManager em = PersistenceUtil.getEntityManager();

        Person person = em.find(Person.class, 2);
        em.getTransaction().begin();
        em.remove(person);
        person.setName("Camilo");
        em.persist(person);
        em.getTransaction().commit();
    }

    public static void detachAndMergePerson() {
        EntityManager em = PersistenceUtil.getEntityManager();

        Person person = em.find(Person.class, 1);
        System.out.println(person);

        em.getTransaction().begin();
        person.setNationality("Paraguay");
        em.detach(person);
        person.setName("Fern");
        em.merge(person);
        em.getTransaction().commit();
        System.out.println(person);
    }

    public static void testMappings() {
        EntityManager em = PersistenceUtil.getEntityManager();

        Edition edition = em.find(Edition.class, 1);
        System.out.println(edition);
        System.out.println(edition.getBook());

        Book book = em.find(Book.class, 1);
        System.out.println(book);
        System.out.println(book.getEdition());

        Person person = em.find(Person.class, 1);
        System.out.println(person.getBills());
        Bill bill = em.find(Bill.class, 1);
        System.out.println(bill.getPerson());

        BillDetail billDetail = em.find(BillDetail.class, 1);
        System.out.println(billDetail.getBill());
        System.out.println(bill.getBillDetails());
        System.out.println(person.getBills());

        System.out.println(billDetail.getBook());
        System.out.println(book.getBillDetails());
    }

    public static void createAuthorBook() {
        EntityManager em = PersistenceUtil.getEntityManager();

        Person person = em.find(Person.class, 1);
        Book book = em.find(Book.class, 1);

        em.getTransaction().begin();
        // person.getBooks().add(book); // no funciona desde la entidad que seleccionamos como independiente
        book.getAuthors().add(person);
        em.persist(person);
        em.persist(book);
        em.getTransaction().commit();
    }
}