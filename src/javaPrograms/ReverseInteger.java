package javaPrograms;

public class ReverseInteger {

	public static void main(String[] args) {
		int a=1230;
		int b=0;
//		String b=String.valueOf(a);
//		for(int i=b.length()-1;i>=0;i--)
//		{
//			System.out.print(b.charAt(i));
//		}
		int c=0;
		while(a!=0)
		{
		c=a%10;
		System.out.println("c:"+c);
		b=b*10+c;
		System.out.println("b:"+b);
		a=a/10;
		System.out.println("a:"+a);
		}
		System.out.println("b:"+b);
	}

}
