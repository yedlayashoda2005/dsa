package ArrayOperations;

public class search {
	public static void main(String[] args)
	{
		int a[]= {1,2,3,4,5};
		int target=3;
		for(int i=0;i<a.length;i++) 
		{
			if(target==a[i])
			{
				System.out.println("target is found" + a[i]);
			}
			
		}
		
	}

}
