package pobj.motx.tme3;

import java.util.List;

import pobj.motx.tme2.Dictionnaire;
import pobj.motx.tme2.GrillePotentiel;

public class MotUnique implements IContrainte{
	
	private int taille;
	private int m;
	
	public MotUnique(int t, int m) {
		taille = t;
		this.m = m;
	}
	
	public int reduce(GrillePotentiel grille) {
		List<Dictionnaire> ld = grille.getMotsPot();
		int cmp = 0;
		for(int i = 0; i<ld.size(); i++) {
			if(i!=m) {
				if(ld.get(i).getMots().size() == taille) {
					if(ld.get(i).getMots().remove(ld.get(m).get(0))) cmp++;
				}	
			}
		}
		return cmp;
	}
	
	public boolean equals(Object other) {
		if(other == this) return true;
		if(other == null) return false;
		if(other instanceof MotUnique c) {
			return c.m == m;
		}
		return false;
	}
}
