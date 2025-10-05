package pobj.motx.tme3;

import pobj.motx.tme2.Dictionnaire;
import pobj.motx.tme2.EnsembleLettre;
import pobj.motx.tme2.GrillePotentiel;

/**
 * Classe representant une contraintes entre l'intersection entre deux emplacements
 */
public class CroixContrainte implements IContrainte 
{
	
	/**
	 * m1 et m2 sont les emplacements
	 * c1 et c2 sont les cases de m1 et m2 respectivement
	 */
	int m1, m2, c1, c2;
	
	
	
	
	
	/**
	 * @param m1 emplacement 1
	 * @param c1 case de l'emplacement 1
	 * @param m2 emplacement 2
	 * @param c2 case de l'emplacement 2
	 */
	public CroixContrainte(int m1, int c1, int m2, int c2) 
	{
		this.m1 = m1;
		this.m2 = m2;
		this.c1 = c1;
		this.c2 = c2;
	}
	
	
	
	
	
	
	/**
	 *Reduit le potentielle de certain emplacement pour qu'ils suivent les contraintes
	 *@param grille grille ou on va supprime le potentielle de certain emplacement
	 *@return cpt le nombre de mot supprime
	 */
	public int reduce(GrillePotentiel grille) 
	{
		Dictionnaire mot1 = grille.getMotsPot().get(m1);
		Dictionnaire mot2 = grille.getMotsPot().get(m2);
		
		EnsembleLettre e1 = mot1.charAt(c1);
		EnsembleLettre e2 = mot2.charAt(c2);
		int taille = e1.size();
		e1.intersection(e2);

		int cpt = 0;
		if(e1.size()<taille) {
			cpt +=mot1.filtreParEnsemble(e1, c1);
		}
		if(e1.size()<e2.size()) {
			cpt +=mot2.filtreParEnsemble(e1, c2);
		}

		return cpt;
	}
	
	
	
	
	/**
     * Compare cette contrainte à un autre objet.
     * Deux contraintes de croisement sont considérées égales si elles concernent
     * exactement les mêmes emplacements et positions dans les mots.
     *
     * @param other l’objet à comparer
     * @return  true si les deux contraintes sont identiques,  false sinon
     */
    @Override
	public boolean equals(Object other) 
	{
		if(other == this) return true;
		if(other == null) return false;
		if(other instanceof CroixContrainte c) {
			return (c.m1 == this.m1 && c.c1 == this.c1 && c.m2 == this.m2 && c.c2 == this.c2);
		}
		return false;
	}
}