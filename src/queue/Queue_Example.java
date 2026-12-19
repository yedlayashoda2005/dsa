package queue;
import java.util.LinkedList;
import java.util.Queue;
public class Queue_Example {
	public static void main(String[] args)
	{
		Queue<Integer> queue=new LinkedList<>();
		queue.add(10);
		queue.add(20);
		queue.add(30);
	System.out.println("queue:"+ queue);
	System.out.println("front element:"+ queue.peek());
	System.out.println("remove:"+ queue.remove());
	System.out.println("queue after remove:"+ queue);
	//poll
	System.out.println("polled:"+ queue.poll());
	System.out.println("Queue after poll:"+ queue);
	System.out.println("size:"+ queue.size());
	System.out.println("queue:"+ queue);
	System.out.println("Is queue empty:" + queue.isEmpty());
	
	}
}
