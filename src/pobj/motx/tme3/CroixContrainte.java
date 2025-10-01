package pobj.motx.tme3;

import pobj.motx.tme2.Dictionnaire;
import pobj.motx.tme2.EnsembleLettre;
import pobj.motx.tme2.GrillePotentiel;

public class CroixContrainte implements IContrainte {
	
	int m1, m2, c1, c2;
	
	public CroixContrainte(int m1, int c1, int m2, int c2) {
		this.m1 = m1;
		this.m2 = m2;
		this.c1 = c1;
		this.c2 = c2;
	}
	
	public int reduce(GrillePotentiel grille) {
		Dictionnaire mot1 = grille.getMotsPot().get(m1);
		Dictionnaire mot2 = grille.getMotsPot().get(m2);
		
		EnsembleLettre e1 = mot1.positionLettre(c1);
		EnsembleLettre e2 = mot2.positionLettre(c2);

		EnsembleLettre ef =  e1.intersection(e2);

		int cpt = 0;
		if(ef.size()<e1.size()) {
			cpt +=mot1.filtreParEnsemble(ef, c1);
		}
		if(ef.size()<e2.size()) {
			cpt +=mot2.filtreParEnsemble(ef, c2);
		}

	
		return cpt;
	}
	
	public boolean equals(Object other) {
		if(other == this) return true;
		if(other == null) return false;
		if(other instanceof CroixContrainte c) {
			return (c.m1 == this.m1 && c.c1 == this.c1 && c.m2 == this.m2 && c.c2 == this.c2);
		}
		return false;
	}
}