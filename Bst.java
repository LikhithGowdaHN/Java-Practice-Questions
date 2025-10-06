class Node{
    int data;
    Node left,rigth;

    public Node(int item){
        data=item;
        left=null;
        rigth=null;
    }
}
class binaryTree{
    Node root;

    void insert(int data){
        root=insertRec(root,data);
    }

    Node insertRec(Node root,int data){
        if(root==null){
            root=new Node(data);
            return root;
        }

        if(data< root.data){
            root.left=insertRec(root.left, data);

        }else if(data> root.data){
            root.rigth=insertRec(root.right, data);
        }
        return root;
    }

    boolean search(int data){
        return searchRec(root, data);
    }

    boolean searchRec(Node root,int data){
        if(root == null){
            return false;
        }
        if(root.data == data){
            return true;
        }

        if(data>root.data){
            return searchRec(root.right,data)
        }

        return searchRec(.left, data);
    }

    void inorder(){
        inorderRec(root);
    }
    void inorderRec(Node root){
        if(root != null){
            inorderRec(root.left);
        }
    }
}

public class Bst {
    
}
