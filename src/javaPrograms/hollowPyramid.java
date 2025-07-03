package javaPrograms;

public class hollowPyramid {

	public static void main(String[] args) {
		int totalRows=5;
		for(int i=1;i<=totalRows;i++)
		{
			for(int j=1;j<=i;j++)
			{
				if((j==1)||(j==i))
				{
				System.out.print(j);
				}
				else if(i==totalRows)
				{
					System.out.print(j);
				}
				else
				{
					System.out.print(" ");
				}
//				System.out.print(j);
			}
			System.out.println();
		}
	}

}
