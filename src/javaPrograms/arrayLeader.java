package javaPrograms;

public class arrayLeader {

	public static void main(String[] args) {
		int[] arr= {16,17,4,3,5,2};
		int maxRight=arr.length-1;
		for(int index=4;index>=0;index--)
		{
			if(arr[index]>maxRight)
			{
				maxRight=arr[index];
			}
		}
		System.out.println(maxRight);
	}

}
