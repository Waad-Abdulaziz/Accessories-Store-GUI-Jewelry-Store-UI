
import javax.swing.*;
	import java.awt.*;
	import java.awt.event.*;

public class JewelryStore3 extends JFrame implements ActionListener {
	
	JComboBox<String> itemBox, colorBox;
    JButton orderButton;
    JLabel statusLabel, imageLabel;
    JPanel imagePanel;

    String[] items = {"Earrings - 120 SAR", "Necklace - 250 SAR", "Bracelet - 180 SAR"};
    String[] colors = {"Gold", "Silver", "Rose"};

    public JewelryStore3() {
        
        setTitle("Jewella - Jewelry Store");
        setSize(600, 500);
        setLayout(new BorderLayout());
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        
        JPanel northPanel = new JPanel();
        northPanel.setLayout(new BorderLayout());

       
        ImageIcon logoIcon = new ImageIcon("phonto.JPG");
        Image logoImage = logoIcon.getImage().getScaledInstance(200, 100, Image.SCALE_SMOOTH);
        JLabel logoLabel = new JLabel(new ImageIcon(logoImage), JLabel.CENTER);
        northPanel.add(logoLabel, BorderLayout.NORTH);

        
        JPanel topPanel = new JPanel(new GridLayout(3, 2, 10, 10));
        topPanel.setBorder(BorderFactory.createTitledBorder("Choose your jewelry"));
        topPanel .setBackground( Color.WHITE );
        
        topPanel.add(new JLabel("Select Item:"));
        itemBox = new JComboBox<>(items);
        topPanel.add(itemBox);

        topPanel.add(new JLabel("Select Color:"));
        colorBox = new JComboBox<>(colors);
        topPanel.add(colorBox);

        orderButton = new JButton("Order Now");
        orderButton.addActionListener(this);
        topPanel.add(orderButton);

        statusLabel = new JLabel(" ");
        topPanel.add(statusLabel);

        
        northPanel.add(topPanel, BorderLayout.SOUTH);
        add(northPanel, BorderLayout.NORTH);

        
        imagePanel = new JPanel(new GridLayout(1, 3, 1, 10));
        addImages();
        add(imagePanel, BorderLayout.CENTER);

        setVisible(true);
    }

    private void addImages() {
        
        String[] imagePaths = {
            "chain1.jpg", 
            "chain2.jpg",  
            "chain3.jpg"   
        };
        for (int i = 0; i < imagePaths.length; i++) {
            ImageIcon icon = new ImageIcon(imagePaths[i]);
            Image img = icon.getImage().getScaledInstance(200, 200, Image.SCALE_SMOOTH);
            JLabel picLabel = new JLabel(new ImageIcon(img));
            imagePanel.add(picLabel);
        }
    }

    
    public void actionPerformed(ActionEvent e) {
        String item = (String)itemBox.getSelectedItem();
        String color = (String)colorBox.getSelectedItem();

        statusLabel.setText("Processing...");

        Thread orderThread = new Thread(() ->  {
            try {
                Thread.sleep(1000); 
                statusLabel.setText("Order placed: " + item + " in " + color);
            } catch (InterruptedException ex) {
                statusLabel.setText("Order failed.");
            }
        });
        orderThread.start();
    }

    public static void main(String[] args) {
        new JewelryStore3();
    }
}
        
        
