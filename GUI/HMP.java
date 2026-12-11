package GUI;
import java.awt.*;
import java.awt.event.*;
import  javax.swing.*;

import Entity.Item;


public class HMP extends JFrame implements ActionListener
{

   Font titleFont = new Font("Cambria",Font.BOLD,30);
   Font font15 = new Font("Cambria",Font.BOLD,15); 
   JButton fmpButton,empButton,smpButton,ompButton,LogOutButton;
   
    public HMP(){
		JLabel title = new JLabel("Home Page ");
		title.setBounds(60,10,200,50); //X,Y,W,H
		title.setFont(titleFont);
		this.add(title);
  
          this.setTitle("Welcome to Home Page");
          this.setSize(300,400);
          this.setResizable(false);
          this.getContentPane().setBackground(new Color(250,250,250));
          this.setLocationRelativeTo(null);
                  ImageIcon image =new ImageIcon("image1.jpg");//create a image Icon
          this.setIconImage(image.getImage());  
         
          this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);  
          this.setLayout(null);
        ////////////buttons
        int top=100;
        int gap =50;
    fmpButton = new JButton("FOOD ITEMS");
	fmpButton.setBounds(40,top,200,30); //X,Y,W,H
	fmpButton.setBackground(Color.ORANGE);
	fmpButton.setForeground(Color.WHITE);
	fmpButton.setFont(font15);
    this.add(fmpButton);
	fmpButton.addActionListener(this);
    ///EMP
		
		empButton = new JButton("EMPLOYEE");
		empButton.setBounds(40,top+=gap,200,30); //X,Y,W,H
		empButton.setBackground(Color.ORANGE);
		empButton.setForeground(Color.WHITE);
		empButton.setFont(font15);
		empButton.addActionListener(this);
		
		this.add(empButton);
      	///////////////// SMP ///////////////
		
		smpButton = new JButton("SUPPLY");
		smpButton.setBounds(40,top+=gap,200,30); //X,Y,W,H
		smpButton.setBackground(Color.ORANGE);
		smpButton.setForeground(Color.WHITE);
		smpButton.setFont(font15);
		smpButton.addActionListener(this);
		this.add(smpButton);
		///////////////// Omp///////////////
		
		ompButton = new JButton("ORDERS");
		ompButton.setBounds(40,top+=gap,200,30); //X,Y,W,H
		ompButton.setBackground(Color.ORANGE);
		ompButton.setForeground(Color.WHITE);
		ompButton.setFont(font15);
		ompButton.addActionListener(this);
		this.add(ompButton);
     //////////////////logOut
	
	 	LogOutButton= new JButton("Log out");
		LogOutButton.setBounds(40,top+=gap,200,30); //X,Y,W,H
		LogOutButton.setBackground(Color.ORANGE);
		LogOutButton.setForeground(Color.WHITE);
		LogOutButton.setFont(font15);
		LogOutButton.addActionListener(this);
		this.add(LogOutButton);

		
		this.setVisible(true);
    }
    	
	public void actionPerformed(ActionEvent e)
   {                                                      // itemIdTextField
                                                         //itemNameTextField,
                                                        //itemQuantityTextField,
                                                       //itemPriceTextField;
		
		if(fmpButton == e.getSource()){
			System.out.println("You have clicked fmp Btn");
			FMP fmp =new FMP();
			this.setVisible(false);
			}
			//EmployeeManagementPage emp = new EmployeeManagementPage();
		
		else if(smpButton == e.getSource()){
					System.out.println("You have clicked fmp Btn");
					SupplyManagementPage sup = new SupplyManagementPage();
			this.setVisible(false);
			

		}
				else if(empButton == e.getSource()){
					System.out.println("You have clicked emp Btn");
					EmployeeManagementPage emp = new EmployeeManagementPage();
			this.setVisible(false);
				}
		else if(LogOutButton == e.getSource()){
			System.out.println("You have clicked log out Btn");
			LoginPage loginPage =new LoginPage();
			this.setVisible(false);
			}
}
}