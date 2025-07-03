package javaPrograms;

public class validParenthesis {

	public static void main(String[] args) {
		String s="(()))";
		int open=0,close=0;
		char ch[]=s.toCharArray();
		for(char c:ch)
		{
			if(c=='(')
			{
				open++;
			}
			else if(c==')')
			{
				close++;
			}
		}
		if(open==close)
		{
			System.out.println("String parenthesis is balanced");
		}
		else
		{
			System.out.println("String parenthesis is not balanced");
		}
	}

}
