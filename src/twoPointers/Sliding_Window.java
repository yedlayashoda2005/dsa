package twoPointers;

public class Sliding_Window {
	public static void main(String[] args) {
	int a[]= {1,2,3,4,5};
	int sum=0;
	int k=3;
	for(int i=0;i<k;i++)
	{
	sum+=a[i];
	}
	int max =sum;
	for(int i=k;i<a.length;i++)
	{
		sum=sum+a[i]-a[i-k];
		max=Math.max(sum,max);
	}
	System.out.print(max);
}
}
