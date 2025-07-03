package javaPrograms;

import java.util.ArrayList;
import java.util.List;

public class arrayPractice {

	public static void main(String[] args) {
		 int[] arr = {1, 2, 3, 5, 6}; // Example input
	     int n = 6; // Array contains numbers from 1 to 6
	     int missingNumber = findMissingNumber(arr, n);
	     System.out.println("The missing number is: " + missingNumber);
	     
	    long startTime=System.nanoTime();
	    List<Integer> arrayList=new ArrayList<>();
	    for(int i=0;i<1000000;i++)
	    {
	    	arrayList.add(i);
	    }
	    long endTime=System.nanoTime();
	    System.out.println("Total time taken:"+(endTime-startTime));
	}
	public static int findMissingNumber(int arr[],int n)
	{
		int expectedSum=n*(n+1)/2;
		int actualSum=0;
		int missingNumber;
		for(int num:arr)
		{
			actualSum+=num;
		}
		missingNumber=expectedSum-actualSum;
		return missingNumber;
		
	}
}
