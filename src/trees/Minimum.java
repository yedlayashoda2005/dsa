package trees;

class Node
{
	int data;
	Node left;
	Node right;
	Node(int data)
	{
		this.data=data;
	}
}
public class Minimum {
	static int Minimum(Node root)
	{
		if(root==null)
		{
			return 0;
		}
		if(root.left==null)
		{
			return 1+Minimum(root.right);
		}
		if(root.right==null)
		{
			return 1+Minimum(root.left);
		}
		return 1+Math.min(Minimum(root.left),Minimum(root.right));
	}
	public static void main(String[] args)
	{
		Node root=new Node(1);
		root.left=new Node(2);
		root.right=new Node(3);
		root.right.left=new Node(5);
			System.out.println(Minimum(root));
		}
	}

//print left node
//print right nodes
//minimum depth
//left view,right,top,down v
