public class MaxPQ {

  int [] heap;
  int n;

public MaxPQ( int capacity){
 heap= new int[capacity+1];
 n=0;
}

public boolean isEmpty(){
    return n==0;
}

public int size(){
  
    return n;

}

public void resize(int capacity){
  int temp[]=new int[capacity];
  for( int i=1 ;i<=n;i++){
    temp[i]=heap[i];

  }
  heap =temp ;
}

public void insert (int data){
    if(n==heap.length){
        resize(heap.length*2);
    }
    n++;
    heap[n]=data;
    swim(n);
}

private void swim(int k) {
while(k>1 && heap[k] > heap[k/2]){
    int temp = heap[k];
    heap[k]= heap[k/2];
    heap[k/2] = temp ;
    k=k/2;
}
}
public void printHeap(){

    for(int i=1;i<=n;i++){
        System.out.print(heap[i]+"->");
    }
    System.out.println("");
}


public int deletemax(){
  int max= heap[1];
  swap(1,n);
  n--;
  sink(1);
  heap[n+1]=0;
   if (n>0 && n==(heap.length-1)/4){
    resize(heap.length/2);
   }
    return max;

}
public void swap( int a, int b){
    int temp =heap[a];
    heap[a]=heap[b];
    heap[b]= temp;
}

public void sink( int k){
while(2*k<=n){
    int j = 2*k;
    if(j<n && heap[j]<heap[j+1]){
        j++;
    
    }
    swap(k,j);
    k=j;
}
}
public static void main(String[] args) {
    MaxPQ mx=new MaxPQ(10);
   
    mx.insert(1);
    mx.insert(4);
    mx.insert(8);
    mx.insert(3);
   System.out.println(mx.deletemax());
    mx.printHeap();
 System.out.println(mx.isEmpty());

    System.out.println(mx.size());
}
    
}