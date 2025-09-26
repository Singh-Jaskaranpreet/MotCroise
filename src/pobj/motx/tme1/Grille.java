package pobj.motx.tme1;
/**
 * Classe représentant une grille pour un jeu de mots croisés.
 * La grille est constituée d'une matrice de {@link Case}.
 */

public class Grille 
{
	/** Matrice de cases qui représente la grille*/
    private Case[][] grille;
    
    
   
    /**
     * Construit une grille de taille spécifié
     * @param hauteur le nombre de lignes dans la grille
     * @param largeur le nombre de colonnes dans la grille
     * Chaque case est initialisée avec un caractère vide
     */
    public Grille(int hauteur, int largeur)
    {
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
    public Case getCase(int lig, int col)
    {
        return grille[lig][col];
    }
    
    
    
    
    
    /**
     *Dessine la grille sur le terminal
     *La méthode utilise est GrilleLoader.serialize pour générer l'affichage.
     *@return la représentation de la grille sous forme de chaîne de caractères
     */
    public String toString()
    {
    		return GrilleLoader.serialize(this, false);
    }
    
    
    
    

    /**
     * Retourne le nombre de lignes dans la grille
     * @return le nombre de lignes dans la grille
     */
    public int nbLig()
    {
    	return grille.length;
    }

    
    
    
    
    
    /**
     * Retourne le nombre de colonnes dans la grille
     * @return le nombre de colonnes dans la grille
     */
    public int nbCol()
    {
        return grille[0].length;
    }
  
    
    
    
    
    
    /**
     * Crée une copie indépendante de la grille.
     * Chaque case est dupliquée avec son contenu.
     * @return une nouvelle grille identique à la grille courante
     */
    public Grille copy() 
    {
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
