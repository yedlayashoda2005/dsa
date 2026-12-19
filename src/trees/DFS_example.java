package trees;

import java.util.*;

class Node
{
	int data;
	Node left,right;
	Node(int data)
	{
		this.data=data;
	}
}
public class DFS_example {

	static void levelOrder(Node root)
	{
		if(root==null)
		{
			return;
		}
		Queue<Node> q=new LinkedList<>();
		q.add(root);
		while(!q.isEmpty())
		{
			Node current =q.remove();
			System.out.println(current.data + " ");

			if(current.left!=null)
			{
				q.add(current.left);
			}
			if(current.right!=null)
			{
				q.add(current.right);
			}
			}
	}
	public static void main(String[] args)
	{
		Node root=new Node(1);
		root.left=new Node(2);
		root.right=new Node(3);
		root.left.left=new Node(4);
		root.left.right=new Node(5);
		
		System.out.println( "levelorder ");
		levelOrder(root);
	}
	}

