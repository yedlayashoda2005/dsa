package ArrayOperations;

public class Zero_One_Two_Dutch_Order {
	public static void main(String[] args)
	{
		int a[]= { 1,2,0,2,0,1,0,2};
		int left=0;
		int right=a.length-1;
		int mid=0;
		int temp;
		while(mid<=right) {
		if(a[mid]==0)
		{
			temp=a[left];
			a[left]=a[mid];
			a[mid]=temp;
			left++;
			mid++;
		}
		else if(a[mid]==1) {
			mid++;
		}
		else if(a[mid]==2)
		{
			temp=a[mid];
			a[mid]=a[right];
			a[right]=temp;
			right--;
		}
		
		
	}
		for(int i=0;i<a.length;i++)
		{
			System.out.print(a[i] + " ");
		}
	
	}
}
