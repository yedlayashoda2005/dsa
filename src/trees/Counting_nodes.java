package trees;
import java.util.*;
class Node
{
	int data;
	Node left;
	Node right;
	Node(int data)
	{
		this.data=data;
		this.left=null;
		this.right=null;
	}
}
public class Counting_nodes {
	static int Counting_nodes(Node root)
	{
		if(root==null)
		{
			return 0;
		}
		
		return 1+ Counting_nodes(root.left) +  Counting_nodes(root.right);
	}
	public static void main(String[] args)
	{
		Node root=new Node(1);
		root.left=new Node(2);
		root.right=new Node(3);
		root.left.left=new Node(4);
		root.left.right=new Node(5);
		
		System.out.println("total count node" +  Counting_nodes(root));
	}
}







