package il.ac.tau.cs.software1.collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class CollectionsExercise {

	/*
	 * @pre: mapsList != null && mapsList.size() > 0
	 * @post: the given list and the maps in it are not changed
	 */
	public static Map<Character, Integer> processDicts(List<Map<Character, Set<String>>> mapsList) { // Question 14
		Map<Character, Map<String,Integer>> dict = new HashMap<>();
		for(Map<Character, Set<String>> map : mapsList){
			for(Character key: map.keySet()){
				if(dict.get(key) == null)
					dict.put(key, new HashMap<>());
				stringCounter(dict.get(key), map.get(key));
			}
		}
		Map<Character, Integer> result = new HashMap<>();
		for(Character key: dict.keySet())
			result.put(key,mostRepeatedString(dict.get(key)));
		return result;
	}

	public static void stringCounter(Map<String,Integer> dict, Set<String> set){
		for(String s: set){
			if(dict.get(s) != null)
				dict.put(s, dict.get(s)+1);
			else
				dict.put(s,1);
		}
	}

	public static Integer mostRepeatedString(Map<String,Integer> map){
		Integer max = 0;
		for (String key: map.keySet()){
			Integer curr = map.get(key);
			if (curr > max)
				max = curr;
		}
		return max;
	}

	/*
	 * @pre: p is a prime number
	 * @pre: the numbers in lst are not negative
	 * @post: lst is not changed
	 */
	public static List<Integer> weirdSort(List<Integer> lst, int p) { // Question 15
		List<Integer> newList = new ArrayList<>(lst);
		Collections.sort(newList, new WeirdComparator(p));
		return newList;
	}

	private static class WeirdComparator implements Comparator<Integer>{
		private int p;

		public WeirdComparator(int p){
			this.p = p;
		}

		public int compare(Integer a, Integer b){
			return Double.compare(Math.cos(a % p),Math.cos(b % p)); 
		}
	}
}
