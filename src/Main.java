import service.FleetManager;
import service.FleetService;
import ui.FleetFrame;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                FleetService service = new FleetManager();

                FleetFrame frame = new FleetFrame(service);
                frame.setVisible(true);
            }
        });
    }
}
