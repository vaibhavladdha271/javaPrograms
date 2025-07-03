package javaPrograms;

public class largestAndSecondLargest {

	public static void main(String[] args) {
		int arr[]= {1,2,99,-99,23};
		int largest=Integer.MIN_VALUE;
		int secondLargest=Integer.MIN_VALUE;
		for(int n:arr)
		{
			if(n>largest)
			{
				secondLargest=largest;
				largest=n; 
			}
			else if(n>secondLargest && n!=largest)
			{
				secondLargest=n;
			}
		}
		System.out.println("Largest number:"+largest);
		System.out.println("Second largest:"+secondLargest);

	}

}
