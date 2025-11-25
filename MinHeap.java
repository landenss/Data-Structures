// Landen Smith
public class MinHeap <T extends Comparable<T>>{
    private T[] heap;
    private int size; // first null index
    public static final int DEFAULT_SIZE = 128;
    
    public MinHeap(){
        initialize(DEFAULT_SIZE);
    }

    public MinHeap(int initSize){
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
        int currentIndex = size; // size hasn't been updated from the add function so this points to a leaf
        // while the parent is greater than the child
        while (currentIndex > 0 && heap[p(currentIndex)].compareTo(heap[currentIndex]) > 0){
            // swap parent with the child 
            T temp = heap[(currentIndex-1)/2];
            heap[(currentIndex-1)/2] = heap[currentIndex];
            heap[currentIndex] = temp;
            // change index
            currentIndex = (currentIndex-1)/2;
        }
    }

    // returns the parent index of the given index
    private int p(int index){
        return (index-1)/2;
    }

    private int leftIndex(int index){
        return (index*2)+1;
    }

    private int rightIndex(int index){
        return (index*2)+2;
    }

    public T remove(){
        if(size <= 0){
            return null;
        }
        T ret = heap[0];
        heap[0] = heap[size-1];
        heap[size-1] = null;
        size--;
        bubbleDown();
        return ret;
    }

    private void bubbleDown(){
        int currentIndex = 0;
        while(leftIndex(currentIndex) < size){
            int small = leftIndex(currentIndex);
            if(rightIndex(currentIndex) < size && heap[leftIndex(currentIndex)].compareTo(heap[rightIndex(currentIndex)]) > 0){
                small = rightIndex(currentIndex);
            }
            if(heap[currentIndex].compareTo(heap[small]) > 0){
                T temp = heap[currentIndex];
                heap[currentIndex] = heap[small];
                heap[small] = temp;
            }else{
                break;
            }
            currentIndex = small;
        }
    }
}
