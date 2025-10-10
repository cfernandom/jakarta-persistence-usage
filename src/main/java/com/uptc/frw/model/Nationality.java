package com.uptc.frw.model;

import jakarta.persistence.*;

@Entity
@Table(name = "NACIONALIDADES")
public class Nationality {
    @Id
    @Column(name = "ID_NACIONALIDAD")
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "nationality")
    @SequenceGenerator(name = "nationality", sequenceName = "NACIONALIDADES_SEQ", allocationSize = 1)
    private long id;
    @Column(name = "NOMBRE_NACIONALIDAD")
    private String name;

    public Nationality() {}

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    @Override
    public String toString() {
        return "Nationality{" +
                "id=" + id +
                ", name='" + name + '\'' +
                '}';
    }
}
