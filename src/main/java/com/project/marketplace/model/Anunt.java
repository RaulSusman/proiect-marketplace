package com.project.marketplace.model;

import jakarta.persistence.*;

@Entity
public class Anunt {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String titlu;
    @Column(length = 2000)
    private String descriere;
    private String categorie;
    private String oras;
    private String vanzator;
    private Double pret;

    public Anunt(){
    }

    public Long getId() {
        return id;
    }

    public String getTitlu() {
        return titlu;
    }

    public String getDescriere() {
        return descriere;
    }

    public String getCategorie() {
        return categorie;
    }

    public String getOras() {
        return oras;
    }

    public String getVanzator() {
        return vanzator;
    }

    public Double getPret() {
        return pret;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setTitlu(String titlu) {
        this.titlu = titlu;
    }

    public void setDescriere(String descriere) {
        this.descriere = descriere;
    }

    public void setCategorie(String categorie) {
        this.categorie = categorie;
    }

    public void setOras(String oras) {
        this.oras = oras;
    }

    public void setVanzator(String vanzator) {
        this.vanzator = vanzator;
    }

    public void setPret(Double pret) {
        this.pret = pret;
    }
}
