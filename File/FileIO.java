package File;
import Entity.*;
import EntityList.*;
import java.io.*;
import java.util.Scanner;

public class FileIO{
	public static boolean checkUser(String uname, String pass){
		try{
			Scanner fileSc = new Scanner( new File("./File/data/users.txt"));
			while(fileSc.hasNextLine()){
				String line = fileSc.nextLine();
				String data[] = line.split(";");
				if(uname.equals(data[0]) && pass.equals(data[1])){
					return true;
				}
			}
			fileSc.close();
		}
		catch(Exception e){
			System.out.println("Cannot Read File");
		}
		return false;
	}
	
	public static void saveItem(Item food){

		try{
			File file = new File("./File/data/items.txt");
			FileWriter writer = new FileWriter(file,true);//write in append mode
			String line = food.getItemCode()+";"+food.getItemName()+";"+
						food.getQuantity()+";"+food.getItemPrice()+"\n";
			
			writer.write(line);// write 
			writer.flush(); //writing  in file
			
			writer.close();//basically closing writer
		}
		catch(Exception e){
			System.out.println("Cannot Read File");
		}
	}
	
	public static void loadItemsFromFile(ItemList itemList){
		try{
			Scanner fileSc = new Scanner( new File("./File/data/items.txt"));
			while(fileSc.hasNextLine()){
				String line = fileSc.nextLine();
				String data[] = line.split(";");
				
			Item food = new Item(data[0],data[1],
				Integer.parseInt(data[2]),
				Double.parseDouble(data[3]));
				itemList.insert(food);
			}
			fileSc.close();
		}
		catch(Exception e){
			System.out.println("Cannot Read File");
		}
	}
	
}