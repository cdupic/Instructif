/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package fr.insal.dupic.metier.service;


import fr.insal.dupic.dao.JpaUtil;
import fr.insal.dupic.dao.IntervenantDao;
import fr.insal.dupic.dao.MatieresDao;
import fr.insal.dupic.dao.NiveauDao;
import fr.insal.dupic.metier.modele.Autre;


import java.util.List;
import fr.insal.dupic.metier.modele.Enseignant;
import fr.insal.dupic.metier.modele.Etudiant;

import fr.insal.dupic.metier.modele.Matieres;
import fr.insal.dupic.metier.modele.Niveau;

import java.util.ArrayList;
import java.util.Arrays;



/**
 *
 * @author cdupic
 */
public class ServiceInitialisation {

    public ServiceInitialisation() {
        
    }
    

    public static boolean AjouterMatieres(){
        /* Ajoute les matières dans la db, renvoie false si a échoué,
        true autrement.        
        */
        boolean succes = true;
        
        try {
            
            
            Matieres new_matiere = null;
            
            List<String> matieres = Arrays.asList(
            "français",
            "mathématiques",
            "histoire-géographie",
            "enseignement moral et civique",
            "sciences et technologie",
            "arts plastiques",
            "éducation musicale",
            "allemand",
            "anglais",
            "espagnol",
            "physique-chimie",
            "technologie",
            "SVT",
            "EPS",
            "géopolitique et sciences politiques",
            "littérature et philosophie",
            "Langues littératures et cultures étrangères",
            "Numérique et sciences informatiques",
            "Sciences de la vie et de la Terre (SVT)",
            "Sciences de l'ingénieur",
            "Sciences économiques et sociales",
            "Arts (arts plastiques, arts du cirque , histoire de l’art, musique, danse, cinéma audiovisuel ou théâtre)",
            "Biologie-écologie",
            "Culture et sciences chorégraphiques musicales ou théâtrales",
            "Économie",
            "Droit",
            "Environnement du spectacle vivant",
            "Éducation physique, pratiques et culture sportives"
            );
            JpaUtil.creerContextePersistance();
            JpaUtil.ouvrirTransaction();
            
            for (String matiere : matieres) {
                new_matiere = new Matieres(matiere);
                MatieresDao.AjouterMatiere(new_matiere);

            }
            JpaUtil.validerTransaction();
        }
        catch (Exception ex) { // ça n'a pas marché, on affiche l'exception
            JpaUtil.annulerTransaction();
            ex.printStackTrace();
            succes = false;
                
        }
        finally { // dans tous les cas, on ferme l'entity manager
            JpaUtil.fermerContextePersistance();
        }
        return succes;
    }
    
    
    private static Matieres RechercherMatiere(String matiere){
        Matieres matiere_found;
        try {
            JpaUtil.creerContextePersistance();

            matiere_found = MatieresDao.findByTitre(matiere);
        }
        catch (Exception ex) { // ça n'a pas marché, on affiche l'exception
            ex.printStackTrace();
            System.out.println("Impossible de récupérer la matière " + matiere);
            matiere_found = null;
            
                
        }
        finally { // dans tous les cas, on ferme l'entity manager
            JpaUtil.fermerContextePersistance();

        }
        return matiere_found;
    }
    
    public static boolean AjouterNiveaux() {
        boolean succes = true;
        try {

            // SIXIÈME
            Niveau sixieme = new Niveau(1, "sixième");
            List<String> matieres6e = new ArrayList<>();
            matieres6e.add("français");
            matieres6e.add("mathématiques");
            matieres6e.add("histoire-géographie");
            matieres6e.add("enseignement moral et civique");
            matieres6e.add("sciences et technologie");
            matieres6e.add("arts plastiques");
            matieres6e.add("éducation musicale");
            matieres6e.add("allemand");
            matieres6e.add("anglais");
            matieres6e.add("espagnol");

            for (String nom : matieres6e) {
                Matieres m = ServiceInitialisation.RechercherMatiere(nom);
                if (m != null) {
                    sixieme.addCours(m);
                } else {
                    System.out.println(nom + " pas de correspondance");
                }
            }

            // CINQUIÈME
            Niveau cinquieme = new Niveau(2, "cinquieme");
            List<String> matieres5e = new ArrayList<>(matieres6e);
            matieres5e.add("physique-chimie");

            for (String nom : matieres5e) {
                Matieres m = ServiceInitialisation.RechercherMatiere(nom);
                if (m != null) {
                    cinquieme.addCours(m);
                } else {
                    System.out.println(nom + " pas de correspondance");
                }
            }

            // QUATRIÈME
            Niveau quatrieme = new Niveau(3, "quatrième");
            List<String> matieres4e = new ArrayList<>(matieres5e);
            matieres4e.add("technologie");

            for (String nom : matieres4e) {
                Matieres m = ServiceInitialisation.RechercherMatiere(nom);
                if (m != null) quatrieme.addCours(m);
            }

            // TROISIÈME
            Niveau troisieme = new Niveau(4, "troisième");
            List<String> matieres3e = new ArrayList<>(matieres4e);
            matieres3e.add("SVT");

            for (String nom : matieres3e) {
                Matieres m = ServiceInitialisation.RechercherMatiere(nom);
                if (m != null) troisieme.addCours(m);
            }

            // SECONDE
            Niveau seconde = new Niveau(5, "seconde");
            List<String> matieres2nde = Arrays.asList(
                "français", "mathématiques", "histoire-géographie",
                "enseignement moral et civique", "physique-chimie",
                "SVT", "EPS", "allemand", "anglais", "espagnol"
            );

            for (String nom : matieres2nde) {
                Matieres m = ServiceInitialisation.RechercherMatiere(nom);
                if (m != null) seconde.addCours(m);
            }

            // PREMIÈRE
            Niveau premiere = new Niveau(6, "première");
            String coursPremiere = "français, mathématiques, histoire-géographie, enseignement moral et civique, physique-chimie, SVT, EPS, allemand, anglais, espagnol, géopolitique et sciences politiques, littérature et philosophie, Langues littératures et cultures étrangères, Mathématiques, Numérique et sciences informatiques, Physique-chimie, Sciences de la vie et de la Terre (SVT), Sciences de l'ingénieur, Sciences économiques et sociales, Arts (arts plastiques, arts du cirque , histoire de l’art, musique, danse, cinéma audiovisuel ou théâtre), Biologie-écologie, Culture et sciences chorégraphiques musicales ou théâtrales, Économie, Droit, Environnement du spectacle vivant, Éducation physique, pratiques et culture sportives, Histoire-géographie";

            for (String nom : coursPremiere.split(",")) {
                Matieres m = ServiceInitialisation.RechercherMatiere(nom.trim());
                if (m != null) premiere.addCours(m);
            }

            // TERMINALE
            Niveau terminale = new Niveau(7, "terminale");
            for (String nom : coursPremiere.split(",")) {
                Matieres m = ServiceInitialisation.RechercherMatiere(nom.trim());
                if (m != null) terminale.addCours(m);
            }
            JpaUtil.creerContextePersistance();

            JpaUtil.ouvrirTransaction();

            NiveauDao.AjouterNiveau(sixieme);
            NiveauDao.AjouterNiveau(cinquieme);
            NiveauDao.AjouterNiveau(quatrieme);
            NiveauDao.AjouterNiveau(troisieme);
            NiveauDao.AjouterNiveau(seconde);
            NiveauDao.AjouterNiveau(premiere);
            NiveauDao.AjouterNiveau(terminale);

            JpaUtil.validerTransaction();
        } catch (Exception ex) {
            JpaUtil.annulerTransaction();
            ex.printStackTrace();
            succes = false;
        } finally {
            JpaUtil.fermerContextePersistance();
        }

        return succes;
    }
    
    public static boolean AjouterIntervenants(){
        /* Ajoute un intervenant dans la db, renvoie false si a échoué,
        true autrement.        
        */
        
        
        boolean succes = true;
        try {
            

            Enseignant e1 = new Enseignant("Lycée", "Dupont", "Alice", 30, "mdp1", "0600000001", Arrays.asList(1, 2), false);
            Enseignant e2 = new Enseignant("Collège", "Martin", "Bob", 40, "mdp2", "0600000002", Arrays.asList(3, 4), true);
            Enseignant e3 = new Enseignant("Université", "Durand", "Claire", 35, "mdp3", "0600000003", Arrays.asList(6), false);
            Enseignant e4 = new Enseignant("Lycée", "Bernard", "David", 45, "mdp4", "0600000004", Arrays.asList(7), false);
            Enseignant e5 = new Enseignant("Collège", "Morel", "Emma", 29, "mdp5", "0600000005", Arrays.asList(2, 3, 5), true);

            Etudiant e6 = new Etudiant("Maths", "X", "Petit", "Florian", 22, "mdp6", "0600000006", Arrays.asList(1), false);
            Etudiant e7 = new Etudiant("Info", "X", "Lemoine", "Gwen", 21, "mdp7", "0600000007", Arrays.asList(3, 4), true);
            Etudiant e8 = new Etudiant("Physique", "X", "Noir", "Hugo", 23, "mdp8", "0600000008", Arrays.asList(6), false);
            Etudiant e9 = new Etudiant("SVT", "X", "Faure", "Isabelle", 24, "mdp9", "0600000009", Arrays.asList(2, 5), false);
            Etudiant e10 = new Etudiant("Chimie", "X", "Simon", "Julien", 22, "mdp10", "0600000010", Arrays.asList(7), true);

            Autre a11 = new Autre("Retraité", "Mercier", "Karine", 60, "mdp11", "0600000011", Arrays.asList(1, 2, 3), false);
            Autre a12 = new Autre("Vacataire", "Henry", "Louis", 50, "mdp12", "0600000012", Arrays.asList(4, 5), false);
            Autre a13 = new Autre("Contractuel", "Barbier", "Manon", 33, "mdp13", "0600000013", Arrays.asList(6), false);
            Autre a14 = new Autre("Indépendant", "Pires", "Nicolas", 37, "mdp14", "0600000014", Arrays.asList(2, 3, 6), false);
            Autre a15 = new Autre("Vacataire", "Perrot", "Olivia", 42, "mdp15", "0600000015", Arrays.asList(7), true);

            Enseignant e16 = new Enseignant("Lycée", "Lopez", "Paul", 39, "mdp16", "0600000016", Arrays.asList(1, 4), false);
            Etudiant e17 = new Etudiant("Informatique", "X", "Rey", "Quentin", 20, "mdp17", "0600000017", Arrays.asList(3), true);
            Autre a18 = new Autre("Consultant", "Garcia", "Rita", 41, "mdp18", "0600000018", Arrays.asList(5, 6), false);
            Enseignant e19 = new Enseignant("Université", "Gomez", "Sophie", 31, "mdp19", "0600000019", Arrays.asList(7), true);
            Etudiant e20 = new Etudiant("Maths", "X", "Moreau", "Tom", 21, "mdp20", "0600000020", Arrays.asList(2, 4), false);
            
            JpaUtil.creerContextePersistance();
            JpaUtil.ouvrirTransaction();
            
            IntervenantDao.create(e1);
            IntervenantDao.create(e2);
            IntervenantDao.create(e3);
            IntervenantDao.create(e4);
            IntervenantDao.create(e5);
            IntervenantDao.create(e6);
            IntervenantDao.create(e7);
            IntervenantDao.create(e8);
            IntervenantDao.create(e9);
            IntervenantDao.create(e10);
            IntervenantDao.create(a11);
            IntervenantDao.create(a12);
            IntervenantDao.create(a13);
            IntervenantDao.create(a14);
            IntervenantDao.create(a15);
            IntervenantDao.create(e16);
            IntervenantDao.create(e17);
            IntervenantDao.create(a18);
            IntervenantDao.create(e19);
            IntervenantDao.create(e20);
            
            JpaUtil.validerTransaction();
        }
        catch (Exception ex) { // ça n'a pas marché, on affiche l'exception
            JpaUtil.annulerTransaction();
            ex.printStackTrace();
            succes = false;
                
        }
        finally { // dans tous les cas, on ferme l'entity manager
            JpaUtil.fermerContextePersistance();
        }   
        return succes;
    }
    
}
