package javaPrograms;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class replaceVowelWithX {

	public static void main(String[] args) {
		String s="the quick brown fox jumps over the lazy dog";
		s=s.toLowerCase();
//		boolean flag=checkPanagram(s);
		boolean flag=checkPanagramUsingSet(s);
		if(flag==true)
		{
			System.out.println("Input string is panagram");
		}
		else {
			System.out.println("Input string is not panagram");
		}
	}
	
	public static boolean checkPanagram(String s)
	{
		if(s.length()<26)
		{
			return false;
		}
		else {
		for(char c='a';c<='z';c++)
			{
				if(s.indexOf(c)==-1)
				{
					return false;
				}
			}
		}
		return true; 
	}
	
	public static boolean checkPanagramUsingSet(String s)
	{
		Set<Character> set=new HashSet<Character>();
		char input[]=s.toCharArray();
		for(char c:input)
		{
			if(Character.isLetter(c))
			{
				set.add(c);
			}
		}
		if(set.size()==26)
		{
			return true;
		}
		return false;
	}
}
