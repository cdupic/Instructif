package fr.insal.dupic.metier.modele;

import java.util.List;
import javax.persistence.Entity;


@Entity
public class Autre extends Intervenant{
    private String activite;

    
    public Autre(String activite) {
        this.activite = activite;
    }
    
    public Autre(){

    }
    
    public Autre(String activite, String nom, String prenom, Integer age, String mdp, String tel, List<Integer> niveaux, boolean occupe) {
        super(nom, prenom, age, mdp, tel, niveaux, occupe);
        this.activite = activite;
    }
    
    

    @Override
    public String toString() {
        return "Autre{" + "nom=" + nom + ", prenom=" + prenom + ", age=" + age + ", mdp=" + mdp + ", tel=" + tel + ", niveaux=" + niveaux + ", occupe=" + occupe + ", activité=" + activite + '}';
    }

    
}