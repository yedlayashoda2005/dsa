package twoPointers;

public class sumOfTarget {
	public static void main(String[] args) {
	int a[] = {1,2,3,4,5,6};
	int target= 8;
	//two pointers
	int left = 0;
	int right = a.length-1; //inside while loop there is no for loops
	while(left<right)
	{
		int sum=a[left]+a[right];
		if(sum==target)
		{
			System.out.println(a[left] + " "+ a[right]);
			break;
		}
		else if(sum < target)
		{
			left++;
		}
		else
		{
			right--;
	}
	}
}
}
