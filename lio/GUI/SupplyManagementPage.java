package GUI;
import javax.swing.*;
import java.awt.*;
import java .awt.event.*;
import Entity.Supply;
import EntityList.SupplyList;


public class SupplyManagementPage extends JFrame implements ActionListener {
    Font titleFont = new Font("Cambria", Font.BOLD, 30);
    Font font15 = new Font("Cambria", Font.BOLD, 15);

    JTextField idTextField, nameTextField, categoryTextField, quantityTextField,searchTextField, deleteTextField;
    JButton addButton, updateButton, searchButton, deleteButton;
    JTextArea textArea;
    SupplyList supplyList = new SupplyList(100);

    public SupplyManagementPage() {
        super("Supply Management Page");
        super.setDefaultCloseOperation(EXIT_ON_CLOSE);
        super.setLocation(190, 0);
        super.setSize(900, 1000);
        super.getContentPane().setBackground(Color.RED);
        super.setLayout(null);

        JLabel title = new JLabel("Supply List & Details");
        title.setBounds(230, 10, 500, 50);
        title.setFont(titleFont);
        this.add(title);

        int top = 100;
        int gap = 40;

        JLabel idLabel = new JLabel("Id");
        idLabel.setBounds(20, top, 200, 30);
        idLabel.setFont(font15);
        this.add(idLabel);
        idTextField = new JTextField();
        idTextField.setBounds(20, top += gap, 200, 30);
        idTextField.setFont(font15);
        this.add(idTextField);

        JLabel nameLabel = new JLabel("Name");
        nameLabel.setBounds(20, top += gap, 200, 30);
        nameLabel.setFont(font15);
        this.add(nameLabel);
        nameTextField = new JTextField();
        nameTextField.setBounds(20, top += gap, 200, 30);
        nameTextField.setFont(font15);
        this.add(nameTextField);

        JLabel  categoryLabel = new JLabel(" Category");
        categoryLabel.setBounds(20, top += gap, 200, 30);
        categoryLabel.setFont(font15);
        this.add( categoryLabel);
        categoryTextField = new JTextField();
		categoryTextField.setBounds(20, top += gap, 200, 30);
        categoryTextField.setFont(font15);
        this.add( categoryTextField);

        JLabel quantityLabel = new JLabel("Quantity");
        quantityLabel.setBounds(20, top += gap, 200, 30);
		quantityLabel.setFont(font15);
        this.add(quantityLabel);
		quantityTextField = new JTextField();
		quantityTextField.setBounds(20, top += gap, 200, 30);
        quantityTextField.setFont(font15);
        this.add(quantityTextField);

        addButton = new JButton("ADD");
        addButton.setBounds(20, top += gap + 20, 200, 30);
        addButton.setBackground(Color.WHITE);
        addButton.setFont(font15);
        addButton.addActionListener(this);
        this.add(addButton);

        updateButton = new JButton("UPDATE");
        updateButton.setBounds(20, top += gap, 200, 30);
        updateButton.setBackground(Color.BLUE);
        updateButton.setForeground(Color.WHITE);
        updateButton.setFont(font15);
        updateButton.addActionListener(this);
        this.add(updateButton);

        searchTextField = new JTextField();
        searchTextField.setBounds(700, 120, 200, 30);
        searchTextField.setFont(font15);
        this.add(searchTextField);

        searchButton = new JButton("SEARCH");
        searchButton.setBounds(700, 160, 200, 30);
        searchButton.setBackground(Color.YELLOW);
        searchButton.setFont(font15);
        searchButton.addActionListener(this);
        this.add(searchButton);

        deleteTextField = new JTextField();
        deleteTextField.setBounds(700, 200, 200, 30);
        deleteTextField.setFont(font15);
        this.add(deleteTextField);

        deleteButton = new JButton("DELETE");
        deleteButton.setBounds(700, 240, 200, 30);
        deleteButton.setBackground(Color.RED);
        deleteButton.setForeground(Color.WHITE);
        deleteButton.setFont(font15);
        deleteButton.addActionListener(this);
        this.add(deleteButton);

        textArea = new JTextArea();
        textArea.setFont(font15);
        textArea.setEditable(false);
		//textArea.setLineWrap(true);
		//textArea.setWrapStyleWord(true);


        JScrollPane jsp = new JScrollPane(textArea);
        jsp.setBounds(230, 120, 460, 470);
        super.add(jsp);
        super.setVisible(true);
    }
	@Override
	public void actionPerformed(ActionEvent e) {
    if (e.getSource() == addButton) {
        try {
            String id = idTextField.getText();
            String name = nameTextField.getText();
            String category = categoryTextField.getText();
            int quantity = Integer.parseInt(quantityTextField.getText());

            Supply supply = new Supply(id, name, category, quantity);
            supplyList.insert(supply);
            
            // Show success popup
            JOptionPane.showMessageDialog(this, "Supply added successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);

            // Clear fields after adding
            idTextField.setText("");
            nameTextField.setText("");
            categoryTextField.setText("");
            quantityTextField.setText("");

            textArea.setText(supplyList.getAllAsString());
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter a valid number for quantity.", "Input Error", JOptionPane.ERROR_MESSAGE);
        }
    } else if (e.getSource() == updateButton) {
        try {
            String id = idTextField.getText();
            String name = nameTextField.getText();
            String category = categoryTextField.getText();
            int quantity = Integer.parseInt(quantityTextField.getText());

            Supply supply = new Supply(id, name, category, quantity);
            supplyList.insert(supply); // Update supply

            // Show update success popup
            JOptionPane.showMessageDialog(this, "Supply updated successfully!", "Update Success", JOptionPane.INFORMATION_MESSAGE);

            textArea.setText(supplyList.getAllAsString());
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter a valid number for quantity.", "Input Error", JOptionPane.ERROR_MESSAGE);
        }
    } else if (e.getSource() == searchButton) {
        String id = searchTextField.getText();
        Supply supply = supplyList.getBySupplyId(id);
        if (supply != null) {
            JOptionPane.showMessageDialog(this, "Supply found:\n" + supply.getSupplyAsString(), "Search Result", JOptionPane.INFORMATION_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(this, "No supply found with ID: " + id, "Search Result", JOptionPane.WARNING_MESSAGE);
        }
    } else if (e.getSource() == deleteButton) {
        String id = deleteTextField.getText();
        supplyList.deleteBySupplyId(id);
        
        // Show delete success popup
        JOptionPane.showMessageDialog(this, "Supply deleted successfully!", "Delete Success", JOptionPane.INFORMATION_MESSAGE);

        textArea.setText(supplyList.getAllAsString());
    }
}

   
}
	

