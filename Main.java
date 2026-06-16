import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Etudiant> etudiants = new ArrayList<>();
        ArrayList<Professeur> professeurs = new ArrayList<>();


        int choix;
        
        do {
           
            System.out.println("\n========== MENU ==========");
            System.out.println("1: Ajouter un Professeur");
            System.out.println("2: Ajouter un Etudiant");
            System.out.println("3: Lister les Professeurs");
            System.out.println("4: Lister les Etudiants");
            System.out.println("5: Lister Tous");
            System.out.println("6. Quitter");
            System.out.print("Votre choix: ");
            choix = scanner.nextInt();
            scanner.nextLine(); 
            
            switch (choix) {
                case 1:
                    ajouterProfesseur(scanner, professeurs);
                    break;
                case 2:
                    ajouterEtudiant(scanner, etudiants);
                    break;
                case 3:
                    listerProfesseurs(professeurs);
                    break;
                case 4:
                    listerEtudiants(etudiants);
                    break;
                case 5:
                    listerTous(professeurs, etudiants);
                    break;
                case 6:
                    System.out.println("Au revoir ");
                    break;
                default:
                    System.out.println("Choix invalide ");
            }
        } while (choix != 6);
        
        scanner.close();
    }
    
   
    public static void ajouterProfesseur(Scanner scanner, ArrayList<Professeur> professeurs) {
        System.out.println("\n=== AJOUT D'UN PROFESSEUR ===");
        System.out.print("entrer votre nom: ");
        String nom = scanner.nextLine();
        System.out.print("entrer votre prenom: ");
        String prenom = scanner.nextLine();
        System.out.print("entrer votre email: ");
        String email = scanner.nextLine();
        System.out.print("entrer votre specialite: ");
        String specialite = scanner.nextLine();
        // scanner.nextLine();
        
        Professeur p = new Professeur(nom, prenom, email, specialite);
        professeurs.add(p);
        System.out.println(" Professeur ajouté avec succès ");
    }
    
   
    public static void ajouterEtudiant(Scanner scanner, ArrayList<Etudiant> etudiants) {
        System.out.println("\n=== AJOUT D'UN ETUDIANT ===");
        System.out.print("Nom: ");
        String nom = scanner.nextLine();
        System.out.print("Prénom: ");
        String prenom = scanner.nextLine();
        System.out.print("Email: ");
        String email = scanner.nextLine();
        System.out.print("Filière: ");
        String filiere = scanner.nextLine();
        
        Etudiant e = new Etudiant(nom, prenom, email, filiere);
        etudiants.add(e);
        System.out.println(" Etudiant ajouté avec succès ");
    }
    
   
    public static void listerProfesseurs(ArrayList<Professeur> professeurs) {
        System.out.println("\n=== LISTE DES PROFESSEURS ===");
        if (professeurs.isEmpty()) {
            System.out.println("Aucun professeur enregistré.");
        } else {
            for (Professeur p : professeurs) {
                p.afficheInfo();
            }
        }
    }
    
   
    public static void listerEtudiants(ArrayList<Etudiant> etudiants) {
        System.out.println("\n=== LISTE DES ETUDIANTS ===");
        if (etudiants.isEmpty()) {
            System.out.println("Aucun étudiant enregistré.");
        } else {
            for (Etudiant e : etudiants) {
                e.afficheInfo();
            }
        }
    }
    
    public static void listerTous(ArrayList<Professeur> professeurs, ArrayList<Etudiant> etudiants) {
        System.out.println("\n=== LISTE COMPLETE ===");
        System.out.println("\n=== PROFESSEURS ===");
        if (professeurs.isEmpty()) {
            System.out.println("Aucun professeur enregistré.");
        } else {
            for (Professeur p : professeurs) {
                p.afficheInfo();
            }
        }
        
        System.out.println("\n=== ETUDIANTS ===");
        if (etudiants.isEmpty()) {
            System.out.println("Aucun étudiant enregistré.");
        } else {
            for (Etudiant e : etudiants) {
                e.afficheInfo();
            }
        }
    }
}