package pobj.motx.tme3.adapt;

import java.util.List;

import pobj.motx.tme3.GrilleContrainte;
import pobj.motx.tme3.IVariable;

/**
 * Classe reprensentant une varia
 */
public class DicoVariable implements IVariable {
	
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
	public DicoVariable(int i, GrilleContrainte g) {
		ind = i;
		grilleC = g;
	}
	
	/**
    * Retourne le domaine de la variable, c’est-à-dire la liste des mots 
    * actuellement possibles pour cette position dans la grille de contraintes.
    * @return la liste des mots possibles pour cette variable
    */
	public List<String> getDomain(){
		return grilleC.getMotsPot().get(ind).getMots();
	}
	
	public String toString() {
		return "DicoVariable" + ind;
	}
	
	public GrilleContrainte getGrilleC() {
		return grilleC;
	}
	
	public int getInd() {
		return ind;
	}
}
