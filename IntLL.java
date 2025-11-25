public class IntLL {
    private class ListNode{
        int data;
        ListNode link;
        public ListNode(int initData, ListNode initLink){
            this.data = initData;
            this.link = initLink;
        }
    }

    private ListNode head;
    private ListNode current;
    private ListNode previous;

    public void add(int initData){
        ListNode newNode = new ListNode(initData, null);
        if(this.head == null){
            this.head = current = previous = newNode;
            return;
        }
        ListNode currentLink = head;
        while(currentLink.link != null){
            currentLink = currentLink.link;
        }
        currentLink.link = newNode;
    }

    public void print(){
        ListNode currentNode = head;
        while(currentNode != null){
            System.out.println(currentNode.data);
            currentNode = currentNode.link;
        }
    }

    public int getCurrent(){
        if(current == null){
            return 0;
        }
        return current.data;
    }
    public void setCurrent(int initData){
        if(current == null){
            return;
        }
        current.data = initData;
    }

    public void gotoNext(){
        if(current == null)
            return;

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
    public void removeCurrent(){
        if(current != null && previous == null){
            head = head.link;
            current = head;
        }else if(current != null && previous != null){
            previous.link = current.link;
            current = current.link;
        }
    }

    public void test(){
        int ret = 1;
        ListNode temp = head;
        while(temp != null){
            ret *= temp.data;
            temp = temp.link;
        }
        System.out.println(ret);
    }
}
