package javaPrograms;

public class MaxTripletProduct {

	public static void main(String[] args) {
		int a[]= {13,4,71,5,6,2,-10,-3,-5};
		int max1 = Integer.MIN_VALUE,max2 = Integer.MIN_VALUE,max3=Integer.MIN_VALUE,min1=Integer.MAX_VALUE,min2=Integer.MAX_VALUE;
		for(int n:a)
		{
			if(n>max1)
			{
				max3=max2;
				max2=max1;
				max1=n;
			}
			else if(n>max2)
			{
				max3=max2;
				max2=n;
			}
			else if(n>max3)
			{
				max3=n;
			}
			
			if(n<min1)
			{
				min2=min1;
				min1=n;
			}
			else if(n<min2)
			{
				min2=n;
			}
		}
		System.out.println("Max1:"+max1);
		System.out.println("Max2:"+max2);
		System.out.println("Max3:"+max3);
		System.out.println("Min1:"+min1);
		System.out.println("Min2:"+min2);
		System.out.println(max1*max2*max3);
		System.out.println(min1*min2*max1);
	}

}
