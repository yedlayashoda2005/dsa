package ArrayOperations;

public class duplicate_array {

	public static void main(String[] args) {
		int a[]= {1,2,2,4,5,6};
		int temp[]=new int[a.length];
		int count=0;
		for(int i=0;i<a.length;i++)
		{ 
			int j;
			for( j=0;j<count;j++)
		
		{
			if(a[i]==temp[j])
			{
				break;
			}
		}
		if(j == count)
		{
			temp[count]=a[i];
			count++;
		}
		}
		for(int i=0;i<count;i++)
		{
			System.out.print(temp[i] + " ");
		}
	}
	}

