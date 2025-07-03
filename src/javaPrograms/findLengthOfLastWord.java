package javaPrograms;

public class findLengthOfLastWord {

	public static void main(String[] args) {
		String s="Hello World";
		s=s.trim();
		char ch[]=s.toCharArray();
		int count=0;
		for(int i=ch.length-1;i>=0;i--)
		{
			if(ch[i]!=' ')
			{
				count++;
			}
			else if(count>0)
			{
				System.out.println(count);
				break;
			}
		}
	}

}
