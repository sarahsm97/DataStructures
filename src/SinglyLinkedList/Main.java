package SinglyLinkedList;

public class Main {
  public static void main(String[] args) {
    SinglyLinkedList<Integer> slist=new SinglyLinkedList<Integer>();
    slist.addLast(12);
    slist.addFirst(1);
    slist.addFirst(2);
    slist.addLast(6);
    slist.removeFirst();
    slist.removeLast();
    System.out.println(slist.getLast());
    slist.display();



  }
}
