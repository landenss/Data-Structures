// Landen Smith
public class LinkedList <T>{
    private class ListNode{
        T data;
        ListNode link;

        public ListNode(T initData, ListNode initLink){
            this.data = initData;
            this.link = initLink;
        }
    }

    private ListNode head;
    private ListNode current;
    private ListNode previous;
    private int size;

    public LinkedList(){
        head = current = previous = null;
    }

    public void append(T initData){
        ListNode newNode = new ListNode(initData, null);
        if(head == null){
            head = current = newNode;
            size = 1;
            return;
        }

        ListNode temp = head;
        while(temp.link != null){
            temp = temp.link;
        }
        temp.link = newNode;
        size++;
    }

    public void print(){
        for(ListNode temp = head; temp != null; temp = temp.link){
            System.out.println(temp.data);
        }
    }

    public void add(T initData){
        if(current == null){
            return;
        }

        ListNode newNode = new ListNode(initData, current.link);
        current.link = newNode;
        size++;
    }

    public T getCurrent(){
        if(current == null){
            return null;
        }
        return current.data;
    }

    public void setCurrent(T initData){
        if(initData == null || current == null){
            return;
        }
        current.data = initData;
    }

    public void next(){
        if(current == null){
            return;
        }

        previous = current;
        current = current.link;
    }

    public void reset(){
        current = head;
        previous = null;
    }

    public boolean hasMore(){
        return current != null;
    }

    public void remove(){
        if(current == head){
            head = head.link;
            current = head;
        }else{
            previous.link = current.link;
            current = current.link;
        }
        size--;
    }

    public T getAtIndex(int index){
        if(index < 0 || index >= this.size){
            return null;
        }

        ListNode temp = head;
        for(int i = 0; i < index; i++){
            temp = temp.link;
        }
        return temp.data;
    }

    public void setAtIndex(int index, T initData){
        if(index < 0 || index > this.size || initData == null){
            return;
        }

        ListNode temp = head;
        for(int i = 0; i < index; i ++){
            temp = temp.link;
        }
        temp.data = initData;
    }

    public int getSize(){
        return size;
    }
}