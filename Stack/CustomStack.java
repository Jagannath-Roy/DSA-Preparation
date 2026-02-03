public class CustomStack {

    protected int[] data;
    private static final int defaultSize = 10;

    int ptr = -1;

    public CustomStack(){
        this(defaultSize);
    }
    public CustomStack(int size){
        this.data = new int[size];
    }

    public void push(int item){
        if(isFull()){
            System.out.println("Stack is Full!!");
            
        }
        data[++ptr] = item;
           

    }
     public boolean isFull(){
        if(ptr == data.length -1){
            return true;
        }
        else{
            return false;
        }
     }

     public int pop() throws StackException{
        if(isEmpty()){
            throw new StackException("Cannot pop from an Empty Stack");
            
        }

        return data[ptr--];
     }

     public boolean isEmpty(){
        if(ptr == -1){
            return true;
        }
        else{
            return false;
        }
     }

     public int peek() throws StackException{
        if(isEmpty()){
            throw new StackException("Cannot peek from an empty Stack");
        }
        
        return data[ptr];
     }
    
}
