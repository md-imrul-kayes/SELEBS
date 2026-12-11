package EntityList;
import Entity.*;

public class EmployeeList{
	private Employee employees[];
	
	public EmployeeList(){
		employees = new Employee[50];
	}
	public EmployeeList(int size){
		employees = new Employee[size];
	}
	
	public Employee getByEmployeeId(String id){
		boolean flag = false;
		Employee b = null;
	for(int i=0;i<employees.length;i++){
	if(employees[i] != null){
	if(employees[i].getEmployeeId().equals(id)){
	b = employees[i];
	flag = true;
	break;
	}
	}
	}
	if (flag) {
		System.out.println("Employee Found:");
		System.out.println(b);  // This will now call the overridden toString() method
	}
	else {
		System.out.println("No Employee Found with this employeeId.");
	}
	return b;
	
	public Employee[] getEmployees() {
    return employees;
}

	}
	
	public void  insert(Employee b){
		boolean flag = false;	
		for(int i=0;i<employees.length;i++){
			if(employees[i] == null){
				employees[i] = b;
				flag = true;
				break;
			}
		}
		if(flag){
			System.out.println("Employee Successfully Inserted.");
		}
		else{
			System.out.println("Employee Insertion Failed.");
		}
	}
	
	public void deleteByEmployeeId(String id){
		boolean flag = false;
		
		for(int i=0;i<employees.length;i++){
			if(employees[i] != null){
				if(employees[i].getEmployeeId().equals(id)){
					employees[i] = null;
					flag = true;
					break;
				}
			}
		}
		if(flag){
			System.out.println("Employee's Details Deleted.");
		}
		else{
			System.out.println("No Employee Found.");
		}
	}
	
	public void  showAll(){
		for(int i=0;i<employees.length;i++){
			if(employees[i]!=null){
				employees[i].showEmployeeInfo();
			}
		}
	}
	
	public String getAllAsString(){
		String allemployees = "";
		for(int i=0;i<employees.length;i++){
			if(employees[i]!=null){
				allemployees += employees[i].toString() + "\n";
			}
		}
		return allemployees;
	}
}