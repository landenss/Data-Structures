// Landen Smith
public class MaxHeap <T extends Comparable<T>>{
    private T[] heap;
    private int size; // first null index
    public static final int DEFAULT_SIZE = 128;
    
    public MaxHeap(){
        initialize(DEFAULT_SIZE);
    }

    public MaxHeap(int initSize){
        initialize(initSize);
    }

    private void initialize(int size){
        if(size <= 1){
            heap = (T[])(new Comparable[DEFAULT_SIZE]);
        }else{
            heap = (T[])(new Comparable[size]);
        }
    }

    public void add(T initData){
        if(heap[heap.length-1] != null){
            return;
        }

        heap[size] = initData;
        bubbleUp();
        size++; // size is only updated when new ekements are added to represent first null element
    }

    // as long a child is greater than its parent then swap the elements to fix the heap
    private void bubbleUp(){
        int currentIndex = size;
        // while the parent is less than the child
        while (currentIndex > 0 && heap[(currentIndex-1)/2].compareTo(heap[currentIndex]) < 0){
            // swap parent with the child 
            T temp = heap[(currentIndex-1)/2];
            heap[(currentIndex-1)/2] = heap[currentIndex];
            heap[currentIndex] = temp;
            // change index
            currentIndex = (currentIndex-1)/2;
        }
    }

    public T remove(){
        if(size <= 0){
            return null;
        }

        T ret = heap[0]; // root of heap
        heap[0] = heap[size-1]; //leaf in tree
        heap[size-1] = null;
        size--; // when element is removed shift size back
        bubbleDown();
        return ret;
    }

    private void bubbleDown(){
        int currentIndex = 0; // start from root
        while((currentIndex*2)+1 < size){
            int bigIndex = currentIndex*2+1; // left child
            if(currentIndex*2+2 < size && heap[bigIndex].compareTo(heap[bigIndex+1]) < 0){ // compare left and right children
                bigIndex++;
            }

            if(heap[currentIndex].compareTo(heap[bigIndex]) < 0){
                //swap parent with child because it is less than the child
                T temp = heap[currentIndex];
                heap[currentIndex] = heap[bigIndex];
                heap[bigIndex] = temp;
                currentIndex = bigIndex; // move to the swapped element
            }
        }
    }
}