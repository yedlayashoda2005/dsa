package binarysearchtree;
public class BSTvalidity {
	static class Node
	{
		int data;
		Node left,right;
		Node(int data)
		{
			this.data=data;
		}
	}
static boolean isBST(Node root,long min,long max)
{
	if(root==null)
	{
		return true;
	}
	if(root.data<=min || root.data>=max)
	{
		return false;
	}
	return isBST(root.left,min,root.data)
			&& isBST(root.right,root.data,max);
}
public static void main(String[] args)
{
	Node root= new Node(10);
	root.left=new Node(2);
	root.right=new Node(3);
	root.left.left=new Node(4);
	root.left.right=new Node(5);
	root.right.left=new Node(6);
	root.right.right=new Node(7);
	if(isBST(root,Long.MIN_VALUE,Long.MAX_VALUE))
			{
		System.out.println("valid bst");
}
	else
		System.out.println(" not valid bst");
}
}
