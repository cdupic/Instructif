/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package fr.insal.dupic.dao;

import fr.insal.dupic.metier.modele.Matieres;
import java.util.List;
import fr.insal.dupic.metier.modele.Niveau;

/**
 *
 * @author cdupic
 */
public class NiveauDao {
    
    public static void AjouterNiveau(Niveau niveau){
        JpaUtil.obtenirContextePersistance().persist(niveau);

    }
    public static Niveau NiveauExists(int id){
        return JpaUtil.obtenirContextePersistance().find(Niveau.class, id);

    }
    
    public static List<Matieres> GetMatieresNiveau(int id) {
         List<Matieres>  matieres = JpaUtil.obtenirContextePersistance().createQuery(
                    "SELECT m FROM Niveau n JOIN n.classe m WHERE n.id = :id", Matieres.class)
                    .setParameter("id", id)
                    .getResultList();

        return matieres;
    }
    
    public static Niveau GetNiveau(String classe){
        if (classe == "sixième"){
            return JpaUtil.obtenirContextePersistance().find(Niveau.class, 1);
        }
        else if (classe == "cinquième"){
            return JpaUtil.obtenirContextePersistance().find(Niveau.class, 2);
        }
        else if (classe == "quatrième"){
            return JpaUtil.obtenirContextePersistance().find(Niveau.class, 3);
        }
        else if (classe == "troisième"){
            return JpaUtil.obtenirContextePersistance().find(Niveau.class, 4);
        }
        else if (classe == "seconde"){
            return JpaUtil.obtenirContextePersistance().find(Niveau.class, 5);
        }
        else if (classe == "première"){
            return JpaUtil.obtenirContextePersistance().find(Niveau.class, 6);
        }
        else {
            return JpaUtil.obtenirContextePersistance().find(Niveau.class, 7);
        }

    }

}
