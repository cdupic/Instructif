/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package fr.insal.dupic.metier.modele;

import java.util.List;
import javax.persistence.Entity;


@Entity
public class Enseignant extends Intervenant{
    private String typeEta;

    public Enseignant(String typeEta) {
        this.typeEta = typeEta;
    }

    public Enseignant() {
    }

    public Enseignant(String typeEta, String nom, String prenom, Integer age, String mdp, String tel, List<Integer> niveaux, boolean occupe) {
        super(nom, prenom, age, mdp, tel, niveaux, occupe);
        this.typeEta = typeEta;
    }

    @Override
    public String toString() {
        return "Enseignant{" + "nom=" + nom + ", prenom=" + prenom + ", age=" + age + ", mdp=" + mdp + ", tel=" + tel + ", niveaux=" + niveaux + ", occupe=" + occupe + ", typeEta=" + typeEta + '}';
    }

    
}
