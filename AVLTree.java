// Landen Smith
class AVLTree<T extends Comparable<T>>{
    private class Node{
        T data;
        Node leftChild;
        Node rightChild;
        int height;

        public Node(T initData){
            data = initData;
            leftChild = rightChild = null;
        }
    }

    private Node root;

    public AVLTree(){
        root = null;
    }

    private void fixHeight(Node n){
        
        n.height = 1+Math.max(getHeight(n.leftChild), getHeight(n.rightChild));
    }

    private int getHeight(Node n){
        if(n == null){
            return -1;
        }
        return n.height;
    }

    private int getBalance(Node n){
        if(n == null){
            return 0;
        }
        return getHeight(n.rightChild) - getHeight(n.leftChild);
    }

    private Node rotateRight(Node y){
        Node x = y.leftChild;
        Node z = x.rightChild;
        x.rightChild = y;
        y.leftChild = z;
        fixHeight(y);
        fixHeight(x);
        return x;
    }

    private Node rotateLeft(Node y){
        Node x = y.rightChild;
        Node z = x.leftChild;
        x.leftChild = y;
        y.rightChild = z;
        fixHeight(y);
        fixHeight(x);
        return x;
    }

    private Node rebalance(Node n){
        fixHeight(n);
        int balance = getBalance(n);
        if(balance > 1){//R
            if(getHeight(n.rightChild.rightChild) > getHeight(n.rightChild.leftChild)){//RR
                n = rotateLeft(n);
            }else{//RL
                n.rightChild = rotateRight(n.rightChild);
                n = rotateLeft(n);
            }
        }else if(balance < -1){//L
            if(getHeight(n.leftChild.leftChild) > getHeight(n.leftChild.rightChild)){
                //LL
                n = rotateRight(n);
            }else{
                //LR
                n.leftChild = rotateLeft(n.leftChild);
                n = rotateLeft(n);
            }
        }
        return n;
    }

    public void add(T initData){
        if(root == null){
            root = new Node(initData);
        }else{
            root = add(root, initData);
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

        return rebalance(initNode);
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
        return rebalance(n);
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