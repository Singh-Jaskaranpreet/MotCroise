package pobj.motx.tme3.csp;

import java.util.List;

import pobj.motx.tme3.ICSP;
import pobj.motx.tme3.IVariable;

public class StratBase implements IChoixValeur{
	
	public List<String> orderValues (ICSP problem, IVariable v){
		return v.getDomain();
	}
}
