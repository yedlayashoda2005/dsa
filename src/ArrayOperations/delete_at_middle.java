package ArrayOperations;

public class delete_at_middle {
	public static void main(String[] args)
	{
		int a[] = {10,20,30,40,50};
        int b[] = new int[a.length-1];
        int pos=2;
        for(int i=0;i<pos;i++)
        {
        	b[i]= a[i];
        }
        for(int i=pos;i<b.length;i++)
        {
        	b[i] = a[i+1];
        }
        for(int i=0;i<b.length;i++)
        {
        	System.out.print(b[i] + " ");
        }
       
	}

}
