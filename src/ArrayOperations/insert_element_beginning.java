package ArrayOperations;

public class insert_element_beginning {
	
	 public static void main(String[] args) {
		 int a[]= {122,43,87,96,80};
		 int b[] = new int[a.length+1];
		 b[0]=10;
		 for(int i=0;i<a.length;i++)
			{
			b[i+1] = a[i];
			}
		 for(int i=0;i<b.length;i++)
		 {
			 System.out.print(b[i] + " ");
		 }
		 

	 }
	
}
