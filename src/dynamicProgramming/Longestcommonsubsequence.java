package dynamicProgramming;

public class Longestcommonsubsequence {
	static int lcs(String a,String b,int i,int j)
	{
		if(i==a.length()||j==b.length())
		{
			return 0;
		}
		if(a.charAt(i)==b.charAt(j))
		{
			return 1+lcs(a,b,i+1,j+1);
		}
		else
		{
			return Math.max(lcs(a,b,i+1,j),lcs(a,b,i,j+1));
		}
	}
	public static void main(String[] args)
	{
		String a="bd";
		String b="abcd";
		int res=lcs(a,b,0,0);
		System.out.println("lcs length:"+res);
	}
}
