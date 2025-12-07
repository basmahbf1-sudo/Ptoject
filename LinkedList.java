

package dataproject;

public class LinkedList {
    private Node headNode;
    private int count;
    
    public LinkedList() {
        headNode = null;
        count = 0;
    }
    
    public void insertLast(Order orderObj) {
        Node newNode = new Node(orderObj);
        if (headNode == null) 
        {
            headNode = newNode;
        } 
        else 
        {
            Node current = headNode;
            
            while (current.getNext() != null) 
            {
                current = current.getNext();
            }
            current.setNext(newNode);
        }
        count++;
    }
    
    public Order deleteFirst() 
    {
        if (headNode == null) 
            return null;
            
        Order order = headNode.getOrder();
        headNode = headNode.getNext();
        count--;
        return order;
    }
    
    public boolean deleteById(String orderId) 
    {
        if (headNode == null) 
            return false;
        
        if (headNode.getOrder().getOrderId() == orderId) {
            headNode = headNode.getNext();
            count--;
            return true;
        }
        
        Node current = headNode;
        while (current.getNext() != null) 
        {
            if (current.getNext().getOrder().getOrderId() == orderId) 
            {
                current.setNext(current.getNext().getNext());
                count--;
                return true;
            }
            current = current.getNext();
        }
        return false;
    }

    public Order searchById(String orderId) 
    {

        if (headNode == null) 
            return null;
        
        Order order = headNode.getOrder();
        if (order.getOrderId() == orderId) 
            return order;

        Node current = headNode;
        while (current.getNext() != null) 
        {
            order = current.getNext().getOrder();
            
            if (order.getOrderId() == orderId) 
                return order;

            current = current.getNext();
        }
        return null;
    }
    
    public void display(){
        Node current = headNode;
        while (current != null) 
        {
            Order order = current.getOrder();
           order.displayOrder();
            current = current.getNext();
        }
    }

    public int count() { 
        return count; 
    }

    public boolean isEmpty() 
    { 
        return count == 0; 
    }

  
}