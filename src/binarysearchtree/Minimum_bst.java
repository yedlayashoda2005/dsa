package binarysearchtree;

import java.util.*;

class Node  {
	    int data;
	    Node left, right;

	    Node(int data) {
	        this.data = data;
	        left = right = null;
	    }
	}

	public class Minimum_bst{

	    static Node insert(Node root, int data) {
	        if (root == null) {
	            return new Node(data);
	        }

	        if (data < root.data) {
	            root.left = insert(root.left, data);
	        } else if (data > root.data) {
	            root.right = insert(root.right, data);
	        }

	        return root;
	    }

	    static int findMin(Node root) {
	        if (root == null) {
	            throw new IllegalArgumentException("Tree is empty");
	        }

	        while (root.left != null) {
	            root = root.left;
	        }

	        return root.data;
	    }

	    public static void main(String[] args) {

	        Node root = null;

	        root = insert(root, 50);
	        root = insert(root, 30);
	        root = insert(root, 70);
	        root = insert(root, 20);
	        root = insert(root, 40);
	        root = insert(root, 60);
	        root = insert(root, 80);

	        System.out.println("Minimum value: " + findMin(root));
	    }
	}