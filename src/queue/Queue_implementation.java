package queue;

public class Queue_implementation {
	int a[] = new int[5];
	int r=-1;
	int f=0;
	void enqueue(int value)
	{
		if(r==a.length-1)
		{
			System.out.println("Queue overfollow");
			return;
		}
		r++;
		a[r]=value;
	}
	int dequeue()
	{
		if(f>r)
		{
			System.out.println("queue underflow");
			return -1;
		}
		int data=a[f];
		f++;
		return data;
	}
	void display() {
		if(f>r)
		{
			System.out.println("Queue is empty");
			return;
			
		}
		for(int i=f;i<=r;i++)
		{
			System.out.println(a[i]);
		}
	}
	
	public static void main(String[] args) {
		Queue_implementation  qq= new Queue_implementation();
		qq.enqueue(10);
		qq.enqueue(20);
		qq.enqueue(30);
		qq.dequeue();
		qq.display();

	}

}
