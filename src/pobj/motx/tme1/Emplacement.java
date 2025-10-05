package pobj.motx.tme1;

import java.util.ArrayList;
import java.util.List;

/**
 * Classe représentant un emplacement dans une grille de mots croisés.
 * Un emplacement est une suite de cases formant un mot.
 */

public class Emplacement 
{
	/** Liste des cases contenues dans cet emplacement */
	private List<Case> cases;
	
	/** Construit un emplacement vide */
	public Emplacement() 
	{
		this.cases = new ArrayList<>();
	}
	
	
	
	
	/**
     * Ajoute une case à la fin de l'emplacement.
     * @param e la case à ajouter
     */
	public void add(Case e) 
	{
		cases.add(e);
	}
	
	
	
	

	/**
     * Retourne le nombre de cases contenues dans l'emplacement.
     * @return la taille de l'emplacement
     */
	public int size() 
	{
		return cases.size();
	}
	

	
	
	
	/**
     * Accède à la case située à la position spécifiée dans l'emplacement.
     * @param i l'indice de la case à récupérer
     * @return la case à l'indice i
     */
	public Case getCase(int i) 
	{
		return cases.get(i);
	}
	
	/**
	 * Regarde si un emplacement a une case vide
	 * @return true si l'emplacement possede une case vide
	 */
	public boolean hasCaseVide() {
		for(Case c : cases) {
			if(c.isVide()) {
				return true;
			}
		}
		return false;
	}
	
	
	/**
     * Retourne le mot formé par les cases de cet emplacement.
     * Chaque caractère de la case est concaténé dans l'ordre de l'emplacement.
     * @return le mot correspondant à cet emplacement
     */
	
	@Override
	public String toString() 
	{
		StringBuilder mot = new StringBuilder();
		for(Case c : this.cases) {
			mot.append(c.getChar());
		}
		return mot.toString();
	}
}
