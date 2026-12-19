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
	public class Height {
		static int Height (Node root)
		{
			if(root==null)
			{
				return 0;
			}
			
			int lh=Height(root.left);
			int rh=Height(root.right);
			return 1+Math.max(lh, rh);
		}
		public static void main(String[] args)
		{
			Node root=new Node(1);
			root.left=new Node(2);
			root.right=new Node(3);
			root.left.left=new Node(4);
			root.left.right=new Node(5);
			
			System.out.println("height:" + Height(root));
		}
	}









