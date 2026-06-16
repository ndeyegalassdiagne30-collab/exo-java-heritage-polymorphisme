public class Etudiant extends Personne {
    private String filiere;
    
    // Constructeur
    public Etudiant(String nom, String prenom, String email, String filiere) {
        super(nom, prenom, email); 
        this.filiere = filiere;
    }
    
    @Override
    public void afficheInfo() {
        super.afficheInfo();
        System.out.println("Filière: " + filiere);
       
    }
    
    // Getters
    
    public String getFiliere() {
        return filiere;
    }
}