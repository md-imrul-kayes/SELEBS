package GUI;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import Entity.Employee;
import EntityList.EmployeeList;
import File.*; 

public class EmployeeManagementPage extends JFrame implements ActionListener {
    Font titleFont = new Font("Cambria", Font.BOLD, 30);
    Font font15 = new Font("Cambria", Font.BOLD, 15);

    JTextField idTextField, nameTextField, departmentTextField, nidTextField, bloodgroupTextField, salaryTextField, searchTextField, deleteTextField;
    JButton addButton, updateButton, searchButton, deleteButton;
    JTextArea textArea;
    EmployeeList employeeList = new EmployeeList(90);

    public EmployeeManagementPage() {
        super("Employee Management Page");
        super.setDefaultCloseOperation(EXIT_ON_CLOSE);
        super.setLocation(190, 0);
        super.setSize(900, 1000);
        super.getContentPane().setBackground(Color.ORANGE);
        super.setLayout(null);
		
		FileIO1.loadFromFile(employeeList);

        JLabel title = new JLabel("Employee List & Details");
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

        JLabel departmentLabel = new JLabel("Department");
        departmentLabel.setBounds(20, top += gap, 200, 30);
        departmentLabel.setFont(font15);
        this.add(departmentLabel);
        departmentTextField = new JTextField();
        departmentTextField.setBounds(20, top += gap, 200, 30);
        departmentTextField.setFont(font15);
        this.add(departmentTextField);

        JLabel nidLabel = new JLabel("NID Number");
        nidLabel.setBounds(20, top += gap, 200, 30);
        nidLabel.setFont(font15);
        this.add(nidLabel);
        nidTextField = new JTextField();
        nidTextField.setBounds(20, top += gap, 200, 30);
        nidTextField.setFont(font15);
        this.add(nidTextField);

        JLabel bloodgroupLabel = new JLabel("Blood Group");
        bloodgroupLabel.setBounds(20, top += gap, 200, 30);
        bloodgroupLabel.setFont(font15);
        this.add(bloodgroupLabel);
        bloodgroupTextField = new JTextField();
        bloodgroupTextField.setBounds(20, top += gap, 200, 30);
        bloodgroupTextField.setFont(font15);
        this.add(bloodgroupTextField);

        JLabel salaryLabel = new JLabel("Salary");
        salaryLabel.setBounds(20, top += gap, 200, 30);
        salaryLabel.setFont(font15);
        this.add(salaryLabel);
        salaryTextField = new JTextField();
        salaryTextField.setBounds(20, top += gap, 200, 30);
        salaryTextField.setFont(font15);
        this.add(salaryTextField);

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

        JScrollPane jsp = new JScrollPane(textArea);
        jsp.setBounds(230, 120, 460, 470);
        super.add(jsp);
        super.setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        if (addButton == e.getSource()) {
            System.out.println("You have clicked Add Btn");
            String id = idTextField.getText();
            String name = nameTextField.getText();
            String department = departmentTextField.getText();
            String nid = nidTextField.getText();
            String bloodgroup = bloodgroupTextField.getText();
            int salary = Integer.parseInt(salaryTextField.getText()) ;
           
		   Employee emp = employeeList.getByEmployeeId(id);
            if (emp == null) {
                if (!id.isEmpty() && name.length() >= 2 && !department.isEmpty() && !nid.isEmpty() && !bloodgroup.isEmpty() && salary > 0) {
                    employeeList.insert(new Employee(id, name, department, nid, bloodgroup, salary));
                    textArea.setText(employeeList.getAllAsString());
                } else {
                    JOptionPane.showMessageDialog(this, "Please Enter All Data Correctly");
                }
            } 
			else {
                JOptionPane.showMessageDialog(this, "Employee Id Already Used", "Warning", JOptionPane.WARNING_MESSAGE);
            }
			FileIO1.saveToFile(employeeList);
        } else if (updateButton == e.getSource()) {
            System.out.println("You have clicked Update Btn");
            Employee emp = employeeList.getByEmployeeId(idTextField.getText());
            if (emp != null) {
                if (nameTextField.getText().length() >= 2) {
                    emp.setEmployeeName(nameTextField.getText());
                }
                if (!departmentTextField.getText().isEmpty()) {
                    emp.setEmployeeDepartment(departmentTextField.getText());
                }
                if (!nidTextField.getText().isEmpty()) {
                    emp.setEmployeeNID(nidTextField.getText());
                }
                if (!bloodgroupTextField.getText().isEmpty()) {
                    emp.setEmployeeBloodGroup(bloodgroupTextField.getText());
                }
                if (!salaryTextField.getText().isEmpty()) {
                    emp.setEmployeeSalary(Integer.parseInt(salaryTextField.getText()));
                }
                textArea.setText(employeeList.getAllAsString());
            } else {
                JOptionPane.showMessageDialog(this, "No Employee Found With This ID", "Warning", JOptionPane.WARNING_MESSAGE);
            }
			FileIO1.saveToFile(employeeList);
        } else if (searchButton == e.getSource()) {
            System.out.println("You have clicked Search Button");
            Employee emp = employeeList.getByEmployeeId(searchTextField.getText());
            if (emp != null) {
				textArea.setText(emp.toString());
            } else {
                JOptionPane.showMessageDialog(this, "No Employee Found With This ID", "Warning", JOptionPane.WARNING_MESSAGE);
            }
        } else if (deleteButton == e.getSource()) {
            System.out.println("You have clicked Delete Btn");
            Employee emp = employeeList.getByEmployeeId(deleteTextField.getText());
            if (emp != null) {
                int option = JOptionPane.showConfirmDialog(this, "Are You Sure to Delete?");
                if (option == JOptionPane.YES_OPTION) {
                    employeeList.deleteByEmployeeId(deleteTextField.getText());
                    textArea.setText(employeeList.getAllAsString());
                    JOptionPane.showMessageDialog(this, "Employee's Detail Deleted");
                }
            } else {
                JOptionPane.showMessageDialog(this, "No Employee Found With This ID", "Warning", JOptionPane.ERROR_MESSAGE);
            }
			FileIO1.saveToFile(employeeList);
        }
    }
}