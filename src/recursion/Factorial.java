package recursion;

public class Factorial {
	public static void main(String[] args)
	{
		System.out.print("factorial :" + fact(5));
	}
	static int fact(int n)
	{
		//base case
		if(n==0 || n==1)
		{
			return 1;
		}
		//recursive case
		return n*fact(n-1);
	}

}
