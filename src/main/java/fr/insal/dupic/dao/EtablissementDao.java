/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package fr.insal.dupic.dao;

import java.util.List;
import javax.persistence.TypedQuery;
import fr.insal.dupic.metier.modele.Etablissement;

/**
 *
 * @author cdupic
 */
public class EtablissementDao {
    
    public static Etablissement EtablissementExists(String UAI){
        /* Recherche un établissement dans la bd, renvoie null si ça marche pas
        
        */
        return JpaUtil.obtenirContextePersistance().find(Etablissement.class, UAI);

    }
    public static void PersisterEtablissement(Etablissement etablissement){
        /* ajoute un établissement dans la bd 
        
        */
        JpaUtil.obtenirContextePersistance().persist(etablissement);

    }
    
    public static void UpdateStatistiques(Etablissement etablissement){
        /* update le nb d'intervention et la durée d'intervention faite pour des élèves de cet établissement
        
        */             
        JpaUtil.obtenirContextePersistance().merge(etablissement);
    }
    
    public static List<Etablissement> findAll(){
        /* retourne la liste de tous les établissement */
        String s = "select e from Etablissement e order by e.UAI asc";
        TypedQuery query = JpaUtil.obtenirContextePersistance().createQuery(s, Etablissement.class);
        return query.getResultList();
    }
}
