package dynamicProgramming;

public class Robory_house {
	//adjacent houses are safe when the thief are attacked to the house
	public static void main(String[] args)
	{
		int a[]= {1,3,5,7,9};
		int n=a.length;
		int dp[] =new int[n];
		dp[0]=a[0];
		dp[1]=a[1];
		dp[1]=Math.max(dp[0],dp[1]);//1,3,6,10
		for(int i=2;i<n;i++)
		{
			dp[i]=Math.max(dp[i-1], (a[i]+ dp[i-2]));//dp[2]=m(3,6) dp[3]=(6,7+3)
		}
		System.out.println(dp[n-1]);
	}

}
