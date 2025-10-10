package com.uptc.frw.main;

import com.uptc.frw.conf.PersistenceUtil;
import com.uptc.frw.model.*;
import jakarta.persistence.EntityManager;

import java.util.Date;

public class Executor {
    public static void main(String[] args) {
        EntityManager em = PersistenceUtil.getEntityManager();

        Nationality nationality = new Nationality();
        nationality.setName("Colombia");

        em.getTransaction().begin();
        em.persist(nationality);
        em.getTransaction().commit();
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

}