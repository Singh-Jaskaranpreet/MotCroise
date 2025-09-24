package pobj.motx.tme2;

import java.util.ArrayList;
import java.util.List;

import pobj.motx.tme1.Emplacement;

/**
 * 
 */
public class GrillePotentiel {
	
	private GrillePlaces grille;
	private Dictionnaire dict;
	private List<Dictionnaire> motsPot = new ArrayList<Dictionnaire>();
	/**
	 * @param grille
	 * @param dicoComplet
	 */
	public GrillePotentiel(GrillePlaces grille, Dictionnaire dicoComplet){
		this.grille = grille;
		List<Emplacement> mots = grille.getPlaces();
		for(int i = 0; i<mots.size(); i++) {
			dict=dicoComplet.copy();
			dict.filtreLongueur(mots.get(i).size());
			motsPot.add(dict);
		}
		dict = dicoComplet;
	}
	
	public List<Dictionnaire> getMotsPot(){
		return motsPot;
	}
	
	/**
	 * @return
	 */
	public boolean isDead(){
		for(Dictionnaire mot : motsPot) {
			if(mot.size()==0) return true;
		}
		return false;
	}
}
