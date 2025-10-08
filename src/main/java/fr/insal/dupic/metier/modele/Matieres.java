package fr.insal.dupic.metier.modele;


import javax.persistence.*;
/**
 *
 * @author cdupic
 */
@Entity
public class Matieres {
    @Id
    private String titre;
    
    
    
    public Matieres(){
        
    }

    public Matieres(String titre) {
        this.titre = titre;
    }

    public String getTitre() {
        return titre;
    }

    public void setTitre(String titre) {
        this.titre = titre;
    }

    @Override
    public String toString() {
        return "Matieres{" + "titre=" + titre + '}';
    }

    
    
    
    
    
    
    
   

    
    
    
    
    
    



    
    
    
  
}
