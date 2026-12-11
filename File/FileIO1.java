package FileIO;

import Entity.Employee;
import EntityList.EmployeeList;
import java.io.*;
import java.util.*;

public class FileIO1{

        public static void saveEmployee(EmployeeList b) {
        try {
			(File file = new File("./File/data/employees.txt"); 
			FileWriter writer = new FileWriter(file,true);
	       String Line = b.getEmployeeId()+"-"+b.getEmployeeName()+"-"+b.getEmployeeDepartment()+"-"+b.getEmployeeNID()+"-"+b.getEmployeeBloodGroup()+"-"+b.getEmployeeSalary()+"-"
        writer.write(line);
		writer.close();
		} 
		catch (Exception e) {
           System.out.println("Cannot Read File");
        }
    }
		

    public static void loadFromFile(EmployeeList employeeList) {
        try {
			Scanner pro = new Scanner( new File("./File/data/employees.txt")); 
            while(fileSc.hasNextLine()){
			String line = pro.nextLine();
				String data[] = line.split("-");
            
               Employee b = new Employee(data[0],data[1],data[2],data[3],data[4],
								Integer.parseInt(data[5]) );
				employeeList.insert(b);
			}
			pro.close();
		}
		catch(Exception e){
			System.out.println("Cannot Read File");
		}
	}
	
}