/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package fr.insal.dupic.dao;

import fr.insal.dupic.metier.modele.Eleve;

/**
 *
 * @author cdupic
 */
public class EleveDao {
    
    public static void PersisterEleve(Eleve eleve){
        JpaUtil.obtenirContextePersistance().persist(eleve);

    }
    public static Eleve IdentifyEleve(String mail, String mdp){
        Eleve eleve = JpaUtil.obtenirContextePersistance().createQuery(
            "SELECT i FROM Eleve i WHERE i.mail = :mail AND i.mdp = :mdp", Eleve.class)
            .setParameter("mail", mail).setParameter("mdp", mdp)
            .getSingleResult();
        
        return eleve;
        
    }
    
    public static Eleve findById(Long id){
        return JpaUtil.obtenirContextePersistance().find(Eleve.class, id);

    }
    
    

}
