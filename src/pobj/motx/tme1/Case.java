package pobj.motx.tme1;

/**
 * Classe représentant une case dans une grille de mots.
 * Une case est caractérisée par sa position (ligne et colonne) et par son contenu.
 */

public class Case 
{
	/** ligne où se trouve la case */
    private int ligne;
	/** colonne où se trouve la case */ 
    private int colonne;
    /** contenu de la case     */
    private char c;

    
    
    /**
	 * Construit une case de coordonnées initiales spécifiés avec un caratère spécifié.
	 * @param lig ligne où se trouve la case
	 * @param col colonne où se trouve la case
	 * @param c contenu dans la Case    
	 */
    public Case(int lig, int col, char c)
    {
        this.ligne = lig;
        this.colonne = col;
        this.c = c;
    }
    
    
    
    
    /**
     * Accède à la ligne de la case
     * @return la ligne de la case
     */
    public int getLig()
    {
        return ligne;
    }

    
    
    
    /**
     * Accède à la colonne de la case
     * @return la colonne de la case
     */
    public int getCol()
    {
        return colonne;
    }
    
    
    
    
    /**
     * Accède au contenu de la case
     * @return le contenu de la case
     */
    public char getChar()
    {
        return c;
    }
    
    
    
    
    /**
     * Modifie le contenu de la case
     * @param c nouveau contenu à assigner à la case
     */
    public void setChar(char c)
    {
        this.c = c;
    }
    
    
    
    
    /**
     * Vérifie si le contenu de la case est vide
     * @return true si la case est vide sinon false
     */
    public boolean isVide()
    {
        return this.c == ' ';
    }
    
    
    
    /**
     * Vérifie si le contenu de la case est pleine
     * @return true si la case est pleine sinon false
     */
    public boolean isPleine()
    {
        return this.c == '*';
    }
    
}
