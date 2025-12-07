
package dataproject;


public class Order {
    private String orderId;
    private String customerName;
    private String status;
    private OrderItem[] orderItems; //order details
    private int itemCount;

   

    public Order(String orderId, String customerName) {
        this.orderId = orderId;
        this.customerName = customerName;
        this.orderItems = new OrderItem[100];
        this.itemCount = 0;
        this.status = "pending";
    }

    public void addItem(String productId, int quantity) 
    {
        // Check if item already in order
        for (int i = 0; i < itemCount; i++) {
            if (orderItems[i].getItemId().equals(productId)) {
                
                int newQuantity = orderItems[i].getQuantity() + quantity;
                orderItems[i].setQuantity(newQuantity);
                return;
            }
        }

        // Add new item if not found
        if (itemCount < 100) {
            orderItems[itemCount++] = new OrderItem(productId, quantity);
        }
    }

    public OrderItem[] getOrderItems() {
        return orderItems;
    }

    public String getOrderId() { 
        return orderId; 
    }
    public String getCustomerName() { 
        return customerName; 
    }
    public String getStatus() { 
        return status; 
    }
  
    public void setStatus(String status) { 
        this.status = status; 
    }
    
    public int getItemCount() { 
        return itemCount; 
    }

    public void displayOrder() {
        System.out.println("--------------------------------");
        System.out.println("Order ID: " + orderId);
        System.out.println("Customer Name: " + customerName);
        System.out.println("Status: " + status);
        System.out.println("Items:");
        for (int i = 0; i < itemCount; i++) {
            System.out.println("\t- Item ID: " + orderItems[i].getItemId() + 
            ", Quantity: " + orderItems[i].getQuantity());
        }
        System.out.println("--------------------------------");

    }

    
}
