public class CircularQueue {
    protected int[] data;
    private static final int defaultSize = 10;
    int front = 0; 
    int end = 0;
    int size = 0;


    public CircularQueue(){
     this(defaultSize);
    }
    public CircularQueue(int size){
      this.data = new int[size];
    }

     public void insert(int item){
      if(isFull()){
      System.out.println("Queue Full !!");
      return;
      
      }
      data[end++] = item;
      end = end % data.length;
      size++;    // Check of no of valid elements in the queue

    }
    public boolean isFull(){
         if(size == data.length){
            return true;
         }
         else{
            return false;
         }
    }

    public int delete() throws Exception{
        if(isEmpty()){
            throw new Exception("Queue Empty");

        }

        int removedItem =  data[front++];
        front = front % data.length;
        size--;
          return removedItem;        
    }

    public boolean isEmpty(){
         return size == 0;

    }

    public void display(){
        int i = front;

        do{
            System.out.print(data[i] + " <- ");
            i = i+1;
            i = i % data.length;
        }while(i!=end);
        System.out.println("End");
    }

    
}
