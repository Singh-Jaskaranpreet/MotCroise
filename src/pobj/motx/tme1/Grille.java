package pobj.motx.tme1;

public class Grille {

    private Case[][] grille;
    
    public Grille(int hauteur, int largeur){
        this.grille = new Case[hauteur][largeur];
        for (int i = 0; i < hauteur; i++) {
            for (int j = 0; j < largeur; j++) {
                grille[i][j] = new Case(i,j,' ');
            }
        }
    }

    public Case getCase(int lig, int col){
        return grille[lig][col];
    }
    
    @Override
    public String toString(){
    		return GrilleLoader.serialize(this, false);
    }

    public int nbLig(){
    	return grille.length;
    }

    public int nbCol(){
        return grille[0].length;
    }
    
    public Grille copy() {
    	int lig = this.nbLig();
    	int col = this.nbCol();
    	Grille copie = new Grille(lig,col);
    	
    	for (int i = 0; i < lig; i++) {
            for (int j = 0; j < col; j++) {
                copie.grille[i][j].setChar(grille[i][j].getChar());
            }
        }
    	return copie;
    }
}
