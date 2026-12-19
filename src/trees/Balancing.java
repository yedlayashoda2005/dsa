package trees;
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
	public class Balancing {
		static int Balancing(Node root)
		{
			if(root==null)
			{
				return 0;
			}
			
			int left=Balancing(root.left);
			if(left==-1)
			return -1;
			int right=Balancing(root.right);
			if(right==-1)
			return -1;
			if(Math.abs(left-right)>1)
			return -1;
			return 1+Math.max(left, right);
		}
		public static void main(String[] args)
		{
			Node root=new Node(1);
			root.left=new Node(2);
			root.right=new Node(3);
			root.left.left=new Node(4);
			root.left.right=new Node(5);
			if(Balancing(root)!=-1)
			{
				System.out.println("balanced");
				
			}
			else
			{
				System.out.println(" not balanced");
			}
		}
	}
//print left node
	//print right nodes
	//minimum depth
	//left view,right,top,down view











