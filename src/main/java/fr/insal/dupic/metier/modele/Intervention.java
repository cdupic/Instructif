/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package fr.insal.dupic.metier.modele;

import java.util.Date;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.ManyToOne;
import javax.persistence.Temporal;

@Entity
public class Intervention {
    @Id
    @GeneratedValue(strategy=GenerationType.AUTO) // sorte d'auto incrément
    private Long id;
           
    private Integer duree;
    private String bilan; // fait par l'enseignant
    private String evaluation; // fait par l'élève
    private String description;
    private int statut; // 0 : en attente,  1 : en cours, 2 : terminée
    //private String dateDeb; // Date, avec jva.util.Date
    @Temporal(javax.persistence.TemporalType.TIMESTAMP)
    private Date dateDeb;
    
   
    
    @ManyToOne
    private Eleve eleve;
    
    @ManyToOne
    private Intervenant intervenant;
    
    @ManyToOne
    private Matieres matiere;
    

    public Intervention() {
    }

    public Intervention(Integer duree, String bilan, Matieres matiere, String description, int statut, Date dateDeb, Eleve eleve, Intervenant intervenant, String evaluation) {
        this.duree = duree;
        this.bilan = bilan;
        this.matiere = matiere;
        this.description = description;
        this.statut = statut;
        this.dateDeb = dateDeb;
        this.eleve = eleve;
        this.intervenant = intervenant;
        this.evaluation = evaluation;
    }

    

    public Integer getDuree() {
        return duree;
    }

    public String getBilan() {
        return bilan;
    }

    public Matieres getMatiere() {
        return matiere;
    }

    public String getDescription() {
        return description;
    }

    public int getStatut() {
        return statut;
    }

    public Date getDateDeb() {
        return dateDeb;
    }

    

    public Eleve getEleve() {
        return eleve;
    }

    public Intervenant getIntervenant() {
        return intervenant;
    }

    public String getEvaluation() {
        return evaluation;
    }

    public void setDuree(Integer duree) {
        this.duree = duree;
    }

    public void setBilan(String bilan) {
        this.bilan = bilan;
    }

    public void setEvaluation(String evaluation) {
        this.evaluation = evaluation;
    }

    public void setMatiere(Matieres matiere) {
        this.matiere = matiere;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setStatut(int statut) {
        this.statut = statut;
    }

    public void setDateDeb(Date dateDeb) {
        this.dateDeb = dateDeb;
    }

    public void setEleve(Eleve eleve) {
        this.eleve = eleve;
    }

    public void setIntervenant(Intervenant intervenant) {
        this.intervenant = intervenant;
    }
    
    

    @Override
    public String toString() {
        return "Intervention{" + "duree=" + duree + ", bilan=" + bilan + ", evaluation=" + evaluation + ", matiere=" + matiere.toString() + ", description=" + description + ", statut=" + statut + ", dateDeb=" + dateDeb + ", eleve=" + eleve + ", intervenant=" + intervenant + '}';
    }
    
    

    

    

    
    
    
    
}
