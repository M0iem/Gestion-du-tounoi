import java.util.Objects;

public class Joueur extends Adherent implements Comparable<Object>{
	private String numLic ; 
	private Integer nbPoints=0 ; 
	
	public Joueur(String nomPr, String numLic) {
		super(nomPr);
		this.numLic = numLic;
	}
	
	public String getNumLic() {
		return numLic;
	}
	public Integer getNbPoints() {
		return nbPoints;
	}
	@Override
	public String toString() {
		return "Joueur [numLic=" + numLic + " NomPrenom= "+ nomPr +" nbPoints=" + nbPoints + "]";
	}
	@Override
	public void AjoutPoints(int nbPoint) {
		this.nbPoints+=nbPoint;	
	}

	@Override
	public int compareTo(Object o) {
		if (this==null) return -1;
		if (o==null) return 1;
		Joueur other= (Joueur)o;
		return this.nbPoints-other.nbPoints;
	}

	@Override
	public int hashCode() {
		return (numLic.hashCode());
	}

	@Override
	public boolean equals(Object obj) {
		if (obj == null || this==null)
			return false;
		if (this == obj)
			return true;
		if (getClass() != obj.getClass())
			return false;
		Joueur other = (Joueur) obj;
		return Objects.equals(numLic, other.numLic);
	}
	

	

	


}
