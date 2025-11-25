// Landen Smith
class LinkedBST<T extends Comparable<T>>{
    private class Node{
        T data;
        Node leftChild;
        Node rightChild;

        public Node(T initData){
            data = initData;
            leftChild = rightChild = null;
        }
    }

    private Node root;

    public LinkedBST(){
        root = null;
    }

    public void add(T initData){
        if(root == null){
            root = new Node(initData);
        }else{
            add(root, initData);
        }

    }

    private Node add(Node initNode, T initData){
        if(initNode == null){
            initNode = new Node(initData);
        }else if(initData.compareTo(initNode.data) < 0){
            initNode.leftChild = add(initNode.leftChild, initData);
        }else if(initData.compareTo(initNode.data) > 0){
            initNode.rightChild = add(initNode.rightChild, initData);
        }

        return initNode;
    }

    public void printPreorder(){
        printPreorder(root);
    }

    private void printPreorder(Node n){
        if(n == null){
            return;
        }

        System.out.println(n.data);
        printPreorder(n.leftChild);
        printPreorder(n.rightChild);
    }

    public void printInorder(){
        printInorder(root);
    }

    private void printInorder(Node n){
        if(n == null){
            return;
        }

        printInorder(n.leftChild);
        System.out.println(n.data);
        printInorder(n.rightChild);
    }

    public void printPostorder(){
        printPostorder(root);
    }

    private void printPostorder(Node n){
        if(n == null){
            return;
        }

        printPostorder(n.leftChild);
        printPostorder(n.rightChild);
        System.out.println(n.data);
    }

    public boolean search(T initData){
        return search(root, initData);
    }

    private boolean search(Node n, T initData){
        if(n == null){
            return false;
        }else if(initData.compareTo(n.data) < 0){
            return search(n.leftChild, initData);
        }else if(initData.compareTo(n.data) > 0){
            return search(n.rightChild, initData);
        }else{
            return true;
        }
    }

    public void remove(T initData){
        root = remove(root, initData);
    }

    private Node remove(Node n, T initData){
        if(n == null){
            return null;
        }else if(initData.compareTo(n.data) < 0){
            n.leftChild = remove(n.leftChild, initData);
        }else if(initData.compareTo(n.data) > 0){
            n.rightChild = remove(n.rightChild, initData);
        }else{
            if(n.rightChild == null){
                return n.leftChild;
            }else if(n.leftChild == null){
                return n.rightChild;
            }

            Node temp = findMinTree(n.rightChild);
            n.data = temp.data;
            n.rightChild = remove(n.rightChild, temp.data);
        }
        return n;
    }

    private Node findMinTree(Node n){
        if(n == null){
            return null;
        }else if(n.leftChild == null){
            return n;
        }else{
            return findMinTree(n.leftChild);
        }
    }
}