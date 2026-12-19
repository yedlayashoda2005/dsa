package dynamicProgramming;

import java.util.Arrays;
import java.util.Scanner;

public class longestinsertingsubstring {
	public static void main(String[] args)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter array size:");
		int n=sc.nextInt();
		int arr[] =new int[n];
		System.out.println("enter the array elements");
		for(int i=0;i<n;i++)
		{
			arr[i]=sc.nextInt();
		}
		int dp[][]=new int[n][n+1];
		for(int i=0;i<n;i++)
		{
			Arrays.fill(dp[i],-1);
		}
		System.out.println("lis length:"+ lis(arr,0,-1,dp));
		sc.close();
	}
	static int lis(int arr[],int i,int prev, int dp[][])
	{
		if(i==arr.length)
		{
			return 0;
		}
		if(dp[i][prev+1]!=-1)
		{
			return dp[i][prev+1];
		}
		int notTake =lis(arr,i+1,prev,dp);
		int take=0;
		if(prev==-1||arr[i]>arr[prev])
		{
			take=1+lis(arr,i+1,i,dp);
		}
		dp[i][prev+1]=Math.max(take, notTake);
		return dp[i][prev+1];
	}
}
