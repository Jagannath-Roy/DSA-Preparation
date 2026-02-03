package linkedList.singlyLinkedList;
public class LL {
   
    private Node head;
    private Node tail;
    private int size;

    public LL(){
        this.size = 0;
    }

  
public void insertFirst(int val){

    Node node = new Node(val);
     node.next = head;   // This takes care of for both the cases i.e when Elements are   already there or no element is present
     head = node;

     if(tail == null){
        tail = head;
     }
     size +=1;

}

public void insertLast(int val){
  Node node = new Node(val);
if (tail == null){
    insertFirst(val);
    return;
}
  tail.next = node;
  tail = node;
  size++;

}

public void insertAtAnyPosition(int val, int index){

    Node node = new Node(val);

    if(index == 0){
        insertFirst(val);
        return;
    }
    if(index == size){
        insertLast(val);
        return;
    }
    Node temp = head;
     for(int i = 1; i<index;i++){
        temp = temp.next;
     }

     node.next = temp.next;
     temp.next = node;
     size++;



}

public void  displayList(){
 
    Node temp = head;
    while(temp!=null){
        System.out.print(temp.value+"->");
        temp = temp.next;

    }
    System.out.print("END");
    System.out.println();    


}

public void deleteFirst(){
     
    head = head.next;
    size--;

}

public void deleteLast(){     // No use of Tail Pointer.Only using Head
   Node temp1 = head;
   Node temp2 = temp1.next;

   while(temp2.next != null){
    temp1 = temp1.next;
    temp2 = temp2.next;
   }

   temp1.next = null;
   size--;



}

public void deleteAtAnyPosition(int index){
    int i = 0;
    Node temp = head;
    //Node temp2 = head.next;
    if(index == size-1){
        deleteLast();
    }
    else if (index ==  0){
        deleteFirst();
    } 
    else{
    while(i<index-1){
        temp = temp.next;
        i++;

    }
    temp.next = temp.next.next;
    }
    size--;
    



}
    













private class Node{

   private int value;
    private Node next;

    public Node(int value){
        this.value = value;
        }

    public Node(int value, Node next){
        this.value = value;
        this.next = next;
    }
}
}
 
