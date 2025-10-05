package pobj.motx.tme3.adapt;

import java.util.ArrayList;
import java.util.List;

import pobj.motx.tme1.Emplacement;
import pobj.motx.tme3.GrilleContrainte;
import pobj.motx.tme3.ICSP;
import pobj.motx.tme3.IVariable;

public class MotX implements ICSP{
	
	private List<DicoVariable> listD;
	
	public MotX(GrilleContrainte gc) {
		listD = new ArrayList<DicoVariable>();
		List<Emplacement> le = gc.getGrille().getPlaces();
		for(int i=0;i<le.size();i++) {
			if(le.get(i).hasCaseVide()) {
				listD.add(new DicoVariable(i,gc));
			}
		}
	}
	
	public List<IVariable> getVars(){
		List<IVariable> liv = new ArrayList<>();
		for(DicoVariable d : listD) {
			liv.add(d);
		}
		return liv;
	}
	
	public boolean isConsistent() {
		for(DicoVariable d : listD) {
			if(d.getDomain().size() == 0) {
				return false;
			}
		}
		return true;
	}
	
	public ICSP assign(IVariable vi, String val) {
		if(vi instanceof DicoVariable d) {
			return new MotX(d.getGrilleC().fixer(d.getInd(), val));
		}
		return null;
	}
}
