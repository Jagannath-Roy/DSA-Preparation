package linkedList.singlyLinkedList;

public class Main {
    public static void main(String args[]){

        LL list = new LL();
        list.insertFirst(10);
        list.insertLast(30);
        list.insertAtAnyPosition(20,1);
        list.displayList();
        list.deleteFirst();
        list.displayList();
        list.deleteLast();
        list.displayList();
        list.insertFirst(55);
        list.insertFirst(77);
        list.insertFirst(88);
        list.displayList();
        list.deleteAtAnyPosition(2);
        list.displayList();
        list.deleteAtAnyPosition(0);
        list.displayList();
        list.deleteAtAnyPosition(1);
        list.displayList();

        
    }

    
}
