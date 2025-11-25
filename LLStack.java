// Landen Smith
public class LLStack<T> implements StackI<T>{
    private class ListNode {
        T data;
        ListNode link;

        public ListNode(T initData, ListNode initLink){
            this.data = initData;
            this.link = initLink;
        }
    }

    private ListNode head;

    public LLStack(){
        head = null;
    }

    public void push(T initData){
        ListNode nn = new ListNode(initData, head);
        head = nn;
    }

    public T pop(){
        if(head == null){
            return null;
        }
        T ret = head.data;
        head = head.link;
        return ret;
    }

    public T peek(){
        if(head == null){
            return null;
        }
        return head.data;
    }

    public void print(){
        for(ListNode temp = head; temp != null; temp = temp.link){
            System.out.println(temp.data);
        }
    }
}
