package javaPrograms;

import java.util.Arrays;

public class swapLetters {

	public static void main(String[] args) {
		String s="1a2b3c";
		char inputArray[]=s.toCharArray();
		int left=0;
		int right=inputArray.length-1;
		char temp;
		while(left<right)
		{
			if(!Character.isLetter(inputArray[left]))
			{
				left++;
			}
			else if(!Character.isLetter(inputArray[right]))
			{
				right--;
			}
			else
			{
				temp=inputArray[left];
				inputArray[left]=inputArray[right];
				inputArray[right]=temp;
				left++;
				right--;
			}
		}
		System.out.println(new String(inputArray));
	}

}
