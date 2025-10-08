/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package fr.insal.dupic.metier.service;

import com.google.maps.model.LatLng;
import static fr.insal.dupic.console.Main.getDate;
import fr.insal.dupic.dao.JpaUtil;
import fr.insal.dupic.dao.EleveDao;
import fr.insal.dupic.dao.EtablissementDao;
import fr.insal.dupic.dao.IntervenantDao;
import fr.insal.dupic.dao.InterventionDao;
import fr.insal.dupic.dao.NiveauDao;


import java.util.List;
import fr.insal.dupic.metier.modele.Eleve;
import fr.insal.dupic.metier.modele.Etablissement;
import fr.insal.dupic.metier.modele.Intervenant;
import fr.insal.dupic.metier.modele.Intervention;
import fr.insal.dupic.metier.modele.Matieres;
import fr.insal.dupic.metier.modele.Niveau;
import fr.insal.dupic.util.EducNetApi;
import fr.insal.dupic.util.GeoNetApi;

import fr.insal.dupic.util.Message;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.concurrent.TimeUnit;


/**
 *
 * @author cdupic
 */
public class Service {

    public Service() {
    }
    
    
    public static boolean inscrireEleve(Eleve eleve, String UAI){
        /* Méthode permettant d'inscrire un élève, renvoie false si a échoué, 
        true autrement. Avant d'ajouter l'élève, on vérifie que son école est 
        déjà dans la db, sinon on l'ajoute.        
        */
        
        boolean school_exist_in_db = true;
        boolean succes = true;

        
        try {
            JpaUtil.creerContextePersistance();
            JpaUtil.ouvrirTransaction();
            
            // VERIFICATION QUE SON ETABLISSEMENT EXISTE

            if (EtablissementDao.EtablissementExists(UAI) == null){
                school_exist_in_db = false;
                EducNetApi api = new EducNetApi();

                List<String> result = api.getInformationEtablissement(UAI);
                if (result != null) {
                    String uai = result.get(0);
                    String nom = result.get(1);
                    String secteur = result.get(2);
                    String codeCommune = result.get(3);
                    String nomCommune = result.get(4);
                    String codeDepartement = result.get(5);
                    String nomDepartement = result.get(6);
                    String academie = result.get(7);
                    String ips = result.get(8);
                    
                    LatLng coordsEtablissement = GeoNetApi.getLatLng(nom);

                    Etablissement e = new Etablissement(uai, nom, ips, coordsEtablissement ,0, 0);
                    EtablissementDao.PersisterEtablissement(e);
                    // on mets à jour l'établissement de l'élève
                    eleve.setEtablissement(e);
                    school_exist_in_db = true;




                }
                else {
                    Message.envoyerMail("contact@instruct.if", eleve.getMail(), "Echec de l'inscription sur le réseaux INSTRUCT'IF", "impossible de t'inscrire, ton établissement n'existe pas.");
                    succes = false; //return false;
                }
                    
            }
            else {
                eleve.setEtablissement(EtablissementDao.EtablissementExists(UAI));
            }
           
            if (succes){
                EleveDao.PersisterEleve(eleve);
                JpaUtil.validerTransaction();
            } 
            
        }
        catch (Exception ex) { // ça n'a pas marché, on affiche l'exception
            JpaUtil.annulerTransaction();
            
           
            if (school_exist_in_db){
                
                Message.envoyerMail("contact@instruct.if", eleve.getMail(), "Echec de l'inscription sur le réseaux INSTRUCT'IF", "impossible de t'inscrire, vérfie que tu n'as pas renseigné d'informations nulles et que ton mail est unique.");
            }
            else {
                Message.envoyerMail("contact@instruct.if", eleve.getMail(), "Echec de l'inscription sur le réseaux INSTRUCT'IF", "impossible de t'inscrire, il y eu une erreur dans l'ajout de ton école.");
            
            succes = false;
            }
            
                
        }
        finally { // dans tous les cas, on ferme l'entity manager
            JpaUtil.fermerContextePersistance();
        }
        if (succes){
            Message.envoyerMail("contact@instruct.if", eleve.getMail(), "Bienvenue sur le réseau INSTRUCT'IF", "Bonjour " + eleve.getPrenom() + " , nous te confirmons ton inscription sur le réseau INSTRUCT'IF. Si tu as besoin d'un soutien pour tes leçon ou tes devoirs, rends-toi sur notre site pour une mise en relation avec un intervenant");
        }
        return succes;
    }
    
        public static List<Matieres> RecupererMatieresNiveau(Niveau niveau){
        /* Récupere la liste des matières d'un niveau afin que l'élève puisse demander un soutien dessus */
        List<Matieres> matieres;
        try {
            JpaUtil.creerContextePersistance();
            matieres = NiveauDao.GetMatieresNiveau(niveau.getId());
        }
            
         catch (Exception ex) { // ça n'a pas marché, on affiche l'exception
            ex.printStackTrace();
            matieres = null;
                
        }
        finally { // dans tous les cas, on ferme l'entity manager
            JpaUtil.fermerContextePersistance();
        }
        return matieres;
    }
        
    //Transaction pour DAO au dessus : TODO
            
    
    public Intervention demanderIntervention(Eleve eleve, Matieres matiere, String description){
        /* Recupere en paramètre un élève ainsi que la matiere et la description concernant sa demande, et ajoute une demande intervention dans la db, renvoie false si a échoué, true
        autrement.    
        */
        // on crée une nouvelle intervention
        // les champs durée, évaluation, bilan et intervenants sont nuls actuellement, c'est ce format là qu'on reçoit
        Intervention intervention = new Intervention(0, null, matiere, description, 0, getDate(), eleve, null, null); 
        try {
            JpaUtil.creerContextePersistance();
            
            
            
            // on averti le tuteur pour qu'il accepte            
            Intervenant intervenant_dispo = IntervenantDao.getFirstAvailableIntervenant(intervention.getEleve().getNiveau().getId());
            if (intervenant_dispo != null){
                SimpleDateFormat HORODATE_FORMAT = new SimpleDateFormat("HH:mm:ss");
                
                // on ajoute l'intervenant dans l'intervention
                intervention.setIntervenant(intervenant_dispo);
                
                // on met aussi le statut de l'intervenant à "occupé"
                intervenant_dispo.setOccupe(true);
                intervenant_dispo.setInterventions(intervenant_dispo.getInterventions() + 1);
                
                //Transaction : changements sur la BDD
                JpaUtil.ouvrirTransaction();
                IntervenantDao.update(intervenant_dispo);
                InterventionDao.create(intervention);
                JpaUtil.validerTransaction();
                
                // on envoie un message à l'intervenant après succes
                Message.envoyerNotification(intervention.getIntervenant().getTel(), "Bonjour "+intervention.getIntervenant().getPrenom() + ". Merci de prendre en charge la demande soutien <<" + intervention.getMatiere().getTitre() + ">> demandée à " + HORODATE_FORMAT.format(intervention.getDateDeb()) + " par " + intervention.getEleve().getPrenom() + " en classe de " +intervention.getEleve().getNiveau().getTitre()+".");
                
            }
            else {
                Message.envoyerMail("contact@instruct.if", intervention.getEleve().getMail(), "demande d'intervention", "Malheureusement aucun enseignant n'est disponible, réessaye plus tard !");
                intervention = null; // aucun intervenant de dispo

            }
        }
        catch (Exception ex) { // ça n'a pas marché, on affiche l'exception
            JpaUtil.annulerTransaction();
            ex.printStackTrace();
            //Message.envoyerMail("0101", intervention.getIntervenant().getTel(), "problème nouvelle intervention", "Il y a eu un problème dans l'ajout de la nouvelle intervention");
            intervention = null;
                
        }
        finally { // dans tous les cas, on ferme l'entity manager
            JpaUtil.fermerContextePersistance();
        }
        return intervention;
    }
    
    public boolean AccepterIntervention(Intervention intervention){
        /* Update l'intervention dans la bd avec la date de début réelle et le statut "en cours".
        Méthode appelée automatiquement lorsque l'intervenant rejoint la visio.
        Renvoie true si la méthode a succédé, false sinon.
        */
        boolean succes = true;
        try {
            JpaUtil.creerContextePersistance();
            
            intervention.setStatut(1);
            Date faux_debut = new Date(getDate().getTime() + TimeUnit.MINUTES.toMillis(5)); // Date + 10 minutes
            intervention.setDateDeb(faux_debut);
            
            JpaUtil.ouvrirTransaction();
            InterventionDao.update(intervention);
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
    
    public boolean FinaliserInterventionEleve(Intervention intervention, String bilan){
        /* Update l'intervention dans la bd avec l'évaluation de l'élève.
        Méthode appelée automatiquement lorsque l'élève enregistre son évaluation.
        Renvoie true si la méthode a succédé, false sinon.
        */
        boolean succes = true;
        try {
            JpaUtil.creerContextePersistance();
            
            intervention.setEvaluation(bilan);
            JpaUtil.ouvrirTransaction();
            InterventionDao.update(intervention);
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
     
    public boolean FinaliserInterventionIntervenant(Intervention intervention, String evaluation){
        /* Update l'intervention dans la bd avec le bilan de l'intervant.
        Méthode appelée automatiquement quand l'intervenant poste le bilan.
        Renvoie true si la méthode a succédé, false sinon.
        */
        boolean succes = true;
        try {
            JpaUtil.creerContextePersistance();
            intervention.setBilan(evaluation); 
            
            JpaUtil.ouvrirTransaction();
            InterventionDao.update(intervention);
            JpaUtil.validerTransaction();
        }
        catch (Exception ex) { // ça n'a pas marché, on affiche l'exception
            JpaUtil.annulerTransaction();
            ex.printStackTrace();
            //Message.envoyerMail("0101", intervention.getIntervenant().getTel(), "problème nouvelle intervention", "Il y a eu un problème dans l'ajout de la nouvelle intervention");
            succes = false;
                
        }
        finally { // dans tous les cas, on ferme l'entity manager
            JpaUtil.fermerContextePersistance();
        }
        return succes;
    }
    
    
    
    public boolean TerminerIntervention(Intervention intervention){
        /* Update l'intervention dans la bd avec la durée et le statut "terminée".
        Méthode appelée automatiquement lorsque l'intervenant met fin à la visio.
        Renvoie true si la méthode a succédé, false sinon.
        */
        boolean succes = true;
        try {
            JpaUtil.creerContextePersistance();
            
            
            // la visio se termine :
            Date fausse_date = new Date(getDate().getTime() + TimeUnit.MINUTES.toMillis(10)); // Date + 10 minutes
            intervention.setDuree((int) TimeUnit.MINUTES.convert(fausse_date.getTime() - intervention.getDateDeb().getTime(), TimeUnit.MILLISECONDS));
            
            // on remet le statut de l'intervenant à libre :
            intervention.getIntervenant().setOccupe(false);
            
            // Pour les tests : pour voir si on est bien bloqué quand on essaye de demander 2 visios en même temps    
            intervention.setStatut(2);
            
            // Mise à jour des informations sur l'établissement
            Etablissement etablissement = intervention.getEleve().getEtablissement();
            etablissement.setNb_interventions(etablissement.getNb_interventions() + 1);
            etablissement.setLength(etablissement.getLength() + intervention.getDuree());
            
            //Transaction : changements sur la BDD
            JpaUtil.ouvrirTransaction();
            
            IntervenantDao.update(intervention.getIntervenant());
            InterventionDao.update(intervention);
            EtablissementDao.UpdateStatistiques(etablissement);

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
    
    public Niveau RecupererNiveau(String classe){
        /* Récupère un niveau dans la db       
        */
        Niveau niveau = null;
        try {
            JpaUtil.creerContextePersistance();

            niveau = NiveauDao.GetNiveau(classe);
        }
        catch (Exception ex) { // ça n'a pas marché, on affiche l'exception
            ex.printStackTrace();                
        }
        finally { // dans tous les cas, on ferme l'entity manager
            JpaUtil.fermerContextePersistance();
        }
        return niveau;
    }
    
    public static boolean EstEnIntervention(Eleve eleve){
        /*
        Indique si l'élève est actuellement en train de réaliser son intervention. Renvoie true si c'est le cas, false sinon
        */
        boolean res;
     try {
            JpaUtil.creerContextePersistance();
            res = InterventionDao.EleveSuitIntervention(eleve.getId());
        }
            
         catch (Exception ex) { // ça n'a pas marché, on affiche l'exception
            ex.printStackTrace();
            res = false;
                
        }
        finally { // dans tous les cas, on ferme l'entity manager
            JpaUtil.fermerContextePersistance();
        }
        return res;
    }
    
    public static Intervention RecupererInterventionIntervenant(Intervenant intervenant){
        /* Méthode pour récupérer l'intervention (si elle existe) que l'intervenant doit faire (donc statut = 0)
        La méthode s'exécute à chaque chargement de la page
        */
        Intervention intervention = null;
        try {
            JpaUtil.creerContextePersistance();
            intervention = InterventionDao.RecupererInterventionIntervenant(intervenant.getId());
        }
            
         catch (Exception ex) { // ça n'a pas marché, on affiche l'exception
            ex.printStackTrace();
            intervention = null;
                
        }
        finally { // dans tous les cas, on ferme l'entity manager
            JpaUtil.fermerContextePersistance();
        }
        return intervention;
    }
    
    public static List<Intervention> RecupererListeInterventionsIntervenant(Intervenant intervenant){
        /* Récupère la liste des interventions associées à un intervenant donnée en paramètre.
        */
        List<Intervention> liste;
        try {
            JpaUtil.creerContextePersistance();
            liste = InterventionDao.RecupererListeInterventionsIntervenant(intervenant.getId());
        }
            
         catch (Exception ex) { // ça n'a pas marché, on affiche l'exception
            ex.printStackTrace();
            liste = null;
                
        }
        finally { // dans tous les cas, on ferme l'entity manager
            JpaUtil.fermerContextePersistance();
        }
        return liste;
    }
    
    public static List<Intervention> RecupererListeInterventionsEleve(Eleve eleve){
        /* Récupère la liste des interventions associées à un élève donnée en paramètre.
        */
        List<Intervention> liste;
        try {
            JpaUtil.creerContextePersistance();
            liste = InterventionDao.RecupererListeInterventionsEleve(eleve.getId());
        }
            
         catch (Exception ex) { // ça n'a pas marché, on affiche l'exception
            ex.printStackTrace();
            liste = null;
                
        }
        finally { // dans tous les cas, on ferme l'entity manager
            JpaUtil.fermerContextePersistance();
        }
        return liste;
    }
    
    public static Intervention RecupererInterventionEleve(Eleve eleve){
        /* Méthode pour récupérer l'intervention (si elle existe) que l'élève vient de créer (donc statut = 0)
        La méthode s'exécute lorsque l'élève crée sa vision
        */
        Intervention intervention = null;
        try {
            JpaUtil.creerContextePersistance();
            intervention = InterventionDao.RecupererInterventionEleve(eleve.getId());
        }
            
         catch (Exception ex) { // ça n'a pas marché, on affiche l'exception
            ex.printStackTrace();
            intervention = null;
                
        }
        finally { // dans tous les cas, on ferme l'entity manager
            JpaUtil.fermerContextePersistance();
        }
        return intervention;
    }
    
    public static Eleve FindEleveById(Long id){
        /* récupère un intervenant à partir d'un id */
    Eleve eleve = null;
    try {
            JpaUtil.creerContextePersistance();
            eleve = EleveDao.findById(id);
        }
            
         catch (Exception ex) { // ça n'a pas marché, on affiche l'exception
            ex.printStackTrace();
            eleve =  null;
                
        }
        finally { // dans tous les cas, on ferme l'entity manager
            JpaUtil.fermerContextePersistance();
        }
    return eleve;
    }

    
    public static Intervenant FindIntervenantById(Long id){
        /* récupère un intervenant à partir d'un id */
    Intervenant intervenant = null;
    try {
            JpaUtil.creerContextePersistance();
            intervenant = IntervenantDao.findbyid(id);
        }
            
         catch (Exception ex) { // ça n'a pas marché, on affiche l'exception
            ex.printStackTrace();
            intervenant =  null;
                
        }
        finally { // dans tous les cas, on ferme l'entity manager
            JpaUtil.fermerContextePersistance();
        }
    return intervenant;
    }
    
    public static Intervenant AuthentificateIntervenant(String tel, String mdp){
        /* Authentifie un intervenant à partir de son numéro de téléphone et mot de passe. Renvoie l'intervenant concernée si l'objet existe */
    Intervenant intervenant;
    try {
            JpaUtil.creerContextePersistance();
            intervenant = IntervenantDao.IdentifyIntervenant(tel, mdp);
        }
            
         catch (Exception ex) { // ça n'a pas marché, on affiche l'exception
            intervenant = null;
                
        }
        finally { // dans tous les cas, on ferme l'entity manager
            JpaUtil.fermerContextePersistance();
        }
    return intervenant;
    }
    
    public static Eleve AuthentificateEleve(String mail, String mdp){
        /* récupère un élève à partir d'un id */
    Eleve eleve;
    try {
            JpaUtil.creerContextePersistance();
            eleve = EleveDao.IdentifyEleve(mail, mdp);
        }
            
         catch (Exception ex) { // ça n'a pas marché, on affiche l'exception
            eleve = null;
                
        }
        finally { // dans tous les cas, on ferme l'entity manager
            JpaUtil.fermerContextePersistance();
        }
    return eleve;
    }
    
    public static List<Etablissement> listerEtablissements(){
        /* Récupère la liste de tous les établissements. Elle retourne une liste d'objets 'Etablissement'.
        
        Méthodes à appeler pour récupérer les informations utiles après avoir obtenu la liste :
        - `getNom()` : pour récupérer le nom de l'établissement.
        - `getUAI()` : pour récupérer l'UAI de l'établissement.
        - `getLatitude()` : pour récupérer la latitude de l'établissement.
        - `getLongitude()` : pour récupérer la longitude de l'établissement.
        - `getDureeMoyenne()` : pour récupérer la durée moyenne des interventions.
        - `getNb_interventions()` : pour récupérer le nombre d'interventions.
       */
        List<Etablissement> listeEtabs = null;
        try {
            JpaUtil.creerContextePersistance();
            listeEtabs = EtablissementDao.findAll();
        }
        catch (Exception ex) { 
            ex.printStackTrace();
        }
        finally { 
            JpaUtil.fermerContextePersistance();
        }
        return listeEtabs;
    }
    
    
    public static void ChangerDisponibilite(Intervenant intervenant){
        try {
            JpaUtil.creerContextePersistance();
            
            
            JpaUtil.ouvrirTransaction();
            intervenant.setOccupe(!intervenant.isOccupe());
            IntervenantDao.update(intervenant);
            JpaUtil.validerTransaction();
        }
        catch (Exception ex) { // ça n'a pas marché, on affiche l'exception
            JpaUtil.annulerTransaction();
            ex.printStackTrace();
                
        }
        finally { // dans tous les cas, on ferme l'entity manager
            JpaUtil.fermerContextePersistance();
        }
    }

}
