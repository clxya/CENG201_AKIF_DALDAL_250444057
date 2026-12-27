package ui;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSpinner;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.SpinnerNumberModel;
import javax.swing.table.DefaultTableModel;
import model.MenuItem;
import model.Order;
import model.OrderItem;
import service.OrderManager;

public class OrderEntryFrame extends JFrame {
    private final OrderManager manager;
    private final Runnable onOrdersChanged;

    private final DefaultTableModel menuModel = new DefaultTableModel(
            new Object[]{"ID", "İtem", "price"}, 0
    );
    private final DefaultTableModel cartModel = new DefaultTableModel(
            new Object[]{"ID", "Item", "Units", "Price"}, 0
    );

    private final List<OrderItem> cartItems = new ArrayList<>();
    private final JTable menuTable = new JTable(menuModel);
    private final JTable cartTable = new JTable(cartModel);
    private final JTextField tableField = new JTextField("1", 5);
    private final JSpinner qtySpinner = new JSpinner(new SpinnerNumberModel(1, 1, 50, 1));


    //the window for the ordering screen
    public OrderEntryFrame(OrderManager manager, Runnable onOrdersChanged) {
        this.manager =manager;
        this.onOrdersChanged = onOrdersChanged;

        //setting up the window
        setTitle("Waiter - Ordering Screen ");
        setSize(820, 480);
        setLayout(new BorderLayout(10, 10));

        JPanel topBar = new JPanel(new FlowLayout(FlowLayout.LEFT));
        topBar.add(new JLabel("table Number:"));
        topBar.add(tableField);
        topBar.add(new JLabel("Units:"));

        topBar.add(qtySpinner);


        JButton addToCartBtn = new JButton("add to cart");
        JButton removeFromCartBtn = new JButton("remove from cart");
        topBar.add(addToCartBtn);
        topBar.add(removeFromCartBtn);


        JPanel tablesPanel = new JPanel(new GridLayout(1, 2, 10, 10));
        tablesPanel.add(new JScrollPane(menuTable));
        tablesPanel.add(new JScrollPane(cartTable));

        JPanel bottomBar = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton sendOrderBtn = new JButton("Send to kitchen");
        bottomBar.add(sendOrderBtn);

        add(topBar, BorderLayout.NORTH);
        add(tablesPanel, BorderLayout.CENTER);
        add(bottomBar, BorderLayout.SOUTH);


        //connect action events to the buttons
        addToCartBtn.addActionListener(e -> addSelectedMenuToCart());
        removeFromCartBtn.addActionListener(e -> removeSelectedCartItem());
        sendOrderBtn.addActionListener(e -> submitOrder());

        refreshMenuTable();
    }

    public void refreshMenuTable() {
        menuModel.setRowCount(0);
        for (MenuItem item : manager.getMenuItems()) {
            menuModel.addRow(new Object[]{item.getId(), item.getName(), item.getPrice()});

        }

    }

    //action event
    private void addSelectedMenuToCart() {
        int row =menuTable.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Select a item first");
            return;
        }
        int menuId = (int) menuModel.getValueAt(row, 0);
        int qty = (int) qtySpinner.getValue();

        MenuItem selected = manager.getMenuItems().stream()
                .filter(m -> m.getId() ==menuId)
                .findFirst()
                .orElse(null);
        if (selected == null) {
            return;

        }

        OrderItem orderItem = new OrderItem(selected, qty);
        cartItems.add(orderItem);
        cartModel.addRow(new Object[]{
                selected.getId(), selected.getName(), qty, orderItem.getTotal()
        });
    }
    //action event
    private void removeSelectedCartItem() {
        int row = cartTable.getSelectedRow();
        if (row < 0) {
            return;
        }
        cartItems.remove(row);
        cartModel.removeRow(row);

    }
    //action event
    private void submitOrder() {
        try {
            int tableNo = Integer.parseInt(tableField.getText().trim());
            Order created = manager.createAndQueueOrder(tableNo, new ArrayList<>(cartItems));
            cartItems.clear();
            cartModel.setRowCount(0);
            if (onOrdersChanged != null) {
                onOrdersChanged.run();
            }
            JOptionPane.showMessageDialog(this, "Order #" + created.getOrderId() + " Sent To Kitchen.");
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Enter a existing table number.");
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
        }

    }





}