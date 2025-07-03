package javaPrograms;
import java.util.HashMap;

public class frequencyOfCharacter {

	public static void main(String[] args) {
		String s="vaibhav";
		int a[]=new int[256];
		for(int i=0;i<s.length();i++)
		{
			a[s.charAt(i)]++;
		}
		for(int i=0;i<a.length;i++)
		{
			if(a[i]>0)
			{
				System.out.println((char)i+":"+a[i]);
			}
		}
//		char ch[]=s.toCharArray();
//		HashMap<Character,Integer>map=new HashMap<Character,Integer>();
//		for(char c:ch)
//		{
//			map.put(c, map.getOrDefault(c, 0)+1);
//			
//		}
//		for(char c:map.keySet())
//		{
//			System.out.println(c);
//			System.out.println(map.get(c));
//		}
	}

}
