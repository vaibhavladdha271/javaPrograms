package javaPrograms;

public class replaceCharacter {

	public static void main(String[] args) {
		String str="Tomorrow";
		String output="";
//		StringBuilder strb=new StringBuilder();
		int count=0;
		for(int i=0;i<str.length();i++)
		{
			if(str.charAt(i)=='o')
			{
				count++;
				for(int j=0;j<count;j++)
				{
					output+="$";
				}
			}
			else
			{
				output+=str.charAt(i);
			}
		}
		System.out.println(output);
	}

}
