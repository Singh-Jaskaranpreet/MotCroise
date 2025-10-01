package pobj.motx.tme3;

import java.util.ArrayList;
import java.util.List;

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
		
		EnsembleLettre e1 = new EnsembleLettre(new ArrayList<>());
		EnsembleLettre e2 = new EnsembleLettre(new ArrayList<>());
		for(int i = 0; i< mot1.size(); i++) {
			e1.add(mot1.get(i).charAt(c1));
		}
		for(int i = 0; i< mot2.size(); i++) {
			e2.add(mot2.get(i).charAt(c2));
		}
		EnsembleLettre ef =  e1.intersection(e2);
		List<Character> lst=ef.get();
		int cpt = 0;
		for (Character c : lst)
		{
			if(ef.size()<e1.size()) {
				cpt +=mot1.filtreParLettre((char)c, c1);
			}
			if(ef.size()<e2.size()) {
				cpt +=mot2.filtreParLettre((char)c, c2);
			}
		}
	
		return cpt;
	}
}