package javaPrograms;

public class FindLargestSmallestAnd2ndLargest {

	public static void main(String[] args) {
		int[] arr= {23,5,1,89,65,0,23,432,1};
		int largest=arr[0];
		int smallest=arr[0];
		int secondlargest=arr[0];
		for(int i=1;i<arr.length-1;i++)
		{
			if(arr[i]>largest)
			{
				secondlargest=largest;
				largest=arr[i];
			}
			else if(arr[i]<smallest)
			{
				smallest=arr[i];
			}
		}
		System.out.println(largest);
		System.out.println(secondlargest);
		System.out.println(smallest);
	}

}
