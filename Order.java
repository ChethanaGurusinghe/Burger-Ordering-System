class Order {
    String orderId;
    String customerId;
    String customerName;
    int qty;
    double total;
    String status;

    public Order(String orderId, String customerId, String customerName, int qty, double total, String status) {
        this.orderId = orderId;
        this.customerId = customerId;
        this.customerName = customerName;
        this.qty = qty;
        this.total = total;
        this.status = status;
    }
}