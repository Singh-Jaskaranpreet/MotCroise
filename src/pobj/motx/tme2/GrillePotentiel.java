package pobj.motx.tme2;

import java.util.ArrayList;
import java.util.List;

import pobj.motx.tme1.Emplacement;
import pobj.motx.tme1.Case;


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
		
		//ici je perfer fais un autre boucle mais c'est possible de faire la meme
	
		for(int i=0;i<mots.size();i++)
		{
			Emplacement e= mots.get(i);
			
			for(int j=0; j<e.size(); j++)
			{
				Case c = e.getCase(j);
				
				char c_at_c=c.getChar();
				if(c_at_c!=' ')
				{
					this.motsPot.get(i).filtreParLettre(c_at_c, j);
					
				}
		
				}
		}
		
		
		dict = dicoComplet;
	}
	
	
	
	public List<Dictionnaire> getMotsPot()
	{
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
	
	
	
	public GrillePotentiel fixer(int m, String soluce)
	{
		return new GrillePotentiel(this.grille.fixer(m, soluce),this.dict);
	}
	
	
	
}
