package pobj.motx.tme3.csp;

import pobj.motx.tme3.ICSP;
import pobj.motx.tme3.IVariable;

public class StratFirst implements IChoixVar{
	
	public IVariable chooseVar(ICSP problem) {
		return problem.getVars().get(0);
	}
}
