/**
 * Implements a generic queue.
 * 
 * @author Kristen Stuart
 * @version Fall 2026
 */
public class Queue<E> implements QueueInterface<E>
{
    private class Node<E>
    {
        private E value;
        private Node<E> next;
        private Node<E> previous;

        public Node(E value, Node<E> next)
        {
            this.value = value;
            this.next = next;
            this.previous = null;
        }
    }

    private Node<E> head;
    private Node<E> tail;

    public Queue()
    {
        head = null;
        tail = null;
    }
    
    public void enqueue(E element){
        Node<E> node = new Node<E>(element, head);
        
        if(head == null){
            head = node;
            tail = node;
        } else {
            tail.next = node;
            node.previous = tail;
            tail = node;
        }
    }
    
    public E getFront(){
        return head.value;
    }
    
    public boolean isEmpty(){
        boolean empty = false;
        
        if(head == null){
            empty = true;
        }
        
        return empty;
    }
    
    public void clear(){
        head = null;
        tail = null;
    }
    
    public E dequeue(){
        E retVal = head.value;
        
        head.next.previous = null;
        head = head.next;
        
        return retVal;
    }
}
