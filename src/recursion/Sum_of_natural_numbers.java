package recursion;

public class Sum_of_natural_numbers {
	public static void main(String[] args)
	{
		System.out.print("sum of natural numbers:" + sum(5));
	}
	static int sum(int n)
	{
		//base case
		if(n==0 ||n ==1)
		{
			return 1;
		}
		//recursive case
		return n + sum(n-1);
	}

}
