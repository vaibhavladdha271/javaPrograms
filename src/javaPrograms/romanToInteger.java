package javaPrograms;
import java.util.HashMap;

public class romanToInteger {

	public static void main(String[] args) {
		String s="VI";
		HashMap<Character,Integer> hashMap=new HashMap<Character,Integer>();
		hashMap.put('I', 1);
		hashMap.put('V', 5);
		hashMap.put('X', 10);
		char[] ch=s.toCharArray();
		int result=0,previousValue=0;
		
		for(int i=s.length()-1;i>=0;i--)
		{
			char currentChar=s.charAt(i);
			int currentValue=hashMap.get(currentChar);
			if(currentValue>=previousValue)
			{
				result=result+currentValue;
			}
			else
			{
				result=result-currentValue;
			}
			previousValue=currentValue;
			
		}
		System.out.println(result);
	}

}
