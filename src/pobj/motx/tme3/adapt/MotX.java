package pobj.motx.tme3.adapt;

import java.util.ArrayList;
import java.util.List;

import pobj.motx.tme1.Emplacement;
import pobj.motx.tme3.GrilleContrainte;
import pobj.motx.tme3.ICSP;
import pobj.motx.tme3.IVariable;

/**
 * Représente un problème de mots croisés (ou de mots à contraintes) sous la forme d’un CSP
 */
public class MotX implements ICSP
{
	
	/** Liste des variables de dictionnaire représentant les mots à placer dans la grille. */
	private List<DicoVariable> listD;
	private GrilleContrainte grille;

    /**
     * Construit un problème de mots croisés à partir d’une grille de contraintes donnée.
     * @param gc la grille de contraintes utilisée pour initialiser le problème
     */
	
	
	
	public MotX(GrilleContrainte gc) 
	{
		grille = gc;
		listD = new ArrayList<DicoVariable>();
		List<Emplacement> le = gc.getGrille().getPlaces();
		for(int i=0;i<le.size();i++) {
			if(le.get(i).hasCaseVide()) {
				listD.add(new DicoVariable(i,gc));
			}
		}
	}
	
    /**
     * Retourne la liste des variables du problème.
     * @return une liste de variables correspondant aux mots à placer
     */
	public List<IVariable> getVars()
	{
		List<IVariable> liv = new ArrayList<>();
		for(DicoVariable d : listD) {
			liv.add(d);
		}
		return liv;
	}
	
	
	
	
	/**
     * Vérifie si le CSP est cohérent, c’est-à-dire si toutes les variables
     * ont encore au moins une valeur possible dans leur domaine.
     *
     * @return {@code true} si tous les domaines sont non vides, {@code false} sinon
     */
	public boolean isConsistent() 
	{
		for(DicoVariable d : listD) {
			if(d.getDomain().size() == 0) {
				return false;
			}
		}
		return true;
	}
	
	
	
	
    /**
     * Retourne une nouvelle instance du problème après avoir affecté une valeur
     * (mot) à une variable donnée.
     * @param vi  la variable à laquelle on affecte une valeur
     * @param val la valeur (mot) assignée à cette variable
     * @return une nouvelle instance de {@code MotX} représentant l’état du CSP après affectation,
     *         ou {@code null} si la variable n’est pas de type {@link DicoVariable}
     */
	public ICSP assign(IVariable vi, String val) 
	{
		if(vi instanceof DicoVariable d) {
			return new MotX(d.getGrilleC().fixer(d.getInd(), val));
		}
		return null;
	}
	
	/**
     * Retourne la grille de contraintes associée à ce problème.
     *
     * @return la GrilleContrainte} liée à ce problème CSP
     */
	public GrilleContrainte getGrille() {
		return grille;
	}
}
