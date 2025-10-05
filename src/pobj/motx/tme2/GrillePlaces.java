package pobj.motx.tme2;

import java.util.ArrayList;
import java.util.List;

import pobj.motx.tme1.Case;
import pobj.motx.tme1.Emplacement;
import pobj.motx.tme1.Grille;

/**
 * Classe représentant les emplacements de mots d'une grille de mots croisés.
 */
public class GrillePlaces {

	private List<Emplacement> places;
	private Grille grille;
	private int places_horizontal;
	
	/**
	 * Construit les emplacements (horizontaux et verticaux) d'une grille.
	 * @param grille la grille source
	 */
	public GrillePlaces (Grille grille)
	{
		this.grille = grille;
		places = new ArrayList<Emplacement>();
		for(int i = 0; i<grille.nbLig(); i++) {
			cherchePlaces(getLig(i));
		}
		places_horizontal=places.size();
		for(int j = 0; j<grille.nbCol(); j++) {
			cherchePlaces(getCol(j));
		}
	}

	
	public Grille getGrille() {
		return grille;
	}
	
	
	/**
	 * Retourne la liste des emplacements trouvés dans la grille.
	 * @return la liste des emplacements
	 */
	public List<Emplacement> getPlaces()
	{
		return places;
	}
	
	
	
	
	/**
	 * Retourne le nombre d'emplacements horizontaux de la grille.
	 * @return le nombre d'emplacements horizontaux
	 */
	public int getNbHorizontal()
	{
		return places_horizontal;
	}
	
	
	
	
	/**
	 * Retourne une représentation textuelle des emplacements.
	 * Chaque mot est affiché suivi d'un point-virgule.
	 * @return une chaîne représentant les emplacements
	 */
	public String toString()
	{
		StringBuilder mots = new StringBuilder();
		for(Emplacement e : places) {
			for(int i = 0; i<e.size(); i++){
				mots.append(e.getCase(i).getChar());
			}
			mots.append(';');
		}
		return mots.toString();
	}
	
	
	
	
	
	/**
	 * Construit la liste des cases d'une ligne donnée.
	 * @param lig l'indice de la ligne
	 * @return la liste des cases de cette ligne
	 */
	private List<Case> getLig(int lig)
	{
		List<Case> list = new ArrayList<Case>();
		for(int i = 0; i<grille.nbCol(); i++) {
			list.add(grille.getCase(lig, i));
		}
		return list;
	}
	
	
	
	
	
	
	
	
	/**
	 * Construit la liste des cases d'une colonne donnée.
	 * @param col l'indice de la colonne
	 * @return la liste des cases de cette colonne
	 */
	private List<Case> getCol(int col)
	{
		List<Case> list = new ArrayList<Case>();
		for(int i = 0; i<grille.nbLig(); i++) {
			list.add(grille.getCase(i, col));
		}
		return list;
	}
	
	
	
	
	
	
	/**
	 * Recherche et ajoute les emplacements valides dans une séquence de cases (ligne ou colonne).
	 * @param cases la liste de cases à parcourir
	 */
	private void cherchePlaces(List<Case> cases) 
	{
		Emplacement mot = new Emplacement();
		for(Case c : cases){
			if(c.isPleine() == false) {
				mot.add(c);
			} else {
				if(mot.size()>1) {
					places.add(mot);
					mot = new Emplacement();
				} else {
					mot = new Emplacement();
				}
			}
		}
		if(mot.size()>1) {
			places.add(mot);
		}
	}
	
	
	
	
	
	/**
	 * Fixe un mot dans un emplacement donné et retourne une nouvelle grille
	 * avec ce mot placé (l'instance originale n'est pas modifiée).
	 *
	 * @param m l'indice de l'emplacement dans la liste
	 * @param soluce le mot à placer
	 * @return une nouvelle instance de {@code GrillePlaces} avec le mot fixé
	 */
	public GrillePlaces fixer(int m, String soluce) 
	{
		Grille new_g=this.grille.copy();
		
		GrillePlaces new_gp=new GrillePlaces(new_g);
		Emplacement emp_at_m = new_gp.places.get(m);
		Case c;
		
		for(int i =0;i<soluce.length();i++)
		{
			c=emp_at_m.getCase(i);
			c.setChar(soluce.charAt(i));
		}
		
		return new_gp;
	}
}
