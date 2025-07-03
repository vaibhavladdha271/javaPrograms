package javaPrograms;

public class FindMaxDifference {

	public static void main(String[] args) {
		int[] arr= {10,90,2,40,1,25};
		int largest=arr[0];
		int smallest=arr[0];
		
		for(int i=0;i<arr.length;i++)
		{
			if(arr[i]>largest)
			{
				largest=arr[i];
			}
			else if(arr[i]<smallest)
			{
				smallest=arr[i];
			}
		}
		System.out.println("Largest number: "+largest);
		System.out.println("Smallest number: "+smallest);
		System.out.println("Maximum difference: "+(largest-smallest));
	}

}
