package fr.insal.dupic.metier.modele;

import java.util.List;
import javax.persistence.Entity;


@Entity
public class Etudiant extends Intervenant{
    private String specialite;
    private String universite;

    
    
    public Etudiant(String specialite, String universite) {
        this.specialite = specialite;
        this.universite = universite;
    }
    
    public Etudiant(){
        
    }

    public Etudiant(String specialite, String universite, String nom, String prenom, Integer age, String mdp, String tel, List<Integer> niveaux, boolean occupe) {
        super(nom, prenom, age, mdp, tel, niveaux, occupe);
        this.specialite = specialite;
        this.universite = universite;
    }

    @Override
    public String toString() {
        return "Etudiant{" + "id= " + id + ",nom=" + nom + ", prenom=" + prenom + ", age=" + age + ", mdp=" + mdp + ", tel=" + tel + ", niveaux=" + niveaux + ", occupe=" + occupe + ", spécialité=" + specialite + ", université=" + universite + '}';
    }

    
}