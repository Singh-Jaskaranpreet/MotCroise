package pobj.motx.tme3.csp;

import java.util.List;

import pobj.motx.tme3.ICSP;
import pobj.motx.tme3.IVariable;

public interface IChoixValeur {
	
	List<String> orderValues (ICSP problem, IVariable v);
	
}
