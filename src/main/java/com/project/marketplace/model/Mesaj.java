package com.project.marketplace.model;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
public class Mesaj {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String expeditor;
    private String destinatar;
    @Column(length = 1000)
    private String continut;
    private LocalDateTime dataTrimiterii;
    @ManyToOne
    @JoinColumn(name = "anunt_id")
    private Anunt anunt;

    public Mesaj() {
    }

    public Long getId() {
        return id;
    }

    public String getExpeditor() {
        return expeditor;
    }

    public String getDestinatar() {
        return destinatar;
    }

    public String getContinut() {
        return continut;
    }

    public LocalDateTime getDataTrimiterii() {
        return dataTrimiterii;
    }

    public Anunt getAnunt() {
        return anunt;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setExpeditor(String expeditor) {
        this.expeditor = expeditor;
    }

    public void setDestinatar(String destinatar) {
        this.destinatar = destinatar;
    }

    public void setContinut(String continut) {
        this.continut = continut;
    }

    public void setDataTrimiterii(LocalDateTime dataTrimiterii) {
        this.dataTrimiterii = dataTrimiterii;
    }

    public void setAnunt(Anunt anunt) {
        this.anunt = anunt;
    }
}
