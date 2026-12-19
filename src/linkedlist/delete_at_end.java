
package linkedlist;
import java.util.*;
public class delete_at_end {
	
		static class Node{
			int data;
			Node next;
		
		Node(int data)
		{
			this.data=data;
			this.next=null;
		}
	}
	public static void main(String[] args)
	{
	Scanner sc= new Scanner(System.in);
	int n=sc.nextInt();
	Node head= null;
	Node tail=null;
	for(int i=0;i<n;i++)
	{
		int value=sc.nextInt();
		Node newNode = new Node(value);
		if(head==null)
		{
			head=newNode;
			tail=newNode;
		}
		else
		{
			tail.next=newNode;
			tail=newNode;
		}
	}
	if(head==null)
	{
		System.out.println("list is empty");
	}
	else if(head.next==null)
	{
		head=null;
	}
	else
	{
		Node temp= head;
		Node prev=null;
		while(temp.next!=null)
		{
			prev=temp;
			temp=temp.next;
		}
		prev.next=null;
	}
	Node temp=head;
	while(temp!=null)
	{
		System.out.print(temp.data + " ");
		 temp=temp.next;
	}
	sc.close();
	}
	}



