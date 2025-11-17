
public class Match {
	    private Joueur joueur1;
	    private Joueur joueur2;
	    private Joueur vainqueur;
		public Match(Joueur joueur1, Joueur joueur2) {
			this.vainqueur = null;
			this.joueur1 = joueur1;
			this.joueur2 = joueur2;
		}
		public Joueur getJoueur1() {
			return joueur1;
		}
		public void setJoueur1(Joueur joueur1) {
			this.joueur1 = joueur1;
		}
		public Joueur getJoueur2() {
			return joueur2;
		}
		public void setJoueur2(Joueur joueur2) {
			this.joueur2 = joueur2;
		}
		public Joueur getVainqueur()  throws IllegalStateException {
			if (vainqueur==null)
				throw new IllegalStateException ("match non joue");
				
			  return vainqueur;
		}
		public Joueur getVaincu()  throws IllegalStateException {
			if (vainqueur==null) throw new IllegalStateException ("match non joue");
				
			if (vainqueur.equals(joueur1)) return joueur2;
			return joueur1;
		}
		public void setVainqueur(Joueur vainqueur) {
			if (!vainqueur.equals(joueur1)&& !vainqueur.equals(joueur2))
				throw new IllegalArgumentException ("vainqueur non valid");
			this.vainqueur = vainqueur;
		}
		@Override
		public String toString() {
			return "Match [joueur1=" + joueur1 + ", joueur2=" + joueur2 + ", vainqueur=" + vainqueur + "]";
		}
	    
	    
}
