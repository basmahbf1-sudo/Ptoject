
package dataproject;

public class Node {
    private Order order;
    private Node next;
    
    public Node(Order order) 
    {
        this.order = order;
        this.next = null;
    }
    
    public Order getOrder() {
        return order;
    }
    
    public void setOrder(Order order) {
        this.order = order;
    }
    
    public Node getNext() {
        return next;
    }
    
    public void setNext(Node next) {
        this.next = next;
    }
}