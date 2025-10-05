package pobj.motx.tme3;

import java.util.List;

import pobj.motx.tme2.Dictionnaire;
import pobj.motx.tme2.GrillePotentiel;

/**
 * Classe representant la contrainte de l'unicite d'un mot
 */
public class MotUnique implements IContrainte
{
	
	/** taille du mot */
	private int taille;
	
	
	/** emplacement du mot */
	private int m;
	
	
	
	
	
	/**
	 * Construit un mot unique a l'emplacement m dont la taille est t
	 * @param t taille du mot
	 * @param m emplacement du mot
	 */
	public MotUnique(int t, int m) 
	{
		taille = t;
		this.m = m;
	}
	
	
	
	
	
	/**
	 *Reduit le potentielle de certain emplacement pour qu'ils suivent les contraintes
	 *@param grille grille ou on va supprime le potentielle de certain emplacement
	 *@return cpt le nombre de mot supprime
	 */
	public int reduce(GrillePotentiel grille) 
	{
		List<Dictionnaire> ld = grille.getMotsPot();
		List<String> d;
		int cmp = 0;
		for(int i = 0; i<ld.size(); i++) {
			if(i!=m) {
				d = ld.get(i).getMots();
				if(d.size() != 0) {
					if(d.get(0).length() == taille) {
						if(d.remove(ld.get(m).get(0))) cmp++;
					}	
				}
			}
		}
		return cmp;
	}
	
	
	/**
     * Compare cette contrainte à un autre objet.
     * Deux contraintes {@code MotUnique} sont considérées égales
     * si elles concernent le même emplacement.
     *
     * @param other l’objet à comparer
     * @return  true si les deux contraintes concernent le même emplacement,
     *         false sinon
     */
    @Override
	public boolean equals(Object other) 
	{
		if(other == this) return true;
		if(other == null) return false;
		if(other instanceof MotUnique c) {
			return c.m == m;
		}
		return false;
	}
}
