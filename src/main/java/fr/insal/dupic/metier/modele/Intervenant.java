/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package fr.insal.dupic.metier.modele;

import java.util.List;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Inheritance;
import javax.persistence.InheritanceType;

@Entity
@Inheritance (strategy = InheritanceType.JOINED)
public class Intervenant {
    @Id
    @GeneratedValue(strategy=GenerationType.AUTO) // sorte d'auto incrément
    protected Long id;
           
    protected String nom;
    protected String prenom;
    protected Integer age;
    //TODO : Date naissance
    protected String mdp;
    
    @Column(nullable = false, unique=true)
    protected String tel;
    protected List<Integer> niveaux;
    protected int interventions; // nombre d'interventions qu'il a fait

    
    protected boolean occupe; //TODO : Valeur par défaut

    public Intervenant() {
    }

    public Intervenant(String nom, String prenom, Integer age, String mdp, String tel, List<Integer> niveaux, boolean occupe) {
        this.nom = nom;
        this.prenom = prenom;
        this.age = age;
        this.mdp = mdp;
        this.tel = tel;
        this.niveaux = niveaux;
        this.occupe = occupe;
        this.interventions = 0; // quand on l'ajoute dans la bd, il n'a encore fait aucune intervention
    }

    public String getMdp() {
        return mdp;
    }
    

    public int getInterventions() {
        return interventions;
    }

    public void setInterventions(int interventions) {
        this.interventions = interventions;
    }

    @Override
    public String toString() {
        return "Intervenant{" + "id=" + id + ", nom=" + nom + ", prenom=" + prenom + ", age=" + age + ", mdp=" + mdp + ", tel=" + tel + ", niveaux=" + niveaux + ", interventions=" + interventions + ", occupe=" + occupe + '}';
    }


    
    
    
    
    
    //TODO : Getters + Setters

    public String getTel() {
        return tel;
    }

    public String getPrenom() {
        return prenom;
    }

    public Long getId() {
        return id;
    }

    
    public List<Integer> getNiveaux() {
        return niveaux;
    }

    public void setOccupe(boolean occupe) {
        this.occupe = occupe;
    }

    public boolean isOccupe() {
        return occupe;
    }
    
    
    
    
    
    

    

    
}
