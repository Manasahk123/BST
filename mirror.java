import java.util.*;
public class mirror {

    static  class Node{
          int data;
          Node left;
          Node right;

         Node(int data){
            this.data=data;
           
          }
    }

    public static Node createMirror(Node root){
        if(root==null){
            return null;
        }

       Node leftmirror= createMirror(root.left);
      Node rightmirror=createMirror(root.right);

      root.left=rightmirror;
      root.right=leftmirror;

      return root;
    }
    public static void preorder(Node root){
        if(root==null){
            return;
        }
        System.out.print(root.data+" ");
        preorder(root.left);
        preorder(root.right);
    }

    public static Node createBST(int arr[],int si,int ei){
        if(si>ei){
            return null;
        }

        int mid=(si+ei)/2;
        Node root=new Node(arr[mid]);
        root.left=createBST(arr,si,mid-1);
        root.right=createBST(arr,mid+1,ei);
        return root;
        
    }
        public static void main(String[] args) {
            // Node root=new Node(1);
            // root.left=new Node(2);
            // root.right=new Node(3);
            // root.left.left=new Node(4);
            // root.left.right=new Node(5);
            //  root.right.left=new Node(5);
            //   root.right.right=new Node(5);

    //    root=createMirror(root);
    //    preorder(root);

    int arr[]={3,4,6,8,10,11,12};
   Node root= createBST(arr,0,arr.length-1);
   preorder(root);
    }
}



