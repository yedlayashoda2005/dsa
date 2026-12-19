package binarysearchtree;

import java.util.Scanner;

public class Maximumnode {

    static class Node {
        int data;
        Node left, right;

        Node(int data) {
            this.data = data;
        }
    }

    static Node root;
    static Scanner sc = new Scanner(System.in);

    static Node createTree() {

        int data = sc.nextInt();

        if (data == -1) {
            return null;
        }

        Node root = new Node(data);

        System.out.println("Enter left child of " + data);
        root.left = createTree();

        System.out.println("Enter right child of " + data);
        root.right = createTree();

        return root;
    }

    static int findMax(Node root) {

        if (root == null) {
            return Integer.MIN_VALUE;
        }

        int leftMax = findMax(root.left);
        int rightMax = findMax(root.right);

        return Math.max(root.data, Math.max(leftMax, rightMax));
    }

    public static void main(String[] args) {

        System.out.println("Enter node value (-1 for no node):");

        root = createTree();

        System.out.println("Maximum node value: " + findMax(root));
    }
}