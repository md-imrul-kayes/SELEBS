package GUI;
import Entity.*;
import EntityList.*;
import File.*;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;


public class FMP extends JFrame implements ActionListener
{
   Font titleFont = new Font("Cambria",Font.BOLD,30);
   Font font15 = new Font("Cambria",Font.BOLD,15);
   
   JTextField itemIdTextField,itemNameTextField,itemQuantityTextField,itemPriceTextField;
   JTextField searchTextField,deleteTextField;
   
   JButton addButton,updateButton,searchButton,deleteButton,clearButton,showAllButton,backButton;
   
   JTextArea textArea,textArea2;
   
   ItemList itemList = new ItemList(1000);
   // JFrame frame= new JFrame();
    public FMP(){
  
    

          this.setTitle("Welcome to Selebs!");
          this.setSize(830,680);
          this.setResizable(false);
          this.getContentPane().setBackground(new Color(246,111,10));
		  this.setLocationRelativeTo(null);
                  ImageIcon image =new ImageIcon("image1.jpg");//create a image Icon
          this.setIconImage(image.getImage());  
         
          this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);  
          this.setLayout(null); 
  	      FileIO.loadItemsFromFile(itemList);
		
		
		//============= Title ===========
		JLabel title = new JLabel("Selebs Food Item Management ");
		title.setBounds(200,10,500,50); //X,Y,W,H
		title.setFont(titleFont);
		this.add(title);
		//=========== Sub Title
		JLabel subTitle = new JLabel("Food Item Information");
		subTitle.setBounds(300,60,320,50); //X,Y,W,H
		subTitle.setFont(new Font("Cambria",Font.BOLD,25));
		this.add(subTitle);
		
		
		// ====LEFT SIDE COMPONENTS 
		
		
		
		int top = 100;
		int gap = 40;
		//Food Item code Entry  ===========
		JLabel codeLabel = new JLabel("Food Item Code: ");
	     codeLabel.setBounds(20,top,200,30); //X,Y,W,H
	     codeLabel.setFont(font15);
		this.add(codeLabel);
	 	
		itemIdTextField = new JTextField();
		itemIdTextField.setBounds(20,top+=gap,200,30); //X,Y,W,H
		itemIdTextField.setFont(font15);
		this.add(itemIdTextField);
		//Food Item Name Entry  ===========
		JLabel itemNameLabel = new JLabel("Food item Name: ");
		itemNameLabel.setBounds(20,top+=gap,200,30); //X,Y,W,H
		itemNameLabel.setFont(font15);
		this.add(itemNameLabel);
	
		
	itemNameTextField = new JTextField();
	itemNameTextField.setBounds(20,top+=gap,200,30); //X,Y,W,H
	itemNameTextField.setFont(font15);
   this.add(itemNameTextField);
		
		            //Item Quantity Entry  ===========
		JLabel itemQuantityLabel = new JLabel("Quantity: ");
		itemQuantityLabel.setBounds(20,top+=gap,200,30); //X,Y,W,H
		itemQuantityLabel.setFont(font15);
		this.add( itemQuantityLabel);
		itemQuantityTextField = new JTextField();
		itemQuantityTextField.setBounds(20,top+=gap,200,30); //X,Y,W,H
		itemQuantityTextField.setFont(font15);
        this.add(itemQuantityTextField);
	    ////////Item price
        JLabel itemPriceLabel = new JLabel("Price: ");
		itemPriceLabel.setBounds(20,top+=gap,200,30); //X,Y,W,H
		itemPriceLabel.setFont(font15);
        this.add( itemPriceLabel);
		
		itemPriceTextField = new JTextField();
		itemPriceTextField.setBounds(20,top+=gap,200,30); //X,Y,W,H
		itemPriceTextField.setFont(font15);
        this.add(itemPriceTextField);
		           // add Buttons
		addButton = new JButton("ADD");
		addButton.setBounds(20,top+=gap+36,200,30); //X,Y,W,H
		addButton.setBackground(Color.ORANGE);
		addButton.setForeground(Color.WHITE);
		addButton.setFont(font15);
		
		addButton.addActionListener(this);
		
		updateButton = new JButton("UPDATE");
		updateButton.setBounds(20,top+=gap,200,30); //X,Y,W,H
		updateButton.setBackground(Color.ORANGE);
		updateButton.setForeground(Color.WHITE);
		updateButton.setFont(font15);
		updateButton.addActionListener(this);
		this.add(addButton);
		this.add(updateButton);
      	///////////////// Show All information ///////////////
		
		showAllButton = new JButton("SHOW ALL");
		showAllButton.setBounds(20,top+=gap,200,30); //X,Y,W,H
		showAllButton.setBackground(Color.ORANGE);
		showAllButton.setForeground(Color.WHITE);
		showAllButton.setFont(font15);
		showAllButton.addActionListener(this);
		this.add(showAllButton);
		///////////////// Clear Screen ///////////////
		
		clearButton = new JButton("CLEAR SCREEN");
		clearButton.setBounds(20,top+=gap,200,30); //X,Y,W,H
		clearButton.setBackground(Color.ORANGE);
		clearButton.setForeground(Color.WHITE);
		clearButton.setFont(font15);
		clearButton.addActionListener(this);
		this.add(clearButton);
     

      
		//////////////////////////////////////////////////////////////////////////////
		//------------------------ CENTER COMPONENTS -------------------------------//
		//////////////////////////////////////////////////////////////////////////////
		
		
		//============ INFORMATION DISPLAY  AREA ===========
		textArea = new JTextArea();
	
		textArea.setFont(font15);		
		textArea.setEditable(false);
		textArea.setBackground(Color.WHITE);
		textArea.setText(itemList.getAllAsString());
		JScrollPane jsp = new JScrollPane(textArea);
		jsp.setBounds(230,138,360,470);
		
		super.add(jsp);
		
	
		//-RIGHT SIDE COMPONENTS //
	
		
		top = 100;
		gap = 40;
		//============Search Entry  ===========
		JLabel searchLabel = new JLabel("Search By Food item Code:");
		searchLabel.setBounds(600,top,200,30); //X,Y,W,H
		searchLabel.setFont(font15);
		this.add(searchLabel);
		
		searchTextField = new JTextField(" ");
		searchTextField.setBounds(600,top+=gap,200,30); //X,Y,W,H
		searchTextField.setFont(font15);
		this.add(searchTextField);
		searchButton = new JButton("SEARCH");
		searchButton.setBounds(600,top+=gap,200,30); //X,Y,W,H
		searchButton.setBackground(new Color(159,233,39));
		searchButton.setFont(font15);
		searchButton.addActionListener(this);

        this.add(searchButton);
		
		
		//============ Delete Entry  ===========
		JLabel deleteLabel = new JLabel("Delete By Book ID");
		deleteLabel.setBounds(600,top+=gap,200,30); //X,Y,W,H
		deleteLabel.setFont(font15);
		
		deleteTextField = new JTextField();
		deleteTextField.setBounds(600,top+=gap,200,30); //X,Y,W,H
		deleteTextField.setFont(font15);
		this.add(deleteTextField);
		deleteButton = new JButton("DELETE");
		deleteButton.setBounds(600,top+=gap,200,30); //X,Y,W,H
		deleteButton.setBackground(Color.ORANGE);
		deleteButton.setForeground(Color.WHITE);
		deleteButton.setFont(font15);
		deleteButton.addActionListener(this);
        this.add(deleteButton);
        this.setVisible(true);
	 
	   //balance box
	JLabel balanceLabel = new JLabel("Balance:");
	balanceLabel.setBounds(600,top+=gap,200,30); //X,Y,W,H
	balanceLabel.setFont(font15);
	this.add(balanceLabel);
	//text Area no 2
	textArea2 = new JTextArea();
		textArea2.setBounds(600,top+=gap,200,30);
		textArea2.setFont(font15);		
		textArea2.setEditable(false);
		textArea2.setBackground(Color.ORANGE);
		textArea2.setText(itemList.getTotalPriceAsString());
        this.add(textArea2);
 //back button
		backButton = new JButton("Back");
		backButton.setBounds(600,top+=gap,200,30); //X,Y,W,H
		backButton.setBackground(Color.ORANGE);
		backButton.setForeground(Color.WHITE);
		backButton.setFont(font15);
		backButton.addActionListener(this);
	   this.add(backButton);
	   this.setVisible(true);
	

    }
    
	
	public void actionPerformed(ActionEvent e)
   {                                                      // itemIdTextField
                                                         //itemNameTextField,
                                                       //itemQuantityTextField,
                                                       //itemPriceTextField;

			if (addButton == e.getSource()) {
			System.out.println("You have clicked Add Btn");
		
			String itemCode = itemIdTextField.getText();
			String itemName = itemNameTextField.getText();
			String itemPriceInput = itemPriceTextField.getText(); // Get item price input as string
			String itemQuantityInput = itemQuantityTextField.getText(); // Get item quantity input as string
		
			Item food = itemList.getByCode(itemCode);
			if (food == null) {
				try {
					
					int itemQuantity = Integer.parseInt(itemQuantityInput); // Parse quantity as integer
					double itemPrice = Double.parseDouble(itemPriceInput); // Parse price as double
		
			
					if (!itemCode.isEmpty() && itemName.length() >= 2 && itemQuantity > 0 && itemPrice > 0) {

						Item newItem = new Item(itemCode, itemName, itemQuantity, itemPrice);
						itemList.insert(newItem);
                         FileIO.saveItem(newItem);
					
						textArea.setText(itemList.getAllAsString());
						textArea2.setText(itemList.getTotalPriceAsString() + " TK");
					} else if (itemQuantity <= 0 || itemPrice <= 0) {
						JOptionPane.showMessageDialog(this, "Quantity and Price must be greater than 0!");
					} else {
						JOptionPane.showMessageDialog(this, "Please Enter All Data!");
					}
				} catch (NumberFormatException ex) {
					
					JOptionPane.showMessageDialog(this, "Error value Input");
				}
			} else {
				// If item with the same code already exists
				JOptionPane.showMessageDialog(this, "Food Item ID Already Used", "Warning",JOptionPane.ERROR_MESSAGE);
			}
		}

	
		else if(updateButton == e.getSource()){
		System.out.println("You have clicked Update Btn");
		
		Item food =itemList.getByCode(itemIdTextField.getText());
		if(food!=null){
			if( itemNameTextField.getText().length()>=2 ){
				food.setItemName(itemNameTextField.getText());
			}
			
			if( !itemQuantityTextField.getText().isEmpty() ){
			
				food.setQuantity( Integer.parseInt(itemQuantityTextField.getText()) );	//String value should be parsed to int 
			}
			
			textArea.setText(itemList.getAllAsString());
			textArea2.setText(itemList.getTotalPriceAsString());
		}
		else{
			JOptionPane.showMessageDialog(this,"No Food Item Found With This ID","Warning",JOptionPane.WARNING_MESSAGE);
		}
			
		}
		else if(searchButton == e.getSource()){
			System.out.println("You have clicked Search Button");
			Item food = itemList.getByCode(searchTextField.getText());
			if(food!=null){
				textArea.setText(food.getItemsAsString());
			}
			else{
				JOptionPane.showMessageDialog(this,"No Item Found With This ID","Warning",JOptionPane.WARNING_MESSAGE);
			}}
		else if(deleteButton == e.getSource()){
			System.out.println("You have clicked Delete Button");
			Item food =itemList.getByCode(deleteTextField.getText());
			
			if(food!=null){
				int option = JOptionPane.showConfirmDialog(this,"Are You Sure to Delete");
				if(option == JOptionPane.YES_OPTION){
					itemList. deleteByCode(deleteTextField.getText());
					textArea.setText(itemList.getAllAsString());
					textArea2.setText(itemList.getTotalPriceAsString());
					JOptionPane.showMessageDialog(this,"Food Item Deleted");
					
				}
			}
			else{
				JOptionPane.showMessageDialog(this,"No Food item With This ID",
															"Warning",JOptionPane.ERROR_MESSAGE);
			}
		}
		
		else if(showAllButton == e.getSource()){
			
			System.out.println("You have clicked Show All Btn");
			textArea.setText(itemList.getAllAsString());
		}
		else if(clearButton == e.getSource()){
			System.out.println("You have clicked Clear Btn");
			textArea.setText("");
			textArea2.setText("");
		}
		else if(backButton== e.getSource())
		{
			HMP hmp=new HMP();
			this.setVisible(false);

		}

    }
	
}

