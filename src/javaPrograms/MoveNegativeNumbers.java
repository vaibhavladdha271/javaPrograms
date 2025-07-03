package javaPrograms;

public class MoveNegativeNumbers {

	public static void main(String[] args) {
		int [] arr = {-1,2,3,-4,-7,8};
		int j=0;
		int temp=0;
		for(int i=0;i<=arr.length-1;i++)
		{
			if(arr[i]<0)
			{
				temp=arr[i];
				arr[i]=arr[j];
				arr[j]=temp;
				j++;
			}
		}
		for(int a:arr)
		{
			System.out.println(a);
		}
		
	}

}
