package queue;

import java.util.Scanner;

public class Circular_Queue {
	int a[];
	int front,rear,size;
	 Circular_Queue(int size)
	{
		this.size=size;
		a = new int[size];
		front=-1;
		rear=-1;
	}
	void enqueue(int x)
	{
		if((rear+1)%size==front)
		{
			System.out.println("queue is full");
			return;
		}
		if(front==-1)
		{
			front=0;
		}
		rear= (rear+1)%size;
		a[rear]=x;
	}
	void dequeue()
	{
		if(front==-1)
		{
			System.out.println("queue is empty");
			return;
		}
		System.out.println("removed:"+ a[front]);
		if(front==rear)
		{
			front=rear=-1;
			
		}
		else
		{
			front=(front+1)%size;
		}
	}
	void display()
	{
		if(front==-1)
		{
			System.out.println("queue is empty");
			return;
		}
		int i=front;
		while(true)
		{
			System.out.println(a[i] + " ");
			if(i==rear) {
				break;
			}
			i=(i+1)%size;
		}
	}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int size=sc.nextInt();
		Circular_Queue q =new Circular_Queue(size);
		int n=sc.nextInt();
		for(int i=0;i<n;i++)
		{
			q.enqueue(sc.nextInt());
		}
		q.display();
		q.dequeue();
		q.display();
		sc.close();
	}
		
	}


