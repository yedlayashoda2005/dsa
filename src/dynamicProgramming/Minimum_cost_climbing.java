package dynamicProgramming;

public class Minimum_cost_climbing {
public static void main(String[] args)
{
	int a[]= {12,20,30};//cost
	int n=a.length;
	int dp[]=new int[a.length+1];
	dp[0]=a[0];
	dp[1]=a[1];
	for(int i=2;i<n;i++)
	{
		dp[i]=a[i]+Math.min(dp[i-1],dp[i-2]);
	}
	int x=Math.min(dp[n-1],dp[n-2]);
	System.out.println(x);
	
	
	
}
}
