/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package fr.insal.dupic.dao;

import fr.insal.dupic.metier.modele.Intervention;
import java.util.List;

/**
 *
 * @author jguedira
 */
public class InterventionDao {
    public static void create(Intervention intervention){
        JpaUtil.obtenirContextePersistance().persist(intervention);
    }
    public static void update(Intervention intervention){
        JpaUtil.obtenirContextePersistance().merge(intervention);
    }
    public static boolean EleveSuitIntervention(Long id){
    List<Intervention> interventions = JpaUtil.obtenirContextePersistance().createQuery(
            "SELECT i FROM Intervention i WHERE i.eleve.id = :id AND i.statut <> 2", Intervention.class)
            .setParameter("id", id)
            .getResultList();

    return !interventions.isEmpty();
    }
    
    public static Intervention RecupererInterventionIntervenant(Long id){
    Intervention intervention = JpaUtil.obtenirContextePersistance().createQuery(
            "SELECT i FROM Intervention i WHERE i.intervenant.id = :id AND i.statut=0", Intervention.class)
            .setParameter("id", id)
            .getSingleResult();

    return intervention;
    }
    public static List<Intervention> RecupererListeInterventionsIntervenant(Long id){
    List<Intervention> interventions = JpaUtil.obtenirContextePersistance().createQuery(
            "SELECT i FROM Intervention i WHERE i.intervenant.id = :id", Intervention.class)
            .setParameter("id", id)
            .getResultList();

    return interventions;
    }
    
    public static List<Intervention> RecupererListeInterventionsEleve(Long id){
    List<Intervention> interventions = JpaUtil.obtenirContextePersistance().createQuery(
            "SELECT i FROM Intervention i WHERE i.eleve.id = :id AND i.statut=2", Intervention.class)
            .setParameter("id", id)
            .getResultList();

    return interventions;
    }
    
    public static Intervention RecupererInterventionEleve(Long id){
    Intervention intervention = JpaUtil.obtenirContextePersistance().createQuery(
            "SELECT i FROM Intervention i WHERE i.eleve.id = :id AND i.statut=0", Intervention.class)
            .setParameter("id", id)
            .getSingleResult();

    return intervention;
    }
    
    
    
    
}//TODO : Faire les autres méthodes CRUD
