package ArrayOperations;

public class insert_element_atend {

	public static void main(String[] args) {
		int a[]= {10,20,30,40,50};
		int b[] = new int[a.length+1];
		for(int i=0;i<a.length;i++)
		{
			b[i]=a[i];
			
		}
		b[b.length-1]=60;
		for(int i=0;i<b.length;i++)
		{
			System.out.print(b[i] + " ");
		}
	}

}
