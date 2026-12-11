package GUI;
import File.*;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;


public class LoginPage extends JFrame implements ActionListener{
	JTextField nameTextField;
	JPasswordField passField;
	
	JButton loginButton;
	
	Font font = new Font("Cambria",Font.BOLD,16);
	
	public LoginPage(){
		super("Login page");
		super.setSize(830,680);
		super.setDefaultCloseOperation(EXIT_ON_CLOSE);
		super.setIconImage(new ImageIcon("./Resources/Icon/frameIcon.jpg").getImage());
		super.setLayout(null);
		super.setLocationRelativeTo(null);
		this.getContentPane().setBackground(new Color(246,111,10));
		ImageIcon image =new ImageIcon("pizza.jpeg");//create a image Icon
		this.setIconImage(image.getImage());  
		// add image
		ImageIcon imageIcon = new ImageIcon("LogInGif.gif"); //  image path/name
        JLabel imageLabel = new JLabel(imageIcon);
        imageLabel.setBounds(250, 50, 300, 300); // Set position and size of the image
      super.add(imageLabel);




		JLabel nameLabel = new JLabel("User Name :");
		nameLabel.setFont(font);
		nameLabel.setBounds(300,400,150,30);
		this.add(nameLabel);



		int top=400;
		int gap=40;
		nameTextField = new JTextField();
		nameTextField.setFont(font);
		nameTextField.setBounds(300,top+=gap,200,30);
		this.add(nameTextField);
		
		JLabel passLabel = new JLabel("Password : ");
		passLabel.setFont(font);
		passLabel.setBounds(300,top+=gap,150,50);
		this.add(passLabel);
		
		passField = new JPasswordField();
		passField.setFont(font);
		passField.setBounds(300,top+=gap,200,30);
		passField.setEchoChar('*');
		this.add(passField);
		
		loginButton = new JButton("Login");
		loginButton.setFont(font);
		loginButton.setBounds(300,top+=gap,200,30);
		loginButton.addActionListener(this);
		this.add(loginButton);
		
		
		
		this.setVisible(true);
	}
	

	public void actionPerformed(ActionEvent e){
			String uname = nameTextField.getText();
			String pass = new String (passField.getPassword());
						System.out.println("workig");
			if(FileIO.checkUser(uname,pass)){
				JOptionPane.showMessageDialog(this,"Welcome to SELEBS!");
				HMP hmp = new HMP();
				this.setVisible(false);
			}
			else{
				JOptionPane.showMessageDialog(this,"Invalid User Name or Password");
			}
			
	}
}