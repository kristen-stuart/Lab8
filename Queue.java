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
        Node<E> node = new Node<E>(element, null);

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
        E result;
        if(head == null){
            result = null;
        } else {
            result = head.value;
        }
        return result;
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
        E retVal;

        if(head == null){
            retVal = null;
        } else {
            retVal = head.value;

            if(head.next == null){
                tail = null;
            } else {
                head.next.previous = null;
            }
            
            head = head.next;
        }

        return retVal;
    }
    
    public String toString(){
        StringBuffer s = new StringBuffer();
        if(head == null){
            s.append("");
        } else {
            Node<E> finger = head;
            
            while(finger.next != null){
                s.append(finger.value);
                s.append(" ");
                finger = finger.next;
            }
            s.append(finger.value);
        }
        
        return s.toString();
    }
}
