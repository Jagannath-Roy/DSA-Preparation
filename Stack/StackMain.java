public class StackMain {
    public static void main(String[] args) throws StackException {
        
    
    CustomStack stack = new DynamicStack();
        stack.push(5);
        stack.push(15);
        stack.push(20);
        stack.push(30);
        stack.push(40);
        stack.push(40);
 stack.push(40);
 stack.push(40);
 stack.push(40);
 stack.push(40);
 stack.push(40);
 stack.push(45);
 stack.push(100);

 System.out.println(stack.peek());

    }
}
