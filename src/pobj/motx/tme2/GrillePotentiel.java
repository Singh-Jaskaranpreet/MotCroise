package pobj.motx.tme2;

import java.util.ArrayList;
import java.util.List;

import pobj.motx.tme1.Emplacement;
import pobj.motx.tme1.Case;


/**
 * Représente une grille avec ses emplacements et les dictionnaires de mots
 * potentiels qui peuvent être placés dans chaque emplacement.
 */
public class GrillePotentiel {
	
	private GrillePlaces grille;
	private Dictionnaire dict;
	private List<Dictionnaire> motsPot = new ArrayList<Dictionnaire>();
	
	
	
	/**
	 * Construit une grille potentielle à partir d'une grille et d'un dictionnaire complet.
	 * 
	 * Pour chaque emplacement de la grille, une copie du dictionnaire est filtrée
	 * afin de ne garder que les mots de la bonne longueur et compatibles avec
	 * les lettres déjà placées.
	 * 
	 * @param grille la grille contenant les emplacements
	 * @param dicoComplet le dictionnaire complet à utiliser comme base
	 */
	public GrillePotentiel(GrillePlaces grille, Dictionnaire dicoComplet)
	{
		this.grille = grille;
		List<Emplacement> mots = grille.getPlaces();
		
		for(int i = 0; i<mots.size(); i++) 
		{
			dict=dicoComplet.copy();
			dict.filtreLongueur(mots.get(i).size());
			motsPot.add(dict);
		}
		
		//ici je perfer fais une autre boucle mais c'est possible de faire la meme
		for(int i=0;i<mots.size();i++)
		{
			Emplacement e= mots.get(i);
			
			for(int j=0; j<e.size(); j++)
			{
				Case c = e.getCase(j);
				if(c.isVide()==false) {
					this.motsPot.get(i).filtreParLettre(c.getChar(), j);	
				}
			}
		}
		dict = dicoComplet;
	}
	
	/**
	 * @param grille la grille contenant les emplacements
	 * @param dicoComplet le dictionnaire complet à utiliser comme base
	 * @param motpot les mots potentielles de chaque emplacements
	 */
	public GrillePotentiel(GrillePlaces grille, Dictionnaire dicoComplet, List<Dictionnaire> motpot)
	{
		this.grille = grille;
		dict = dicoComplet;
		List<Emplacement> mots = grille.getPlaces();
		List<Dictionnaire> ld = new ArrayList<>();;
		Case c;
		for (Dictionnaire d : motpot) {
		    ld.add(d.copy());
		}
		for(int i=0;i<mots.size();i++)
		{
			Emplacement e= mots.get(i);
			for(int j=0; j<e.size(); j++)
			{
				c = e.getCase(j);
				if(c.isVide()==false) {
					ld.get(i).filtreParLettre(c.getChar(), j);	
				}
			}
		}
		motsPot = ld;
	}	

	/**
	 * Retourne la liste des dictionnaires filtrés,
	 * un dictionnaire par emplacement de mot.
	 *
	 * @return la liste des dictionnaires de mots potentiels
	 */
	public List<Dictionnaire> getMotsPot()
	{
		return motsPot;
	}
	
	
	/**
	 * Vérifie si la grille est "morte", c'est-à-dire
	 * si un emplacement ne possède plus aucun mot possible.
	 *
	 * @return {@code true} si au moins un emplacement est vide, sinon {@code false}
	 */
	public boolean isDead(){
		for(Dictionnaire mot : motsPot) {
			if(mot.size()==0) return true;
		}
		return false;
	}
	
	
	/**
	 * Fixe un mot dans un emplacement et retourne une nouvelle grille potentielle.
	 * L'instance courante reste inchangée.
	 *
	 * @param m l'indice de l'emplacement
	 * @param soluce le mot à placer
	 * @return une nouvelle instance de {@code GrillePotentiel} avec le mot fixé
	 */
	public GrillePotentiel fixer(int m, String soluce)
	{	
		return new GrillePotentiel(grille.fixer(m, soluce), this.dict, motsPot);
	}
	
	/**
	 * Retourne la grille associée à cet objet.
	 * @return la grille de type {@link GrillePlaces} associée
	 */
	public GrillePlaces getGrille() {
		return grille;
	}
	
	/**
	 * Retourne le dictionnaire associé à cet objet.
	 * @return le dictionnaire de type {@link Dictionnaire} associé
	 */
	public Dictionnaire getDict() {
		return dict;
	}
}
