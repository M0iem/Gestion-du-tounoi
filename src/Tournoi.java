import java.util.*;

public class Tournoi  implements ITournoi{

    private Integer NumTournoi;
    private static int nbTournoi;
    private Integer NbPointsVictoire;
    private Boolean fini;
    private  HashSet<Joueur> listJoueurs;
    private ArrayList<Match> listMatchsJoues;
    
    
    public  Tournoi(Integer nbPointsVictoire) {
        this.NumTournoi = ++nbTournoi;
        NbPointsVictoire = nbPointsVictoire;
        this.fini = false;
        this.listJoueurs = new HashSet<Joueur>();
        this.listMatchsJoues = new ArrayList<>();
        
    }


	public Integer getNbPointsVictoire() {
		return NbPointsVictoire;
	}


	public void setNbPointsVictoire(Integer nbPointsVictoire) {
		NbPointsVictoire = nbPointsVictoire;
	}


	public Boolean getFini() {
		return fini;
	}


	public void setFini(Boolean fini) {
		this.fini = fini;
	}


	public Integer getNumTournoi() {
		return NumTournoi;
	}


	public HashSet<Joueur> getListJoueurs() {
		return listJoueurs;
	}


	public ArrayList<Match> getListMatchsJoues() {
		return listMatchsJoues;
	}


	@Override
	public Match getMatch(int i) {
		// [i-1] avec collection type vector
		return listMatchsJoues.get(i-1);
	}


	@Override
	public void AjouterMatch(Joueur j1, Joueur j2) {
		listMatchsJoues.add( new Match(j1 ,j2));
		
	}


	@Override
	public void AjouterJoueur(Joueur j) {
		
		listJoueurs.add(j);
		
	}


	@Override
	public void SupprimerJoueurByNumLic( String numLic ) throws DropExcetion {
		Joueur j=getJoueurByNumLic(numLic);
		if(j==null) throw new DropExcetion("Le num "+numLic + "est introvable");
		this.listJoueurs.remove(j);
		
	}


	@Override
	public void SupprimerMatch(Match m) {
		listMatchsJoues.remove(m);
		
	}


	@Override
	public Joueur getVainqueur() {
		// TODO Auto-generated method stub
		return null;
	}


	@Override
	public Joueur getJoueurByNumLic(String numLic) {
	for (Joueur j: listJoueurs) {
		if (j.getNumLic().equals(numLic))
			return j;
	}
		return null;
	}


	@Override
	public ArrayList<Match> getMatchByJoueur(String numLic) {
	
		return null;
	}


	@Override
	public void SupprimerJoueur(Joueur j) {
		// TODO Auto-generated method stub
		
	}

}

