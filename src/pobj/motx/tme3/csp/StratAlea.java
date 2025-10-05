package pobj.motx.tme3.csp;

import java.util.List;

import pobj.motx.tme3.ICSP;
import pobj.motx.tme3.IVariable;
import java.util.Collections;

public class StratAlea implements IChoixValeur{
	
	public List<String> orderValues (ICSP problem, IVariable v){
		List<String> ls = v.getDomain();
		Collections.shuffle(ls);
		return ls;
	}
}
