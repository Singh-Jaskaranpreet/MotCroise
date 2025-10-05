package pobj.motx.tme3;

import java.util.List;

public interface ICSP 
{
	
	List<IVariable> getVars();
	boolean isConsistent();
	ICSP assign(IVariable vi, String val);
}
