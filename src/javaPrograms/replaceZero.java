package javaPrograms;

public class replaceZero {

	public static void main(String[] args) {
		int a[]= {1,0,2,0,3,0};
		int temp=0;
		int value1=0;
		for(int i=0;i<a.length-1;i++)
		{
			if(a[i]!=0)
			{
				temp=a[value1];
				a[value1]=a[i];
				a[i]=temp;
				value1++;
			}
//			System.out.println(a[i]);
			
		}
		for(int n:a)
		{
			System.out.print(n+" ");
		}

	}

}
