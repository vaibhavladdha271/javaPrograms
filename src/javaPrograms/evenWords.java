package javaPrograms;

public class evenWords {

	public static void main(String[] args) {
		String s="Sky is blue and vast";
		String s1[]=s.split(" ");
		for(String word:s1)
		{
			if((word.length()%2)==0)
			{
				System.out.println(word);
			}
		}
	}

}
