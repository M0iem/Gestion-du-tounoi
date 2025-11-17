import java.util.ArrayList;

public class Federation {
	private ArrayList<Tournoi> lesTournoi;
	private ArrayList<Joueur> lesLicencies;
	private Object numLic;
	
	public Federation() {
		this.lesTournoi = new ArrayList<>();
		this.lesLicencies = new ArrayList<>();
	}
	public ArrayList<Tournoi> getlesTournoi(){
		return lesTournoi;
		
	}
	public ArrayList<Joueur> getlesLicencies(){
		return lesLicencies ;
	}
	public void inscrireNouveauLicencie(String numLic, String nomPrenom) {
		lesLicencies.add(new Joueur (numLic ,nomPrenom));
	}
	public void ajoutNouveauTournoi(int NbPointsVictoire ) {
		lesTournoi.add(new Tournoi(NbPointsVictoire));
	}
	public void supprimerLicencie(String numLic ) {
		lesLicencies.removeIf(joueur ->joueur.getNumLic().equals(numLic));
	}
	public Joueur getLicencie(String numLic) {
		return null;
		
	}
	public Joueur getTournoi(int i) {
		for (Joueur joueur : lesLicencies) {
            if (joueur.getNumLic().equals(numLic)) {
                return joueur;
            }
        }
		return null;
	}
}
