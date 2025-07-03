package javaPrograms;

import java.util.HashMap;
import java.util.Map;

public class FindFirstNonRepeatingChar {

	public static void main(String[] args) {
		String str="swiss";
		HashMap<Character,Integer> map=new HashMap<Character,Integer>();
		char[] ch=str.toCharArray();
		int counter=1;
		for(int i=0;i<ch.length;i++)
		{
			if(map.containsKey(ch[i]))
			{
			map.put(ch[i], map.get(ch[i])+1);
			}
			else
			{
				map.put(ch[i], counter);
			}
		}
		for(Map.Entry<Character,Integer> entryMap:map.entrySet())
		{
			if(entryMap.getValue()==1)
			{
			System.out.println(entryMap.getKey());
			break;
			}
		}
	}

}
