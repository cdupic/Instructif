package fr.insal.dupic.metier.modele;

import javax.persistence.*;
/**
 *
 * @author cdupic
 */
@Entity
public class Eleve {
    @Id
    @GeneratedValue(strategy=GenerationType.AUTO) // sorte d'auto incrément  
    private Long id;
    @Column(nullable = false, unique = true)    
    private String mail;
    @Column(nullable = false)
    private String nom;
    @Column(nullable = false)
    private String prenom;
    @Column(nullable = false)
    private int age;
    @Column(nullable = false)
    private String mdp;
    
    
    @ManyToOne
    private Etablissement etablissement;
    
    @ManyToOne
    private Niveau niveau;
    
    public Eleve() {
    }

    public Eleve(String mail, String nom, String prenom, int age, String motDePasse, Etablissement etablissement, Niveau niveau) {
        this.mail = mail;
        this.nom = nom;
        this.prenom = prenom;
        this.age = age;
        this.mdp = motDePasse;
        this.etablissement = etablissement;
        this.niveau = niveau;
    }

    public Long getId() {
        return id;
    }


    

  

    



    public String getMail() {
        return mail;
    }

    public String getNom() {
        return nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public int getAge() {
        return age;
    }

    public Etablissement getEtablissement() {
        return etablissement;
    }

    public Niveau getNiveau() {
        return niveau;
    }
    
    

    
    

    public void setMail(String mail) {
        this.mail = mail;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setMdp(String mdp) {
        this.mdp = mdp;
    }

    public void setEtablissement(Etablissement etablissement) {
        this.etablissement = etablissement;
    }
    

    
    @Override
    public String toString() {
        return "Eleve{" + "id=" + id + ", mail=" + mail + ", nom=" + nom + ", prenom=" + prenom + ", age=" + age + ", motDePasse=" + mdp + ", etablissement=" + etablissement + ", niveau=" + niveau + '}';
    }

    
    
    
    
    


    


    
    
    
  
}
