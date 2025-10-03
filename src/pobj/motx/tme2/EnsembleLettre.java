package pobj.motx.tme2;

import java.util.ArrayList;
import java.util.List;

public class EnsembleLettre {
	
	private List<Character> ens;
	
	public EnsembleLettre(ArrayList<Character> list) {
		ens = list;
	}
	
	public boolean add(Character c) {
		if(ens.contains(c)==false) {
			return ens.add(c);
		}
		return false;
	}
	
	public int size() {
		return ens.size();
	}
	
	public EnsembleLettre intersection(EnsembleLettre mot) {
		ArrayList<Character> rep = new ArrayList<Character>();
		for(Character c : this.ens) {
			if(mot.contains(c)) {
				rep.add(c);
			}
		}
		return new EnsembleLettre(rep);
	}
	
	public boolean contains(Character c) {
		return ens.contains(c);
	}
	
	public List<Character> getEns(){
		return ens;
	}
}
