package javaPrograms;

public class MoveZeroToLeft {

	public static void main(String[] args) {
		int arr[]= {1,3,0,6,0,7,0,8,9};
		int temp;
		int j=0;
		for(int i=0;i<arr.length;i++)
		{
			if(arr[i]==0)
			{
				temp=arr[i];
				arr[i]=arr[j];
				arr[j]=temp;
				j++;
			}
		}
		for(int num:arr)
		{
			System.out.println(num);
		}
	}

}
