/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.tg.univlome.epl.devise.configapi;

import com.tg.univlome.epl.devise.model.Devise;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/**
 *Configuration et appel d'api
 * 
 * @author johnny
 */
public class DeviseApi {
    private static final String API_BASE_URL ="https://v6.exchangerate-api.com/v6/8079c849a70664c0c7965914/latest/USD";
    private static final String API_KEY ="8079c849a70664c0c7965914";
    
  /**
   * Récupèration du taux de change pour une devise
   * 
     * @param codeDevise le code de la devise
     * @return le taux de change
   */ 
    public BigDecimal takeTauxChange(String codeDevise){
        
        return null;
        
    }
        
 
    
    /**
     * Récupèration des informations d'une devise
     * 
     * @param codeDevise le code de la devise
     * @return l'objet Devise
     */
    public Devise takeDevise(String codeDevise) {
        
        return null;
        
    }
    
    /**
     * Récupèration de la liste des devises disponibles
     * 
     * @return liste des devises
     */
    public List<Devise> takeDevisesDisponibles() {
        
        List<Devise> devises = new ArrayList<>();

        return devises;
        
    }
    
    /**
     * Obtient le nom complet d'une devise
     * 
     * @param codeDevise le code de la devise
     * @return le nom de la devise
     */
    private String getNomDevise(String codeDevise) {
        
        return codeDevise;
    }
    
    /**
     * Obtient le symbole d'une devise
     * 
     * @param codeDevise le code de la devise
     * @return le symbole de la devise
     */
    private String getSymboleDevise(String codeDevise) {
        
        return codeDevise;
    }
}
