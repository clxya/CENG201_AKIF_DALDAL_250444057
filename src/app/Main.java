package app;

import javax.swing.SwingUtilities;
import service.OrderManager;
import ui.KitchenFrame;
import ui.OrderEntryFrame;


public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            OrderManager manager = new OrderManager();
            manager.addMenuItem(1, "Kıyma Kebap ", 240.0);
            manager.addMenuItem(2, "Mercimek Çorbası", 110.0);
            manager.addMenuItem(3, "Ayran", 45.0);
            manager.addMenuItem(4, "Künefe", 180.0);

            KitchenFrame kitchenFrame = new KitchenFrame(manager);
            OrderEntryFrame orderEntryFrame = new OrderEntryFrame(
                    manager,
                    kitchenFrame::refreshQueueTable
            );

            orderEntryFrame.setLocation(60, 120);
            kitchenFrame.setLocation(910, 120);

            orderEntryFrame.setVisible(true);
            kitchenFrame.setVisible(true);
        });
    }
}