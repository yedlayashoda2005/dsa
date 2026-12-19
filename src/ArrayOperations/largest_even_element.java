package ArrayOperations;

public class largest_even_element {

	public static void main(String[] args) {
		int a[]= {10,20,30,40,50};
		int max= a[0];
		for(int i=0;i<a.length;i++)
		{
			if(a[i]>max && a[i]%2==0)
			{
				max=a[i];
			}
		}
		System.out.println("larget even element:" + max);

	}

}
