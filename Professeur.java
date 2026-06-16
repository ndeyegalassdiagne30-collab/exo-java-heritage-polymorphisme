public class Professeur extends Personne {
    private String specialite;
  
    
  
    public Professeur(String nom, String prenom, String email, String specialite) {
        super(nom, prenom, email); 
        this.specialite = specialite;
        
    }
    
    
    @Override
    public void afficheInfo() {
        super.afficheInfo(); 
        System.out.println("Spécialité: " + specialite);
        
    }
    
    // Getters
    public String getSpecialite() {
        return specialite;
    }
    
}