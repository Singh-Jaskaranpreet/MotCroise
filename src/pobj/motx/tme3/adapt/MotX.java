package pobj.motx.tme3.adapt;

import java.util.ArrayList;
import java.util.List;

import pobj.motx.tme3.GrilleContrainte;
import pobj.motx.tme3.ICSP;
import pobj.motx.tme3.IVariable;

public class MotX implements ICSP{
	
	private List<DicoVariable> list;
	
	public MotX(GrilleContrainte gc) {
		list = new ArrayList<DicoVariable>();
		for(int i=0;i<gc.getMotsPot().size();i++) {
			list.add(new DicoVariable(i,gc));
		}
	}
	
	public List<IVariable> getVars(){
		
	}
	
	public boolean isConsistent() {
		
	}
	
	public ICSP assign(IVariable vi, String val) {
		
	}
}
