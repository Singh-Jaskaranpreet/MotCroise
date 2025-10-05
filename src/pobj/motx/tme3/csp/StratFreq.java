package pobj.motx.tme3.csp;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import pobj.motx.tme3.ICSP;
import pobj.motx.tme3.IVariable;

public class StratFreq implements IChoixValeur{
	
	public List<String> orderValues(ICSP problem, IVariable v){
		
		int t = v.getDomain().size();
		
		int[] listScore = new int[t];
		Map<String,Integer> dico = new HashMap<>();
		Map<Character, Integer> points = new HashMap<>();

        for (char c : new char[]{'a','e','i','l','n','o','r','s','t','u'}) points.put(c, 1);
        for (char c : new char[]{'d','m','g'}) points.put(c, 2);
        for (char c : new char[]{'b','c','p'}) points.put(c, 3);
        for (char c : new char[]{'f','h','v'}) points.put(c, 4);
        for (char c : new char[]{'j','q'}) points.put(c, 8);
        for (char c : new char[]{'k','w','x','y','z'}) points.put(c, 10);
		
		
		for(int i = 0; i < t; i++) {
			String mot = v.getDomain().get(i);
			int score = 0;
			for(int j = 0; j < mot.length(); j++) {
				score += points.get(mot.charAt(j));
			}
			listScore[i] = score;
			score = 0;
		}
		
		for(int k = 0; k < t; k++) {
			dico.put(v.getDomain().get(k), listScore[k]);
		}
		
		v.getDomain().clear();
		for(int l = 0; l < t; l++) {
			v.getDomain().add(this.faible(dico));
		}
		
		return v.getDomain();
	}
	
	public String faible(Map<String,Integer> dico) {
		int f = Integer.MAX_VALUE;
		String v = null;
		for(String cle : dico.keySet()) {
			if(dico.get(cle) < f) {
				f = dico.get(cle);
				v = cle;
			}
		}
		dico.remove(v);
		return v;
	}
}
