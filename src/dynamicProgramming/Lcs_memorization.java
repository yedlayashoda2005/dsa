package dynamicProgramming;

import java.util.Arrays;

public class Lcs_memorization {
static int lcs(String s1,String s2,int i,int j,int [][]dp)
{
	if(i==0||j==0)
	{
		return 0;
	}
	if(dp[i][j]!=-1)
	{
		return dp[i][j];
	}
	if(s1.charAt(i-1)==s2.charAt(j-1))
	{
		dp[i][j]=1+lcs(s1,s2,i-1,j-1,dp);
	}
	else
	{
		dp[i][j]=Math.max(lcs(s1,s2,i-1,j,dp),lcs(s1,s2,i,j-1,dp));
	}
	return dp[i][j];
	
}
public static void main(String[] args)
{
	String s1="abcd";
	String s2="aed";
	int m=s1.length();
	int n=s2.length();
	int dp[][]=new int[m+1][n+1];
	for(int i=0;i<=m;i++)
	{
		Arrays.fill(dp[i],-1);
	}
	System.out.println(lcs(s1,s2,m,n,dp));
}
}
