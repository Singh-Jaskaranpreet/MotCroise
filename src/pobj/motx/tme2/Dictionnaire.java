package pobj.motx.tme2;

import java.util.ArrayList;
import java.util.List;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

/**
 * Un ensemble de mots.
 *
 */
public class Dictionnaire
{

	// stockage des mots
	private List<String> mots = new ArrayList<>();
	private EnsembleLettre[] cache = null;
	

	/**
	 * Ajoute un mot au Dictionnaire, en dernière position.
	 * @param mot à ajouter, il sera stocké en minuscules (lowerCase)
	 */
	public void add(String mot) 
	{
		mots.add(mot.toLowerCase());
	}

	
	
	
	/**
	 * Taille du dictionnaire, c'est à dire nombre de mots qu'il contient.
	 * @return la taille
	 */
	public int size() 
	{
		return mots.size();
	}
	
	
	
	
	/**
	 * Accès au i-eme mot du dictionnaire.
	 * @param i l'index du mot recherché, compris entre 0 et size-1.
	 * @return le mot à cet index
	 */
	public String get(int i) 
	{
		return mots.get(i);
	}

	
	
	
	/**
	 * Rend une copie de ce Dictionnaire.
	 * @return une copie identique de ce Dictionnaire
	 */
	public Dictionnaire copy () 
	{
		Dictionnaire copy = new Dictionnaire();
		copy.mots.addAll(mots);
		copy.cache = this.cache;
		return copy;
	}

	
	
	
	
	/**
	 * Retire les mots qui ne font pas exactement "len" caractères de long.
	 * Attention cette opération modifie le Dictionnaire, utiliser copy() avant de filtrer pour ne pas perdre d'information.
	 * @param len la longueur voulue 
	 * @return le nombre de mots supprimés
	 */
	public int filtreLongueur(int len) 
	{
		List<String> cible = new ArrayList<>();
		int cpt=0;
		for (String mot : mots) {
			if (mot.length() == len)
				cible.add(mot);
			else
				cpt++;
		}
		mots = cible;
		if(cpt>0) {
			cache = null;
		}
		return cpt;
	}

	
	
	
	/**
     * Retourne une représentation textuelle du dictionnaire.
     * @return une chaîne représentant ce dictionnaire
     */
	
	
	@Override
	public String toString() 
	{
		if (size() == 1) {
			return mots.get(0);
		} else {
			return "Dico size =" + size();
		}
	}
	
	
	
	/**
     * Charge un dictionnaire depuis un fichier texte.
     * Chaque ligne du fichier correspond à un mot ajouté au dictionnaire.
     *
     * @param path chemin du fichier à charger
     * @return une nouvelle instance de {@code Dictionnaire} contenant les mots
     */
	
	public static Dictionnaire loadDictionnaire(String path)
	{
		Dictionnaire dict = new Dictionnaire();
		try (BufferedReader br = new BufferedReader(new FileReader(path))) {
			for (String line = br.readLine() ; line != null ; line = br.readLine() ) {
				dict.add(line);
			}
			} catch (IOException e) {
				e.printStackTrace();
			}
		return dict;
	}
	
	
	
	
	
	/**
     * Filtre les mots du dictionnaire pour ne conserver que ceux 
     * qui contiennent un caractère donné à une position précise.
     * @param c le caractère attendu
     * @param i la position (index, en partant de 0)
     * @return le nombre de mots supprimés
     */
	
	public int filtreParLettre(char c, int i) 
	{
		List<String> new_mots=new ArrayList<>();
		int cmp=0;
		
		for(String s: this.mots )
		{
			char c_at_i=s.charAt(i);
			
			if( i<s.length() && (c_at_i==c))
			{
				new_mots.add(s);
			}
			else
			{
				cmp++;
			}
		}
		this.mots = new_mots;
		if(cmp>0) {
			cache = null;
		}
		return cmp;
	}
	
	/**
     * Filtre les mots du dictionnaire pour ne conserver que ceux 
     * qui contiennent l'ensemble des caractères donné à une position précise.
     * @param ens l'ensemble attendu
     * @param i la position (index, en partant de 0)
     * @return le nombre de mots supprimés
     */
	public int filtreParEnsemble(EnsembleLettre ens, int i) 
	{
		List<String> new_mots=new ArrayList<>();
		int cmp=0;
		
		for(String s: mots )
		{		
			if( ens.contains(s.charAt(i)))
			{
				new_mots.add(s);
			}
			else
			{
				cmp++;
			}
		}
		mots = new_mots;
		if(cmp>0) {
			cache = null;
		}
		return cmp;
	}
	
	public List<String> getMots(){
		return mots;
	}
	
	/**
	 * Retourne l'ensemble des lettres a la position i
	 * @param i position a laquelle on cherche la lettre
	 * @return l'ensemble des lettres a la position i
	 */
	public EnsembleLettre charAt(int i) {
		EnsembleLettre l = new EnsembleLettre(new ArrayList<>());
		if(mots.isEmpty()) return l;
		if(cache == null) cache = new EnsembleLettre[mots.get(0).length()];
		if(cache[i] == null) {
			for(String s : mots) {
				l.add(s.charAt(i));
			}
			cache[i] = l;
		}
		return cache[i];
	}
}
