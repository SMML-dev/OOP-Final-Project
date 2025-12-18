package ui;

import service.FleetService;
import model.Vehicle;
import model.Car;
import model.Truck;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

public class FleetFrame extends JFrame {
    private FleetService fleetService;
    private DefaultListModel<String> listModel;
    private JList<String> vehicleList;
    private JTextField plateField;
    private JTextField modelField;
    private JTextField capacityField;
    private JComboBox<String> typeCombo;

    public FleetFrame(FleetService fleetService) {
        this.fleetService = fleetService;
        initUI();
    }

    private void initUI() {
        setTitle("Advanced Fleet Management System");
        setSize(600, 450);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel inputPanel = new JPanel(new GridLayout(5, 2, 5, 5));
        inputPanel.setBorder(BorderFactory.createTitledBorder("Add New Vehicle"));

        inputPanel.add(new JLabel("License Plate:"));
        plateField = new JTextField();
        inputPanel.add(plateField);

        inputPanel.add(new JLabel("Model:"));
        modelField = new JTextField();
        inputPanel.add(modelField);

        inputPanel.add(new JLabel("Type:"));
        typeCombo = new JComboBox<>(new String[] { "Car", "Truck" });
        inputPanel.add(typeCombo);

        inputPanel.add(new JLabel("Load Capacity (Tons):"));
        capacityField = new JTextField();
        capacityField.setEnabled(false);
        inputPanel.add(capacityField);

        JButton addButton = new JButton("Add Vehicle");
        inputPanel.add(addButton);

        JButton refreshButton = new JButton("Refresh List");
        inputPanel.add(refreshButton);

        add(inputPanel, BorderLayout.NORTH);

        listModel = new DefaultListModel<>();
        vehicleList = new JList<>(listModel);
        vehicleList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        add(new JScrollPane(vehicleList), BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel();
        JButton removeButton = new JButton("Remove Selected Vehicle");
        bottomPanel.add(removeButton);
        add(bottomPanel, BorderLayout.SOUTH);

        typeCombo.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String selected = (String) typeCombo.getSelectedItem();
                if ("Truck".equals(selected)) {
                    capacityField.setEnabled(true);
                } else {
                    capacityField.setEnabled(false);
                    capacityField.setText("");
                }
            }
        });

        addButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                addVehicleAction();
            }
        });

        refreshButton.addActionListener(e -> updateList());

        removeButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                removeVehicleAction();
            }
        });

        setLocationRelativeTo(null);
    }

    private void removeVehicleAction() {
        String selectedValue = vehicleList.getSelectedValue();
        if (selectedValue == null) {
            JOptionPane.showMessageDialog(this, "Please select a vehicle to remove.", "Warning",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            int start = selectedValue.indexOf("[") + 1;
            int end = selectedValue.indexOf("]");
            if (start > 0 && end > start) {
                String plate = selectedValue.substring(start, end);
                fleetService.removeVehicle(plate);
                updateList();
                JOptionPane.showMessageDialog(this, "Vehicle Removed.");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void addVehicleAction() {
        String plate = plateField.getText().trim();
        String model = modelField.getText().trim();
        String type = (String) typeCombo.getSelectedItem();

        if (plate.isEmpty() || model.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill in all fields.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        Vehicle v;
        try {
            if ("Car".equals(type)) {
                v = new Car(plate, model);
            } else {
                String capText = capacityField.getText().trim();
                if (capText.isEmpty()) {
                    JOptionPane.showMessageDialog(this, "Please enter load capacity for Truck.", "Error",
                            JOptionPane.ERROR_MESSAGE);
                    return;
                }
                double capacity = Double.parseDouble(capText);
                v = new Truck(plate, model, capacity);
            }

            fleetService.addVehicle(v);

            plateField.setText("");
            modelField.setText("");
            capacityField.setText("");

            updateList();
            JOptionPane.showMessageDialog(this, "Vehicle Added Successfully!");

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Capacity must be a valid number.", "Input Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private void updateList() {
        listModel.clear();
        List<Vehicle> all = fleetService.getAllVehicles();
        for (Vehicle v : all) {
            listModel.addElement(v.toString());
        }
    }
}
