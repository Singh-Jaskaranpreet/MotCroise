package pobj.motx.tme1;

import java.util.ArrayList;
import java.util.List;

/**
 * Classe de représentation Emplacement contenant une liste de cases.
 */
public class Emplacement {
	/** Liste des cases contenues dans cet emplacement */
	private List<Case> cases;
	
	/** Construit un emplacement vide */
	public Emplacement() {
		this.cases = new ArrayList<>();
	}
	
	/**
     * Ajoute une case à la fin de l'emplacement.
     * @param e la case à ajouter
     */
	public void add(Case e) {
		cases.add(e);
	}
	

    /**
     * Renvoie la taille de l'emplacement.
     * @return la taille de l'emplacement
     */
	public int size() {
		return cases.size();
	}
	

    /**
     * Accède à la case spécifiée de l'emplacement.
     * @param i position de la case dans l'emplacement
     * @return la case à la position i
     */
	public Case getCase(int i) {
		return cases.get(i);
	}
	
	/**
	 * Renvoie le mot à cet emplacement
	 * @return le mot à cet emplacement
	 */
	public String toString() {
		StringBuilder mot = new StringBuilder();
		for(Case c : this.cases) {
			mot.append(c.getChar());
		}
		return mot.toString();
	}
}
