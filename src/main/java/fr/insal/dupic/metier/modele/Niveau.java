package fr.insal.dupic.metier.modele;

import java.util.ArrayList;
import java.util.List;
import javax.persistence.*;
/**
 *
 * @author cdupic
 */
@Entity
public class Niveau {
    @Id
    private int id; // niveau de la classe, de 0 pour la terminale à 6 pour la sixième
    @Column(nullable = false)    
    private String titre;
    
    @ManyToMany()
    List<Matieres> classe = new ArrayList();

    
    public Niveau(){
        
    }
    public Niveau(int id, String titre) {
        this.id = id;
        this.titre = titre;
    }

    public int getId() {
        return id;
    }

   

    public String getTitre() {
        return titre;
    }

    
    public void setId(int id) {
        this.id = id;
    }

    public List<Matieres> getClasses() {
        return this.classe;
    }
    public void addCours(Matieres matiere) {
        this.classe.add(matiere);
    }

    @Override
    public String toString() {
        return "Niveau{" + "titre=" + titre + ", classe=" + classe + '}';
    }
    


    
    
    
    
    
    



    
    
    
  
}
