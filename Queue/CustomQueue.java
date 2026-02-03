public class CustomQueue{
    protected int[] data;
    private static final int defaultSize = 10;
      int end;
    public CustomQueue(){
     this(defaultSize);
    }
    public CustomQueue(int size){
      this.data = new int[size];
    }

    public void insert(int item){
      if(isFull()){
      System.out.println("Queue Full !!");
    
      
      }
      data[end++] = item;

    }

    public boolean isFull(){
         if(end == data.length){
            return true;
         }
         else{
            return false;
         }
    }

    public int delete() throws Exception{
        if(isEmpty()){
            throw new Exception("Queue Empty!!!");
        }
        int removedItem = data[0];
        
        for(int i = 1;i<end;i++){
            data[i-1]= data[i];
        }
        end--;

        return removedItem;
    }

    public boolean isEmpty(){
        return end == 0;
    }

    public int peek(){
        return data[0];
    }

    public void display(){
        for(int i = 0;i<end;i++){
            System.out.print(data[i] + "<-");
        }
        System.out.println("END");
    }






}