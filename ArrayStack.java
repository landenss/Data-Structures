// Landen Smith
public class ArrayStack <T> implements StackI<T> {
    private T[] stack;
    private int head; // first null reference. real head is head-1
    private static final int DEF_SIZE = 100;

    public ArrayStack(){
        init(DEF_SIZE);
    }

    public ArrayStack(int size){
        init(size);
    }

    public void init(int size){
        head = 0;
        if(size >= 1){
            // @SuppressWarnings
            stack = (T[])(new Object[size]);
        }else{
            stack = (T[])(new Object[DEF_SIZE]);
        }
    }

    public void push(T initData){
        if(head >= stack.length){
            return;
        }
        stack[head] = initData;
        head++;
    }

    public T pop(){
        if(head <= 0){
            return null;
        }
        T ret = stack[head-1]; 
        head--; // works like a hard drive. when an element is removed the data is still there but it is "marked" as empty
        return ret;
    }

    public T peek(){
        if(head <= 0){
            return null;
        }
        return stack[head-1];
    }

    public void print(){
        for(int i = head-1; i >= 0; i--){
            System.out.println(stack[i]);
        }
    }
}
