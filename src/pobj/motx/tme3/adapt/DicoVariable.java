package pobj.motx.tme3.adapt;

import java.util.List;

import pobj.motx.tme3.GrilleContrainte;
import pobj.motx.tme3.IVariable;

/**
 * Classe reprensentant une variable
 */
public class DicoVariable implements IVariable 
{
	
	
	/** Indice de la variable dans la grille de contraintes. */
	private int ind;

	
	/** Référence vers la grille de contraintes associée. */
	private GrilleContrainte grilleC;
	
	
	/**
     * Crée une nouvelle variable de dictionnaire.
     *
     * @param i l'indice de la variable dans la grille de contraintes
     * @param g la grille de contraintes associée à cette variable
     */
	public DicoVariable(int i, GrilleContrainte g) 
	{
		ind = i;
		grilleC = g;
	}
	
	
	/**
    * Retourne le domaine de la variable, c’est-à-dire la liste des mots 
    * actuellement possibles pour cette position dans la grille de contraintes.
    * @return la liste des mots possibles pour cette variable
    */
	public List<String> getDomain()
	{
		return grilleC.getMotsPot().get(ind).getMots();
	}
	
	
	/**
     * Retourne une représentation textuelle de cette variable.
     *
     * @return une chaîne de caractères indiquant l’indice de la variable
     */
	public String toString() 
	{
		return "DicoVariable" + ind;
	}
	
	
	/**
     * Retourne la grille de contraintes associée à cette variable.
     *
     * @return la GrilleContrainte liée à cette variable
     */
	public GrilleContrainte getGrilleC() 
	{
		return grilleC;
	}
	
	
	/**
     * Retourne l’indice de cette variable dans la grille de contraintes.
     *
     * @return l’indice correspondant à cet emplacement de mot
     */
	public int getInd() 
	{
		return ind;
	}
}
