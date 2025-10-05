package pobj.motx.tme2;

import java.util.ArrayList;
import java.util.List;

public class EnsembleLettre {
	
	private List<Character> ens;
	
	public EnsembleLettre(ArrayList<Character> list) {
		ens = list;
	}
	
	public boolean add(Character c) {
		if(ens.contains(c)) return false; 
		return ens.add(c);
	}
	
	public int size() {
		return ens.size();
	}
	
	public void intersection(EnsembleLettre mot) {
		ens.retainAll(mot.ens);
	}
	
	public boolean contains(Character c) {
		return ens.contains(c);
	}
	
	public List<Character> getEns(){
		return ens;
	}
}
