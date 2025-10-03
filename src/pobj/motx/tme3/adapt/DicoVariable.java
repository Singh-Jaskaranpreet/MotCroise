package pobj.motx.tme3.adapt;

import java.util.List;

import pobj.motx.tme3.GrilleContrainte;
import pobj.motx.tme3.IVariable;

public class DicoVariable implements IVariable {
	
	private int ind;
	private GrilleContrainte grilleC;
	
	public DicoVariable(int i, GrilleContrainte g) {
		ind = i;
		grilleC = g;
	}
	
	public List<String> getDomain(){
		return grilleC.getMotsPot().get(ind).getMots();
	}
	
	public String toString() {
		return "DicoVariable" + ind;
	}
	
	public GrilleContrainte getGrilleC() {
		return grilleC;
	}
	
	public int getInd() {
		return ind;
	}
}
