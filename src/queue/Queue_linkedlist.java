package queue;

public class Queue_linkedlist {
	class Node
	{
		int data;
		Node next;
		Node(int data)
		{
			this.data=data;
			this.next=null;
		}
	}
	Node front=null;
	Node rear=null;
	void enqueue(int value)
	{
		Node
 =new Node(value);
		if(front ==null)
		{
			front=newNode;
			rear=newNode;
		}
		else
		{
			rear.next=newNode;
			rear=newNode;
		}
	}
	int dequeue()
	{
		if(front==null)
		{
			System.out.println("List is empty");
			return -1;
		}
		int data=front.data;
		front =front.next;
		if(front==null)
		{
			rear=null;
		}
		return data;
	}
		int peek()
		{
			if(front==null)
			{
				return -1;
			}
			return front.data;
		}
		void display()
		{
			Node temp=front;
			while(temp!=null)
			{
				System.out.println(temp.data);
				temp=temp.next;
				
			}	
	}
	public static void main(String[] args) {
		Queue_linkedlist q=new Queue_linkedlist();
		q.enqueue(10);
		q.enqueue(20);
		q.enqueue(30);
		q.display();
		q.dequeue();
		q.display();
	}

}
