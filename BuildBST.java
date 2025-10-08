import java.util.*;


public class BuildBST {

  static  class Node{
          int data;
          Node left;
          Node right;

         Node(int data){
            this.data=data;
           
          }
    }
    public static Node insert(Node root,int value){
       if(root==null){
         root=new Node(value);
         return root;
       }
       if(value<root.data){
       root.left=insert(root.left,value);
       }
        else{
        root.right=insert(root.right,value);
       }
       return root;
    }

    public static void inorder(Node root){
        if(root==null){
            return;
        }
        inorder(root.left);
        System.out.print(root.data+" ");
        inorder(root.right);
    }
    public static boolean search(Node root,int key){
        if(root==null){
            return false;
        }
        if(root.data==key){
            return true;
        }else if(key<root.data){
            return search(root.left,key);
        }
        else{
         return   search(root.right,key);
        }

    }
    public static Node delete(Node root,int val){
        if(root==null){
            return null;
        }
        if(val<root.data){
            root.left=delete(root.left,val);
        }
        else if(val>root.data){
           root.right=  delete(root.right,val);
        }else{
            //voila
            if(root.left==null&&root.right==null){
                return null;
            }
             if(root.left==null){
                return root.right;
            }
            else if(root.right==null){
                return root.left;
            }

        Node IS=findinordersuccessor(root.right);
               root.data=IS.data;
             root.right=  delete(root.right,IS.data);
        }
        return root;
        
    }
        public static Node findinordersuccessor(Node root){
           while(root.left!=null){
            root=root.left;
           }
           return root;
        }
    public static void printInRange(Node root,int k1,int k2){
        if(root==null){
            return;
        }
        if(root.data>=k1&&root.data<=k2){
            printInRange(root.left,k1,k2);
            System.out.print(root.data+" ");
            printInRange(root.right,k1,k2);
        }
        else if(root.data<k1){
            printInRange(root.left,k1,k2);
        }else{
            printInRange(root.left,k1,k2);
        }
    }
public static void printPath(ArrayList<Integer> path){
    for(int i=0;i<path.size();i++){
        System.out.print(path.get(i)+"->");
    }
    System.out.println("null");
}
    public static void printroot2leaf(Node root,ArrayList<Integer> path){
        if(root==null){
            return;
        }
        
        path.add(root.data);

        if(root.left==null&&root.right==null){
          printPath(path);
        }
        printroot2leaf(root.left,path);
        printroot2leaf(root.right,path);
        path.remove(path.size()-1);
        
    }
    public  static boolean isValid(Node root,Node min,Node max){
        if(root==null){
            return true;
        }
        if(min!=null&&root.data<=min.data){
            return false;
        }
        else if(max!=null&&root.data>=max.data){
            return false;
        }
        return isValid(root.left,min,root)&&isValid(root.right,root,max);
    }
    public static void main(String[] args) {
        int values[]={4,5,8,2};
        Node root=null;

        for(int i=0;i<values.length;i++){
         root = insert(root,values[i]);

        }
       
        inorder(root);
        System.out.println();

        if(search(root,7)){
            System.out.println("found");
        }else{
            System.out.println("not found");
        }
      root= delete(root,1);
     inorder(root);
     System.out.println();
     System.out.println();
       printInRange(root,5,12);
       System.out.println();
       System.out.println();
       printroot2leaf(root,new ArrayList<>());
       if(isValid(root,null,null)){
        System.out.println("valid");
       }else{
        System.out.println("invalid");
       }
       
    }
}



