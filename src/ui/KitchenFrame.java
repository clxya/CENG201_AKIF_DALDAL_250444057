package ui;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Font;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSplitPane;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.table.DefaultTableModel;
import model.Order;
import model.OrderItem;
import service.OrderManager;

public class KitchenFrame extends JFrame {
    private final OrderManager manager;
    private Runnable onStateChanged;

    private final DefaultTableModel queueModel = new DefaultTableModel(
            new Object[]{"Order ID", "Masa", "Durum", "Tutar"}, 0
    );
    private final JTable queueTable = new JTable(queueModel);
    private final JTextArea detailArea = new JTextArea();

    public KitchenFrame(OrderManager manager) {
        this.manager = manager;

        setTitle("Mutfak Ekranı (FIFO Queue)");
        setSize(820, 480);
        setLayout(new BorderLayout(10, 10));

        detailArea.setEditable(false);
        detailArea.setFont(new Font("Monospaced", Font.PLAIN, 13));

        JSplitPane splitPane = new JSplitPane(
                JSplitPane.HORIZONTAL_SPLIT,
                new JScrollPane(queueTable),
                new JScrollPane(detailArea)
        );
        splitPane.setDividerLocation(460);

        JPanel bottomBar = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton completeBtn = new JButton("Sıradakini Tamamla (Dequeue)");
        JButton cancelBtn = new JButton("Seçiliyi İptal Et");
        JButton undoBtn = new JButton("Geri Al (Undo)");
        JButton sortReportBtn = new JButton("Tutar Raporu (Merge Sort)");

        bottomBar.add(completeBtn);
        bottomBar.add(cancelBtn);
        bottomBar.add(undoBtn);
        bottomBar.add(sortReportBtn);

        add(splitPane, BorderLayout.CENTER);
        add(bottomBar, BorderLayout.SOUTH);

        queueTable.getSelectionModel().addListSelectionListener(e -> showSelectedOrderDetail());

        completeBtn.addActionListener(e -> {
            Order completed = manager.completeNextOrder();
            if (completed == null) {
                JOptionPane.showMessageDialog(this, "Mutfak kuyruğu boş.");
                return;
            }
            detailArea.setText("Tamamlandı: Sipariş #" + completed.getOrderId() + "\n");
            notifyChanged();
        });

        cancelBtn.addActionListener(e -> {
            int row = queueTable.getSelectedRow();
            if (row < 0) {
                JOptionPane.showMessageDialog(this, "İptal için kuyruktan sipariş seç.");
                return;
            }
            int orderId = (int) queueModel.getValueAt(row, 0);
            boolean ok = manager.cancelQueuedOrder(orderId);
            JOptionPane.showMessageDialog(this, ok ? "İptal edildi." : "İptal edilemedi.");
            notifyChanged();
        });

        undoBtn.addActionListener(e -> {
            String msg = manager.undoLastAction();
            JOptionPane.showMessageDialog(this, msg != null ? msg : "Geri alınacak işlem yok.");
            notifyChanged();
        });

        sortReportBtn.addActionListener(e -> showSortedReport());

        refreshQueueTable();




    }

    public void setOnStateChanged(Runnable onStateChanged) {
        this.onStateChanged = onStateChanged;
    }

    public void refreshQueueTable() {
        queueModel.setRowCount(0);
        for (Order o : manager.getKitchenQueueOrders()) {
            queueModel.addRow(new Object[]{
                    o.getOrderId(), o.getTableNumber(), o.getStatus(), o.getTotalAmount()

            });
        }
    }

    private void showSelectedOrderDetail() {
        int row =queueTable.getSelectedRow();
        if (row < 0) {
            return;
        }
        int orderId = (int) queueModel.getValueAt(row, 0);
        Order target = manager.getKitchenQueueOrders().stream()
                .filter(o -> o.getOrderId() == orderId)
                .findFirst()
                .orElse(null);
        if (target == null) {
            return;

        }
        StringBuilder sb = new StringBuilder();
        sb.append("Sipariş #").append(target.getOrderId())
                .append(" | Masa ").append(target.getTableNumber()).append("\n\n");
        for (OrderItem item : target.getItems()) {
            sb.append("- ").append(item.getMenuItem().getName())
                    .append(" x").append(item.getQuantity())
                    .append(" = ").append(item.getTotal()).append(" TL\n");
        }
        sb.append("\nToplam: ").append(target.getTotalAmount()).append(" TL");
        detailArea.setText(sb.toString());
    }

    private void showSortedReport() {
        Order[] sorted = manager.getOrdersSortedByAmountDesc();
        StringBuilder sb = new StringBuilder("=== TUTARA GÖRE SIRALI (MERGE SORT) ===\n");
        for (Order o : sorted) {
            sb.append("#").append(o.getOrderId())
                    .append(" | Masa ").append(o.getTableNumber())
                    .append(" | ").append(o.getStatus())
                    .append(" | ").append(o.getTotalAmount()).append(" TL\n");
        }
        detailArea.setText(sb.toString());
    }

    private void notifyChanged() {
        refreshQueueTable();
        if (onStateChanged != null) {
            onStateChanged.run();
        }
    }





}