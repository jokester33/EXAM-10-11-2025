package q2;


import javax.swing.*;
import java.awt.*;
import java.io.*;

// GUI application for displaying and saving product sales
public class ProductSalesApp extends JFrame {

    private JTextArea txtOutput;
    private JLabel lblYearsProcessed;
    private ProductSales ps = new ProductSales();

    public ProductSalesApp() {
        // Set up window title, size, and layout
        setTitle("Product Sales Application");
        setSize(400, 300);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        setLocationRelativeTo(null);

        // Create menu bar with Exit option
        JMenuBar menuBar = new JMenuBar();
        JMenu fileMenu = new JMenu("File");
        JMenuItem exitItem = new JMenuItem("Exit");
        exitItem.addActionListener(e -> System.exit(0));
        fileMenu.add(exitItem);
        menuBar.add(fileMenu);
        setJMenuBar(menuBar);

        // Create buttons for loading and saving data
        JPanel panelButtons = new JPanel(new GridLayout(2, 1, 5, 5));
        JButton btnLoad = new JButton("Load Product Data");
        JButton btnSave = new JButton("Save Product Data");
        panelButtons.add(btnLoad);
        panelButtons.add(btnSave);
        add(panelButtons, BorderLayout.NORTH);

        // Create text area for displaying output
        txtOutput = new JTextArea();
        txtOutput.setEditable(false);
        txtOutput.setFont(new Font("Monospaced", Font.PLAIN, 12));
        add(new JScrollPane(txtOutput), BorderLayout.CENTER);

        // Label to display years processed
        lblYearsProcessed = new JLabel("Years Processed: 0");
        lblYearsProcessed.setBorder(BorderFactory.createEmptyBorder(5,10,5,10));
        add(lblYearsProcessed, BorderLayout.SOUTH);

        // Add button functionality
        btnLoad.addActionListener(e -> loadData());
        btnSave.addActionListener(e -> saveData());

        setVisible(true);
    }

    // Load and display product data
    private void loadData() {
        int total = ps.GetTotalSales();
        double avg = ps.GetAverageSales();
        int over = ps.GetSalesOverLimit();
        int under = ps.GetSalesUnderLimit();
        int years = ps.GetProductsProcessed();

        txtOutput.setText("Total Sales: " + total + "\n"
                + "Average Sales: " + Math.round(avg) + "\n"
                + "Sales over limit: " + over + "\n"
                + "Sales under limit: " + under);
        lblYearsProcessed.setText("Years Processed: " + years);
    }

    // Save the displayed data to a text file
    private void saveData() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("data.txt"))) {
            writer.write("DATA LOG\n" + txtOutput.getText());
            JOptionPane.showMessageDialog(this, "Data saved successfully!");
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Error saving file: " + e.getMessage());
        }
    }

    // Application entry point
    public static void main(String[] args) {
        SwingUtilities.invokeLater(ProductSalesApp::new);
    }
}