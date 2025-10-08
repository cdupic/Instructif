package fr.insal.dupic.metier.modele;

import com.google.maps.model.LatLng;
import javax.persistence.*;
/**
 *
 * @author cdupic
 */
@Entity
public class Etablissement {
    @Id
    private String UAI;
    @Column(nullable = false)
    private String nom;
    @Column(nullable = false)
    private String ips;
    @Column(nullable = false)
    private LatLng latlng;
    @Column(nullable = false)
    private int nb_interventions;
    @Column(nullable = false)
    private float length;
    
    public Etablissement() {
    }

    public Etablissement(String UAI, String nom, String ips, LatLng coord, int nb_interventions, float length) {
        this.UAI = UAI;
        this.nom = nom;
        this.ips = ips;
        this.latlng = coord;
        this.nb_interventions = nb_interventions;
        this.length = length;
    }

    public String getNom() {
        return nom;
    }

    public String getUAI() {
        return UAI;
    }

    public String getIps() {
        return ips;
    }

    public LatLng getLatLng() {
        return latlng;
    }

    public int getNb_interventions() {
        return nb_interventions;
    }

    public float getLength() {
        return length;
    }

    public void setUAI(String UAI) {
        this.UAI = UAI;
    }
    
    public void setNom(String nom) {
        this.nom = nom;
    }

    public void setIps(String ips) {
        this.ips = ips;
    }
   
    public void setLatLng(LatLng latlng) {
        this.latlng = latlng;
    }

    public void setNb_interventions(int nb_interventions) {
        this.nb_interventions = nb_interventions;
    }

    public void setLength(float length) {
        this.length = length;
    }

    @Override
    public String toString() {
        return "Etablissement{" + "UAI=" + UAI + ", nom=" + nom + ", ips=" + ips + ", coord=" + latlng + ", nb_interventions=" + nb_interventions + ", total_length=" + length + "| avg_length " + length/nb_interventions + '}';
    }
    
    //Méthodes pour récupérer les infos complémentaire sur la carte (statistiques, etc.)
    public double getLatitude(){
        return latlng.lat;
    }
    
    public double getLongitude(){
        return latlng.lng;
    }
    
    public double getDureeMoyenne(){
        return length / nb_interventions;
    }
    


    
    
    
  
}
