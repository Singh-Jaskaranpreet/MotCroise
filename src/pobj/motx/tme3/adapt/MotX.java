package pobj.motx.tme3.adapt;

import java.util.ArrayList;
import java.util.List;

import pobj.motx.tme3.GrilleContrainte;
import pobj.motx.tme3.ICSP;
import pobj.motx.tme3.IVariable;

public class MotX implements ICSP{
	
	private List<DicoVariable> listD;
	
	public MotX(GrilleContrainte gc) {
		listD = new ArrayList<DicoVariable>();
		for(int i=0;i<gc.getMotsPot().size();i++) {
			if(gc.getGrille().getPlaces().get(i).hasCaseVide()) {
				listD.add(new DicoVariable(i,gc));
			}
		}
	}
	
	@SuppressWarnings("unchecked")
	public List<IVariable> getVars(){
		return (List<IVariable>)(List<?>) listD;
	}
	
	public boolean isConsistent() {
		List<String> list = null;
		for(DicoVariable d : listD) {
			if(d.getGrilleC().getMotsPot().get(d.getInd()).size() == 0) {
				return false;
			}
		}
		return true;
	}
	
	public ICSP assign(IVariable vi, String val) {
		ICSP icsp = null;
		if(vi instanceof DicoVariable d) {
			icsp = new MotX(d.getGrilleC().fixer(d.getInd(), val));
		}
		return icsp;
	}
}
