package pobj.motx.tme3.csp;

import pobj.motx.tme3.ICSP;
import pobj.motx.tme3.IVariable;

public class StratMin implements IChoixVar{
	
	public IVariable chooseVar(ICSP problem) {
		IVariable var = problem.getVars().get(0);
		IVariable v;
		for(int i = 1; i < problem.getVars().size(); i++) {
			v = problem.getVars().get(i);
			if(v.getDomain().size() < var.getDomain().size()) {
				var = v;
			}
		}
		return var;
	}
}
