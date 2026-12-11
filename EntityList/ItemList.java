package EntityList;
import Entity.*;

public class ItemList
{  private Item items[];

public ItemList()
{
    items =new Item[10];
}
public ItemList(int size)
{

    items =new Item[size];


}

public Item getByCode(String itemCode){
    boolean status = false;
    Item food = null;
    for(int i=0;i<items.length;i++){
        if(items[i] != null){
            if(items[i].getItemCode().equals(itemCode)){
                food = items[i];
                status = true;
                break;
            }
        }
    }
    if(status){
        System.out.println("This food item is available!");
    }
    else{
        System.out.println("Not available");
    }
    return food;
}

public void insert(Item food){
    boolean status = false;	
    for(int i=0;i<items.length;i++){
        if(items[i] == null){
            items[i] = food;
            status = true;
            break;
        }
    }
    if(status){
        System.out.println("This Food Item is Inserted.");
    }
    else{
        System.out.println("Food Item Insertion Failed.");
    }
}
 
public void deleteByCode(String itemCode){
    boolean status= false;
    
    for(int i=0;i<items.length;i++){
        if(items[i] != null){
            if(items[i].getItemCode().equals(itemCode)){
                items[i] = null;
                status = true;
                break;
            }
        }
    }
     
    if(status){
        System.out.println("Food Item Deleted.");
    }
    else{
        System.out.println("No Food Item Found with this Code.");
    }
} public String getTotalPriceAsString() {
    double totalPrice = 0.0;
    for (int i = 0; i < items.length; i++) {
        if (items[i] != null) {
            totalPrice += (items[i].getItemPrice() * items[i].getQuantity());
        }
    }
    String totalPriceInString = String.format("%.2f", totalPrice);
    return totalPriceInString;
}


public void showAll(){
    for(int i=0;i<items.length;i++){
        if(items[i]!=null){
            items[i].showAllofFoodItem();
        }
    }
}
public String getAllAsString(){
    String allItems = "";
    for(int i=0;i<items.length;i++){
        if(items[i]!=null){
            allItems += items[i].getItemsAsString() + "\n";
        }
    }
    return allItems;
}
}




















