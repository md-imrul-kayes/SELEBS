package Entity;

public class Item
    {
        private String itemName;
        private String itemCode;
        private int itemQuantity;
        private double itemPrice;
       
    public Item(){}

    public Item( String itemCode,String itemName,int itemQuantity,double itemPrice)
    {
        setItemName(itemName);
        setItemCode(itemCode);
        setQuantity(itemQuantity);
        setItemPrice(itemPrice);
    }
       
    //Set Method
   public void setItemName(String itemName){
    this.itemName=itemName;
   }
    
    public void setItemCode(String itemCode) {
        this.itemCode = itemCode;
    }
    public void setQuantity(int itemQuantity) {
        this.itemQuantity = itemQuantity;
    }
    public void setItemPrice(double itemPrice) {
        this.itemPrice = itemPrice;
    }
 
    //get method
    public String getItemName() {
        return itemName;
    }
    public String getItemCode() {
        return itemCode;
    }

    public int getQuantity() {
        return itemQuantity;
    }

    public double getItemPrice() {
        return itemPrice;
    }

public  void showAllofFoodItem(){

System.out.println("Food Item Name: "+itemName);
System.out.println("Food Item Quantity: "+itemQuantity);
System.out.println("Food Item Price: "+itemPrice );
System.out.println("Food Item Code: "+ itemCode);



}

    public String getItemsAsString() {
        return "------------------------------------------------------------------------------\n" +
        "------------------------------------------------------------------------------\n"+
        "Item Code: " + itemCode + "\n"+ 
        "Food Item name: " + itemName + "\n" +
               "Food Item  Quantity: " + itemQuantity + "\n" +
               "Food Item price: " + itemPrice + " TK \n" +
               "------------------------------------------------------------------------\n" 
               +
              
               "------------------------------------------------------------------------\n" ;
    }


    }