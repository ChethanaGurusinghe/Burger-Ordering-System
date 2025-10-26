import javax.swing.*;
import javax.swing.table.DefaultTableModel;

class BestCustomerPage extends JFrame {
    public BestCustomerPage(Controller controller) {
        setTitle("Best Customers");
        setSize(500, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        String[] columnNames = {"Customer ID", "Name", "Total Spent"};
        DefaultTableModel model = new DefaultTableModel(columnNames, 0);
        JTable table = new JTable(model);

        Node<Customer> current = controller.getCustomersSortedByTotal().getHead();
        while (current != null) {
            Customer c = current.data;
            model.addRow(new Object[]{c.id, c.name, c.totalSpent});
            current = current.next;
        }

        JScrollPane scrollPane = new JScrollPane(table);
        add(scrollPane);
    }
}