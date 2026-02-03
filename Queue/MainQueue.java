public class MainQueue {
    public static void main(String[] args) throws Exception {
      CircularQueue queue = new DynamicQueue(5);
         
        queue.insert(10);
        queue.insert(20);
        queue.insert(30);
        queue.insert(40);
        queue.insert(50);
         
         
        
        queue.display();
        queue.delete();
        queue.delete();
        
        queue.display();

        queue.insert(60);
        queue.display();
        queue.insert(70);
        queue.insert(80);
         queue.insert(90);
          queue.insert(100);
           queue.insert(120);
        
        
        queue.display();
       
    }
    
}
