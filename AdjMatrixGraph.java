// Landen Smith

import java.util.*;

public class AdjMatrixGraph{
    private double[][] adjMatrix;
    public static final int DEFAULT_VERTEX_COUNT = 10;
    private LinkedList<Integer> markedList;
    private Queue<Integer> vq;

    public AdjMatrixGraph(){
        init(DEFAULT_VERTEX_COUNT);
    }

    public AdjMatrixGraph(int size){
        init(size);
    }

    private void init(int size){
        if(size <= 0){
            adjMatrix = new double[DEFAULT_VERTEX_COUNT][DEFAULT_VERTEX_COUNT];
            return;
        }else{
            adjMatrix = new double[size][size];
        }
        markedList = new LinkedList<Integer>();
        vq = new LinkedList<Integer>();

        for(int i = 0; i < adjMatrix.length; i++){
            for(int j = 0; j < adjMatrix[i].length; j++){
                adjMatrix[i][j] = 0.0;
            }
        }
    }

    public void addEdge(int fromVert, int toVert, double weight){
        if(!isValid(fromVert) || !isValid(toVert)){
            return;
        }
        adjMatrix[fromVert][toVert] = weight;
    }

    private boolean isValid(int index){
        return  index >= 0 && index < adjMatrix.length;
    }

    public void print(){
        for(int i = 0; i < adjMatrix.length; i++){
            for(int j = 0; j < adjMatrix[i].length; j++){
                System.out.print(adjMatrix[i][j] + " ");
            }
            System.out.println("");
        }
    }

    public void printDFS(){
        markedList.clear();
        printDFS(0);
    }

    private void printDFS(int index){
        System.out.println(index);
        markedList.add(index);
        for(int i = 0; i < adjMatrix.length; i++){
            if(adjMatrix[index][i] != 0 && !markedList.contains(i)){
                printDFS(i);
            }
        }
    }

    public void printBFS(){
        markedList.clear();
        vq.clear();
        markedList.add(0);
        System.out.println(0);
        while(!vq.isEmpty()){
            int currentIndex = vq.remove();
            markedList.add(currentIndex);
            for(int i = 0; i < adjMatrix.length; i++){
                if(!markedList.contains(i) && !vq.contains(i) && adjMatrix[currentIndex][i] != 0.0){
                    System.out.println(i);
                    vq.add(i);
                }
            }
        }
    }
}