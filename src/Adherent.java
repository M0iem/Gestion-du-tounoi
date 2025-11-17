
public abstract class Adherent {
	protected String nomPr;

	public Adherent(String nomPr) {
		this.nomPr = nomPr;
	}
	public abstract void AjoutPoints(int nbPoint);

	public String getNomPr() {
		return nomPr;
	}

	public void setNomPr(String nomPr) {
		this.nomPr = nomPr;
	}

	@Override
	public String toString() {
		return "Adherent [nomPr=" + nomPr + "]";
	}
	

}
