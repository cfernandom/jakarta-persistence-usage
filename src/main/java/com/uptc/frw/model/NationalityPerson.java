package com.uptc.frw.model;

import com.uptc.frw.model.key.NationalityPersonKey;
import jakarta.persistence.*;

@Entity
@Table(name = "NACIONALIDADES_PERSONAS")
@IdClass(NationalityPersonKey.class)
public class NationalityPerson {
    @Id
    @ManyToOne(cascade = {CascadeType.PERSIST})
    @JoinColumn(name = "ID_NACIONALIDAD")
    private Nationality nationality;
    @Id
    @ManyToOne(cascade = {CascadeType.PERSIST})
    @JoinColumn(name = "ID_PERSONA")
    private Person person;
    @Column(name = "ID_PERSONA", updatable = false, insertable = false)
    private long idPerson;
    @Column(name = "ID_NACIONALIDAD", updatable = false, insertable = false)
    private long idNationality;
    @Column(name = "ANIO")
    private int year;

    public NationalityPerson() {}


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

    public long getIdNationality() {
        return idNationality;
    }

    public void setIdNationality(long idNationality) {
        this.idNationality = idNationality;
    }

    public long getIdPerson() {
        return idPerson;
    }

    public void setIdPerson(long idPerson) {
        this.idPerson = idPerson;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    @Override
    public String toString() {
        return "NationalityPerson{" +
                "idNationality=" + idNationality +
                ", idPerson=" + idPerson +
                ", year=" + year +
                '}';
    }
}
