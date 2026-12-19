package twoPointers;

public class RotationOfArray {
	public static void main(String[] args)
	{
		int a[]= {1,2,3,4};
		int n=a.length;
		int k=3;
		k=k%n;
		int temp[] = new int[n];
		for(int i=0;i<n;i++)
		{
			//left rotation
			temp[i] = a[(i+k)%n];
		}
		for(int i=0;i<temp.length;i++)
		{
			System.out.print(temp[i] + " ");
		}
	}

}
