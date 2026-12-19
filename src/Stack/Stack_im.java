package Stack;



public class Stack_im {
	int top=-1;
	int a[] =new int[10];
	void push(int data)
	{
		top++;
		a[top]=data;
	}
	int pop()
	{
		int value=a[top];
		top--;
		return value;
	}
	void display()
	{
		for(int i=0;i<=top;i++)
		{
			System.out.println(a[i] + " ");
		}
	}
	public static void main(String[] args)
	{
		Stack_im ss= new Stack_im();
		ss.push(10);
		ss.push(20);
		ss.push(30);
		ss.display();
		ss.pop();
		System.out.println("after pop");
		ss.display();
	}
		
	
		

}
