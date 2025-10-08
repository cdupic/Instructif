package fr.insal.dupic.console;

import fr.insal.dupic.dao.JpaUtil;
import java.util.List;
import fr.insal.dupic.metier.modele.Eleve;
import fr.insal.dupic.metier.modele.Etablissement;
import fr.insal.dupic.metier.modele.Intervenant;
import fr.insal.dupic.metier.modele.Intervention;
import fr.insal.dupic.metier.modele.Matieres;

import fr.insal.dupic.metier.service.Service;
import fr.insal.dupic.metier.service.ServiceInitialisation;
import java.util.Date;

public class Main {

    public static void main(String[] args) {
        JpaUtil.desactiverLog();
        JpaUtil.creerFabriquePersistance();
        
        InitialiserBD();
        testerInscrireEleve();
        TestsInterventions();
        TesterConnexion();
        TesterStatistiquesEtablissement();
        
        JpaUtil.fermerFabriquePersistance();
    }

    private static void InitialiserBD(){
        ServiceInitialisation.AjouterIntervenants();
        ServiceInitialisation.AjouterMatieres();
        ServiceInitialisation.AjouterNiveaux();
        
    }
    
    private static Eleve testerInscrireEleve() {
        Service service = new Service();

        Eleve c1 = new Eleve("victor.hugo@gmail.com", "hugo", "Victor", 8,  "esmeralda", null , service.RecupererNiveau("seconde"));
        service.inscrireEleve(c1, "0691664J");
        return c1;
    } 
    
    private static void TesterConnexion(){
        Intervenant intervenant = Service.AuthentificateIntervenant("0600000001", "mdp1");
        if (intervenant == null){
            System.out.println("wrong number or invalid password");
        }
        else{
            System.out.println("Connexion -->" + intervenant.toString());
            Eleve eleve = Service.AuthentificateEleve("victor.hugo@gmail.com", "esmeralda");
            if (eleve == null){
            System.out.println("wrong mail or invalid password");
            }
            else{
                System.out.println("Connexion -->" + eleve.toString());
            }
        }
        
        
    }
    
    
    
    private static void TestsInterventions(){
        Service service = new Service();
        
        // l'élève se connecte avant de pouvoir demander une intervention
                
        Eleve eleve_test = Service.AuthentificateEleve("victor.hugo@gmail.com", "esmeralda");
        
        // matières pour lesquelles il peut recevoir du soutien
        List<Matieres> matieres = service.RecupererMatieresNiveau(eleve_test.getNiveau());
        
        //On raisonne ici par position absolue. En pratique, on récupérera directement l'objet Matieres associée
        int pos = 2;
        int increment = 1;
        Matieres matiere_soutien = null; 
        for (Matieres matiere : matieres) {
            if (increment == pos){
                matiere_soutien = matiere;
                break;
            }
            increment = increment + 1;
        }
        
        DemanderIntervention(eleve_test, matiere_soutien, "besoin d'aide");        
        DemanderIntervention(eleve_test, matiere_soutien, "encore + besoin d'aide");        
        DemanderIntervention(eleve_test, matiere_soutien, "encore + besoin d'aide");
        DemanderIntervention(eleve_test, matiere_soutien, "à nouveau ...");

        
        
        // récupérer la liste des interventions d'un intervenant
        
        Intervenant isabelle = Service.FindIntervenantById(9L);
        System.out.println("----------historique des interventions de " + isabelle.toString() +" -----------------");


        List<Intervention> interventions_isabelle = Service.RecupererListeInterventionsIntervenant(isabelle);
        for (Intervention i : interventions_isabelle){
            System.out.println(i.toString());
        }
         System.out.println("-----------------------------------------------------------------------------------------------------------------------------");
         
        // récupérer la liste des interventions d'un élève
        HistoriqueInterventionsEleve(eleve_test);  
    }
    
    private static void HistoriqueInterventionsEleve(Eleve eleve){
        System.out.println("----------historique des interventions reçues par " + eleve.toString() +" -----------------");

        List<Intervention> interventions_eleve = Service.RecupererListeInterventionsEleve(eleve);
        for (Intervention i : interventions_eleve){
            System.out.println(i.toString());
        }
         System.out.println("-----------------------------------------------------------------------------------------------------------------------------");
         
    }
    
    
    private static void DemanderIntervention(Eleve eleve, Matieres matiere, String description){
        Service service = new Service();
        
        // on va recevoir en paramètre un élève ainsi que la matiere et la description concernant sa demande
        
        if (service.EstEnIntervention(eleve)){
            // si l'élève est déjà en pleine intervention
            System.out.println("Pense déjà à terminer ta visio actuelle avant d'en demander une autre !");
        }
        
        else{
            Intervention intervention = service.demanderIntervention(eleve, matiere, description);
       
            if (intervention != null){
                // Si la demande a  été enregistrée, ie il y a un intervenant dispo

                
                
                // Simulation de l'intervenant qui se connecte 
                String mdp = intervention.getIntervenant().getMdp();
                String tel = intervention.getIntervenant().getTel();
                Intervenant intervenant = service.AuthentificateIntervenant(tel, mdp);
                
                
                // L'enseignant se connecte sur son pc et voir la pending demand (on l'affiche juste ici)
                System.out.println("---------- new intervention to do !! -------------");

                System.out.println(service.RecupererInterventionIntervenant(intervenant).toString());

                System.out.println("-----------------------");
                
                
                // Ensuite l'enseignant accepte
                service.AccepterIntervention(intervention);


                // la visio se termine :
                // terminer intervention 
                service.TerminerIntervention(intervention);

                // l'enseignant met son bilan :
                service.FinaliserInterventionIntervenant(intervention, "très bien");

                // l'élève met son évaluation
                service.FinaliserInterventionEleve(intervention, "j'ai tout compris");
            }
        }
            
        
        
        
    }
    
    private static void TesterStatistiquesEtablissement(){
        List<Etablissement> etablissements = Service.listerEtablissements();
        if (etablissements == null){
            System.out.println("aucun établissement dans la bd");
        }
        else{
            for (Etablissement  e: etablissements){
                System.out.println(e.toString());
                System.out.println("-----------------------------------------------------------------------------------------------------------------------------");
            }
        }
        
              
        
        
    }

    public static void printlnConsoleIHM(Object o) {
        String BG_CYAN = "\u001b[46m";
        String RESET = "\u001B[0m";

        System.out.print(BG_CYAN);
        System.out.println(String.format("%-80s", o));
        System.out.print(RESET);
    }
    
    public static Date getDate(){
        return new Date();

    }
    

}