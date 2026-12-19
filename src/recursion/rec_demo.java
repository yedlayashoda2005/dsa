package recursion;

public class rec_demo {
	static void rec(int n)
	{
		//to print n to 1 natural numbers
		//base case
		if(n==0)
		{
			return ;
		}
		System.out.print(n + " ");
		rec(n-1);//recursive case
		//static memory stires the data
	}
	// print 1 to n natural numbers
	//rec(n-1);
	//System.out.print(n + " ");
	public static void main(String[] args)
	{
		rec(5);
	}
}
