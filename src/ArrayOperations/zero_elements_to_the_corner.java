package ArrayOperations;

public class zero_elements_to_the_corner {
	public static void main(String[] args)
	{// 1,2,0,4,5,0
		int a[] = {1,2,0,3,4,0,50,7};
		int index=0;
		for(int i=0;i<a.length;i++)
		{
			if(a[i]!=0)
			{
				a[index]=a[i];
				index++;
			}
			
		}
		for(int i=index;i<a.length;i++)
		{
			a[i]=0;
		}
		for(int i=0;i<a.length;i++)
		{
			System.out.print(a[i] + " " );
		}
		
		
	}

}
