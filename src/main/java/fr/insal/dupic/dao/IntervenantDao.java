/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package fr.insal.dupic.dao;

import fr.insal.dupic.metier.modele.Intervenant;
import java.util.List;
import javax.persistence.TypedQuery;

/**
 *
 * @author jguedira
 */
public class IntervenantDao {
    
    public static void create(Intervenant intervenant){
        JpaUtil.obtenirContextePersistance().persist(intervenant);
    }
    
    public static void update(Intervenant intervenant){
        JpaUtil.obtenirContextePersistance().merge(intervenant);
    }
    
    public static Intervenant getFirstAvailableIntervenant(int niveau) {
    TypedQuery<Intervenant> query = JpaUtil.obtenirContextePersistance().createQuery(
        "SELECT i FROM Intervenant i WHERE i.occupe = false ORDER BY i.interventions ASC",
        Intervenant.class
    );
    List<Intervenant> intervenants = query.getResultList();
    Intervenant intervenant = null;
    for (Intervenant i : intervenants) {
        if (i.getNiveaux() != null && i.getNiveaux().contains(niveau)) {
            intervenant = i; // le premier qui a ce niveau
            break;
        }
    }
    return intervenant; // aucun intervenant trouvé
    }
    
    public static Intervenant findbyid(Long id){
        return JpaUtil.obtenirContextePersistance().find(Intervenant.class, id);

    }
    
    public static Intervenant IdentifyIntervenant(String tel, String mdp){
        Intervenant intervenant = JpaUtil.obtenirContextePersistance().createQuery(
            "SELECT i FROM Intervenant i WHERE i.tel = :tel AND i.mdp = :mdp", Intervenant.class)
            .setParameter("tel", tel).setParameter("mdp", mdp)
            .getSingleResult();
        
        return intervenant;
        
    }
}
