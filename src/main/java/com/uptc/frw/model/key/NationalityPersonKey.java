package com.uptc.frw.model.key;

import com.uptc.frw.model.Nationality;
import com.uptc.frw.model.Person;
import jakarta.persistence.IdClass;

import java.io.Serializable;

public class NationalityPersonKey implements Serializable {
    private Nationality nationality;
    private Person person;

    public NationalityPersonKey() {
    }

    public Nationality getNationality() {
        return nationality;
    }

    public void setNationality(Nationality nationality) {
        this.nationality = nationality;
    }

    public Person getPerson() {
        return person;
    }

    public void setPerson(Person person) {
        this.person = person;
    }
}
