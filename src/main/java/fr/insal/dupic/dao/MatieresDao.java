/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package fr.insal.dupic.dao;

import fr.insal.dupic.metier.modele.Matieres;
import java.util.List;
import javax.persistence.TypedQuery;


/**
 *
 * @author cdupic
 */
public class MatieresDao {
    
    public static void AjouterMatiere(Matieres matiere){
        JpaUtil.obtenirContextePersistance().persist(matiere);

    }
    
    
    
    public static List<Matieres> findAll() {
        String s = "SELECT m from Matieres m";
        TypedQuery<Matieres> query = JpaUtil.obtenirContextePersistance().createQuery(s, Matieres.class);
        List<Matieres> matieres = query.getResultList();
        for (Matieres matiere : matieres) {
                matiere.toString();
            }
        return matieres;
    }
    
    public static Matieres findByTitre(String nom){
        return JpaUtil.obtenirContextePersistance().find(Matieres.class, nom);

    }

}
