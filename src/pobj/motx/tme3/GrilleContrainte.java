package pobj.motx.tme3;

import java.util.ArrayList;
import java.util.List;

import pobj.motx.tme1.Case;
import pobj.motx.tme1.Emplacement;
import pobj.motx.tme2.Dictionnaire;
import pobj.motx.tme2.GrillePlaces;
import pobj.motx.tme2.GrillePotentiel;

public class GrilleContrainte extends GrillePotentiel{
	
	private List<IContrainte> contraintes;
	
	public GrilleContrainte(GrillePlaces grille, Dictionnaire dicoComplet) {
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
		/* Mis en commentaire sinon le Test3 ne maeche pas car plusieurs emplacement qui ont le meme potentiel de taille 1.
		for(int i = 0; i< this.getMotsPot().size(); i++) {
			if(this.getMotsPot().get(i).size() == 1) {
				IContrainte c = new MotUnique(i);
				contraintes.add(c);
			}
		}
		*/
		propage();
	}
	
	public GrilleContrainte(GrillePlaces grille, Dictionnaire dicoComplet, List<Dictionnaire> motpot, List<IContrainte> lcontrainte) {
		super(grille, dicoComplet, motpot);
		contraintes = lcontrainte;
		propage();
	}
	
	public GrilleContrainte fixer(int m, String soluce)
	{
		GrillePlaces g = this.getGrille().fixer(m, soluce);
		List<Emplacement> mots = g.getPlaces();
		List<Dictionnaire> ld = new ArrayList<>();
		for (Dictionnaire d : this.getMotsPot()) {
		    ld.add(d.copy());
		}
		for(int i=0;i<mots.size();i++)
		{
			Emplacement e= mots.get(i);
			for(int j=0; j<e.size(); j++)
			{
				Case c = e.getCase(j);
				if(c.isVide()==false) {
					ld.get(i).filtreParLettre(c.getChar(), j);	
				}
			}
		}
		List<IContrainte> lc = new ArrayList<>(contraintes);
		lc.add(new MotUnique(m));
		return new GrilleContrainte(super.getGrille().fixer(m, soluce),super.getDict(), ld, lc);
	}
	
	private boolean propage() {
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
	
	public List<IContrainte> getContraintes(){
		return contraintes;
	}
}
