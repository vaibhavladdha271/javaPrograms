package javaPrograms;

import java.util.stream.Collectors;

public class stringImmutability {

	public static void main(String[] args) {
		String str="Hello World";
		StringBuilder sb=new StringBuilder(str);
		System.out.println(sb.reverse().toString());
		String reversed="";
		for(int i=str.length()-1;i>=0;i--)
		{
			char ch=str.charAt(i);
			reversed=reversed+ch;
		}
		System.out.println(reversed);
		char ch[]=str.toCharArray();
		char temp;
		for(int i=0,j=ch.length-1;i<j;i++,j--)
		{
			temp=ch[i];
			ch[i]=ch[j];
			ch[j]=temp;
		}
		String reversedString=new String(ch);
		System.out.println(reversedString);
		System.out.println(sb.chars().mapToObj(c->(char)c).collect(Collectors.collectingAndThen(Collectors.toList(), lst -> {
            java.util.Collections.reverse(lst);
            return lst.stream();
        })).map(String::valueOf)
                .collect(Collectors.joining()));
		String reversed1="";
		reversed1=reversed1+str.substring(1) + str.charAt(0);
		System.out.println(reversed1);
		String palindromeStr="vaibhav";
		System.out.println(isPalindrome(palindromeStr));

		String statement="This is a test";
		String words[]=statement.split(" ");
		String reverseString="";
		for(String word: words)
		{
			for(int i=word.length()-1;i>=0;i--)
			{
				reverseString=reverseString+word.charAt(i);
			}
			reverseString=reverseString+" ";
		}
		
		System.out.println(reverseString);
	}
	
	public static boolean isPalindrome(String str)
	{
		int left=0;
		int right=str.length()-1;
		while(left<right)
		{
		if(str.charAt(left)!=str.charAt(right))
		{
			return false;
		}
		left++;
		right--;
		}
		return true;
	}
}
