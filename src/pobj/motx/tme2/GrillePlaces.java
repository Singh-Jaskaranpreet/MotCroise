package pobj.motx.tme2;

import java.util.ArrayList;
import java.util.List;

import pobj.motx.tme1.Case;
import pobj.motx.tme1.Emplacement;
import pobj.motx.tme1.Grille;

/**
 * Classe représentant les emplacements de la grille
 */
public class GrillePlaces {

	private List<Emplacement> places;
	private Grille grille;
	private int places_horizontal;
	
	/**
	 * @param grille
	 */
	public GrillePlaces (Grille grille){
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

	/**
	 * @return
	 */
	public List<Emplacement> getPlaces(){
		return places;
	}
	
	/**
	 * @return
	 */
	public int getNbHorizontal(){
		return places_horizontal;
	}
	
	/**
	 *
	 */
	public String toString(){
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
	 * @param lig
	 * @return
	 */
	private List<Case> getLig(int lig){
		List<Case> list = new ArrayList<Case>();
		for(int i = 0; i<grille.nbCol(); i++) {
			list.add(grille.getCase(lig, i));
		}
		return list;
	}
	
	/**
	 * @param col
	 * @return
	 */
	private List<Case> getCol(int col){
		List<Case> list = new ArrayList<Case>();
		for(int i = 0; i<grille.nbLig(); i++) {
			list.add(grille.getCase(i, col));
		}
		return list;
	}
	
	/**
	 * @param cases
	 */
	private void cherchePlaces(List<Case> cases) {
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
	 * @param m
	 * @param soluce
	 * @return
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
