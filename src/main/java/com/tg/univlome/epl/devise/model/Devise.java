/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.tg.univlome.epl.devise.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Représente une devise avec son taux de change
 *
 * @author johnny
 */
public class Devise {
    
    private String code;
    private String nom;
    private String symbole;
    private BigDecimal tauxChange;
    private LocalDateTime derniereMiseAJour;

    
    /**
     * Instancie un objet <code>Devise</code> vierge. 
     */
    public Devise() {
    }

    public Devise(String code, String nom, String symbole, BigDecimal tauxChange, LocalDateTime derniereMiseAJour) {
        this.code = code;
        this.nom = nom;
        this.symbole = symbole;
        this.tauxChange = tauxChange;
        this.derniereMiseAJour = derniereMiseAJour;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getSymbole() {
        return symbole;
    }

    public void setSymbole(String symbole) {
        this.symbole = symbole;
    }

    public BigDecimal getTauxChange() {
        return tauxChange;
    }

    public void setTauxChange(BigDecimal tauxChange) {
        this.tauxChange = tauxChange;
    }

    public LocalDateTime getDerniereMiseAJour() {
        return derniereMiseAJour;
    }

    public void setDerniereMiseAJour(LocalDateTime derniereMiseAJour) {
        this.derniereMiseAJour = derniereMiseAJour;
    }

    @Override
    public String toString() {
        return "Devise{" + 
                "code=" + code + 
                ", nom=" + nom + 
                ", symbole=" + symbole + 
                ", tauxChange=" + tauxChange + 
                ", derniereMiseAJour=" + derniereMiseAJour + '}';
    }
    
    
}
