package ArrayOperations;

import java.util.Scanner;

public class array {
	public static void main(String[] args) {
	int arr[]= {1,2,3,4,5};
	int max=arr[0];
	for(int i=0;i<arr.length;i++) {
		if(arr[i]%2==0&&arr[i]>max) {
		max=arr[i];	
	}}
		System.out.println(max);
}
}
