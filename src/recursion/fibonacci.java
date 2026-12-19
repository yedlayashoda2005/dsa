package recursion;

public class fibonacci {
	public static void main(String[] args)
	{
		System.out.print("fibonacci series:" + fib(5));
	}
	static int fib(int n)
	{
		//base case
		if(n==0 )
		{
			return 0;
		}
		if( n==1){
			return 1;
		}
		//recursive case
		return fib(n-1)+fib(n-2);
	}


}
