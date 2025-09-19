package pobj.motx.tme1;
/**
 * Classe de représentation Grille du jeu de mots croisés constitué d'une matrice de cases
 */
public class Grille {
	/** Matrice de cases qui représente la grille*/
    private Case[][] grille;
    
    /**
     * Construit une grille de taille spécifié
     * @param hauteur le nombre de lignes dans la grille
     * @param largeur le nombre de colonnes dans la grille
     */
    public Grille(int hauteur, int largeur){
        this.grille = new Case[hauteur][largeur];
        for (int i = 0; i < hauteur; i++) {
            for (int j = 0; j < largeur; j++) {
                grille[i][j] = new Case(i,j,' ');
            }
        }
    }
    
    /**
     * Accède à la case de coordonnées spécifiés
     * @param lig ligne où se trouve la case
     * @param col colonne où se trouve la case
     * @return la case correspondante
     */
    public Case getCase(int lig, int col){
        return grille[lig][col];
    }
    
    /**
     * Dessine la grille sur le terminal
     */
    public String toString(){
    		return GrilleLoader.serialize(this, false);
    }

    /**
     * Renvoie le nombre de lignes dans la grille
     * @return le nombre de lignes dans la grille
     */
    public int nbLig(){
    	return grille.length;
    }

    /**
     * Renvoie le nombre de colonnes dans la grille
     * @return le nombre de colonnes dans la grille
     */
    public int nbCol(){
        return grille[0].length;
    }
  
    /**
     * Fais une copie de la grille 
     * @return la copie de la grille
     */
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
