package ArrayOperations;

public class Frequency_of_elements {
	public static void main(String[] args)
	{
		//1,2,3,1,2,3,4
		int a[]= {1,2,1,2,3,4,5};
		int count=0;
		for(int i=0;i<a.length;i++)
		{
			count=1;
			if(a[i]!=0)
			{
			for(int j=i+1;j<a.length;j++)
			{
				if(a[i]==a[j])
				{
					count++;
					a[j]=0;
				}
			}
			System.out.println(a[i] + " " +count);
		}
		}
		
		
		}
	}



