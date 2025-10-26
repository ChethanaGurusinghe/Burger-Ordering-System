class Controller {
    private static int orderCounter = 6;
    private static int customerCounter = 9;
    public static final double BURGER_PRICE = 500.0;

    private final LinkedList<Customer> customers = new LinkedList<>();
    private final LinkedList<Order> orders = new LinkedList<>();

    public Controller() {
        loadDefaultCustomers();
        loadSampleOrders();
    }

    private void loadDefaultCustomers() {
        customers.add(new Customer("C001", "Saman Kumara", 7500));
        customers.add(new Customer("C005", "Sugath Pathirana", 2500));
        customers.add(new Customer("C008", "Nimal Pushpakumara", 4235));
        customers.add(new Customer("C003", "Vijaya Bandara", 4520));
        customers.add(new Customer("C004", "Sirimal Weerathilaka", 6653));
        customers.add(new Customer("C002", "Kelum Sriwardana", 5680));
        customers.add(new Customer("C006", "Sheshan Dilanka Kuree", 1520));
        customers.add(new Customer("C009", "Jayasiri Jothpila", 1000));
        customers.add(new Customer("C007", "Wimala Siri Kumarage", 7800));
    }

    private void loadSampleOrders() {
        orders.add(new Order("O001", "C001", "Saman Kumara", 5, 2500, "delivered"));
        orders.add(new Order("O002", "C002", "Kelum Sriwardana", 3, 1500, "preparing"));
        orders.add(new Order("O003", "C001", "Saman Kumara", 7, 3500, "cancelled"));
        orders.add(new Order("O004", "C004", "Sirimal Weerathilaka", 4, 2000, "delivered"));
        orders.add(new Order("O005", "C003", "Vijaya Bandara", 2, 1000, "preparing"));
        orders.add(new Order("O006", "C005", "Sugath Pathirana", 6, 3000, "cancelled"));
    }

    public Node<Customer> getCustomerHead() {
        return customers.getHead();
    }

    public LinkedList<Customer> getCustomersSortedByTotal() {
        java.util.List<Customer> list = new java.util.ArrayList<>();
        Node<Customer> current = customers.getHead();
        while (current != null) {
            list.add(current.data);
            current = current.next;
        }
        list.sort((a, b) -> Double.compare(b.totalSpent, a.totalSpent));
        LinkedList<Customer> sorted = new LinkedList<>();
        for (Customer c : list) {
            sorted.add(c);
        }
        return sorted;
    }
}