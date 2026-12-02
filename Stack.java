/**
 * Implements a generic stack.  
 * 
 * @author Kristen Stuart
 * @version Fall 2026
 */
public class Stack<E> implements StackInterface<E>
{
    private class Node<E>
    {
        private E value;
        private Node<E> next;

        public Node(E value, Node<E> next)
        {
            this.value = value;
            this.next = next;
        }
    }

    private Node<E> head;

    public Stack()
    {
        head = null;
    }

    //add the required methods here
    public void push(E element){
        head = new Node<E>(element, head);
    }
    
    public E pop(){
        E retVal;
        if(head == null){
            throw new NullPointerException("The stack is empty.");
        } else {
            retVal = head.value;
            head = null;
        }
        return retVal;
    }
    
    public E peek(){
        E retVal;
        if(head == null){
            throw new NullPointerException("The stack is empty.");
        } else {
            retVal = head.value;
        }
        return retVal;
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
    }
}
