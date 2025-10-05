package pobj.motx.tme3;

import java.util.ArrayList;
import java.util.List;

import pobj.motx.tme1.Case;
import pobj.motx.tme1.Emplacement;
import pobj.motx.tme2.Dictionnaire;
import pobj.motx.tme2.GrillePlaces;
import pobj.motx.tme2.GrillePotentiel;

/**
 * Classe qui represente une grillePotentiel mais avec des contraintes.
 */
public class GrilleContrainte extends GrillePotentiel{
	
	/** Liste des contraintes */
	private List<IContrainte> contraintes;
	
	
	
	
	
	/**
	 * Construit la grille en cherchant les contraintes
	 * @param grille la grille contenant les emplacements
	 * @param dicoComplet le dictionnaire complet à utiliser comme base
	 */
	public GrilleContrainte(GrillePlaces grille, Dictionnaire dicoComplet) 
	{
		super(grille, dicoComplet);
		contraintes = new ArrayList<IContrainte>();
		List<Emplacement> ho = new ArrayList<Emplacement>();
		List<Emplacement> ve = new ArrayList<Emplacement>();
		int nb=0;
		for(Emplacement emp : grille.getPlaces()) {
			if(nb<grille.getNbHorizontal()) {
				ho.add(emp);
				nb++;
			} else {
				ve.add(emp);
			}
		}
		
		Case ch;
		Case cv;
		Emplacement v;
		Emplacement h;
		
		for(int m1 = 0; m1<ho.size(); m1++) {
			h = ho.get(m1);
			for(int c1 = 0; c1<h.size(); c1++) {
				ch = h.getCase(c1);
				for(int m2 = 0; m2<ve.size(); m2++) {
					v = ve.get(m2);
					for(int c2 = 0; c2< v.size(); c2++) {
						cv = v.getCase(c2);
						if(ch.isVide()) {
							if(ch.getLig() == cv.getLig() && ch.getCol() == cv.getCol()) {
								IContrainte c = new CroixContrainte(m1,c1,nb+m2,c2);
								contraintes.add(c);
							}
						}
					}
				}
			}
		}
		propage();
	}
	
	
	
	/**
	 * Construit la grille en diminuant les mots possibles pour chaque emplacement s'il ne suit pas les contraintes
	 * @param grille la grille contenant les emplacements
	 * @param dicoComplet le dictionnaire complet à utiliser comme base
	 * @param motpot les mots potentielles de chaque emplacements
	 * @param lcontrainte la liste des contraintes
	 */
	public GrilleContrainte(GrillePlaces grille, Dictionnaire dicoComplet, List<Dictionnaire> motpot, List<IContrainte> lcontrainte) 
	{
		super(grille, dicoComplet, motpot);
		contraintes = lcontrainte;
		propage();
	}
	
	
	
	
	
	/**
	 * Fixe un mot dans un emplacement et retourne une nouvelle grille contrainte.
	 * L'instance courante reste inchangée.
	 *
	 * @param m l'indice de l'emplacement
	 * @param soluce le mot à placer
	 * @return une nouvelle instance de {@code GrilleContrainte} avec le mot fixé
	 */
	public GrilleContrainte fixer(int m, String soluce)
	{
		//List<IContrainte> lc = new ArrayList<>(contraintes);
		//lc.add(new MotUnique(soluce.length(), m));
		return new GrilleContrainte(super.getGrille().fixer(m, soluce),super.getDict(), super.getMotsPot(), contraintes);
	}
	
	
	
	
	
	
	/**
	 * @return true si on a bien supprimer les mots des emplacements
	 * 		   false si un emplacement n'a plus de mot possible
	 */
	private boolean propage() 
	{
		int nb = 0;
		while(true) {
			for(IContrainte c : contraintes) {
				nb += c.reduce(this);
			}
			if(this.isDead()) return false;
			if(nb == 0) return true;
			nb = 0;
		}
	}
	
	
	/**
     * Retourne la liste des contraintes appliquées à cette grille.
     *
     * @return la liste des contraintes
     */
	public List<IContrainte> getContraintes(){
		return contraintes;
	}
}
