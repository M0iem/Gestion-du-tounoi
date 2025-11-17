
public class Test {

	public static void main(String[] args) {
		
		/*
		Joueur j1= new Joueur("ENSAB", "UHP1");
		Joueur j2= new Joueur("FSTS", "UHP2");
		
		j1.AjoutPoints(10);
		j2.AjoutPoints(5);
		
		Joueur j3=null;
		try {
        System.out.println(j1.compareTo(j3));	
		}
		catch (Exception e) { System.out.println(e);}
		*/
       //2eme test 		
//		try {
//		Joueur j1= new Joueur("ENSAB", "UHP1");
//		Joueur j2= new Joueur("FSTS" , "UHP2");
//		Joueur j3= new Joueur("FSTS" , "UHP3");
//		
//		Match m1=new Match (j1,j2);
//		//System.out.println(m1.getVaincu());
//		//System.out.println(j3);
//		
//		m1.setVainqueur(j3);
//		System.out.println(m1.getVaincu());
//		
//		}
//		catch (Exception e) {
//			System.out.println(e.getMessage());
//		}
		//3eme Test
		try {
		Tournoi t= new Tournoi(50);
		
		for (int i=1 ; i<=10  ; i++)
			t.AjouterJoueur(  new Joueur ("NomPr"+i,"Lic"+i )  );
		System.out.println(t.getListJoueurs());
		System.out.println(t.getJoueurByNumLic("Lic3"));
		
		//t.SupprimerJoueurByNumLic("Lic3");
	
		for (int i= 1;i<=5 ;i++) {
			Joueur j1 = t.getJoueurByNumLic("Lic"+i);
			Joueur j2 = t.getJoueurByNumLic("Lic"+(i+5));
			t.AjouterMatch(j1, j2);
		}
		//System.out.println(getMatchByJoueur());
		
		} catch (Exception e) {
			System.out.println(e.getMessage());
		
		}

		
	}

}
