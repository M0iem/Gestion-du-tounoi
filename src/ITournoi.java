import java.util.ArrayList;

public interface ITournoi {
 public Match getMatch(int i);
 public void AjouterMatch(Joueur j1 , Joueur j2);
 public void AjouterJoueur(Joueur j) ;
 public void SupprimerJoueurByNumLic( String numLic) throws DropExcetion;
 public void SupprimerMatch (Match m);
 public Joueur getVainqueur ();
 
 public Joueur getJoueurByNumLic (String numLic);
 public ArrayList<Match> getMatchByJoueur(String numLic);
void SupprimerJoueur(Joueur j);
 
}
