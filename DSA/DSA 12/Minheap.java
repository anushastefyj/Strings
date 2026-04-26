class Min{
    int[] heap;
    int size;
    
    Min(int capacity){
        heap=new int[capacity];
        size=0;
    }   
    int parent(int i){
        return (i-1)/2;
    }
    int leftChild(int i){
        return 2*i+1;
    }
    int rightChild(int i){
        return 2*i+2;
    }
    void  insert(int element){
        heap[size]=element;
        int current=size;
        while(current>0 && heap[current]<heap[parent(current)]){
            int temp=heap[current];
            heap[current]=heap[parent(current)];
            heap[parent(current)]=temp;
            current=parent(current);
        }
        size++;
    }
    void minHeapify(int i){
        int left=leftChild(i);
        int right=rightChild(i);
        int smallest=i;
        if(left<size && heap[left]<heap[smallest]){
            smallest=left;
        }
        if(right<size && heap[right]<heap[smallest]){
            smallest=right;
        }
        if(smallest!=i){
            int temp=heap[i];
            heap[i]=heap[smallest];
            heap[smallest]=temp;
            minHeapify(smallest);
        }
        int extractmin(){
            if(size==0){
                System.out.println("heap is empty");
                return -1;
            }
            int popped=heap[0];
            heap[0]=heap[--size];
            minHeapify(0);
            return popped;
        }
        ,,
        }
    }



    
    public class Minheap {
        public static void main(String[] args) {

    
}
