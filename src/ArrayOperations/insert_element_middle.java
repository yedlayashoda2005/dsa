package ArrayOperations;

public class insert_element_middle {

	public static void main(String[] args) {
		int a[] = {10,20,30,40,50};
		int b[]= new int[a.length+1];
		int pos=2;
		for(int i=0;i<2;i++)
		{
			b[i]=a[i];
		}
		b[pos]=20;
		for(int i=pos;i<a.length;i++)
		{
			b[i+1]=a[i];
		}
		for(int i=0;i<b.length;i++) {
		System.out.print(b[i] + " ");
	}
	}
}
