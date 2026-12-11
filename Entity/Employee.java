package Entity;

public class Employee{ 
	private String employeeId;
	private String employeeName;
	private String employeeDepartment;
	private String employeeNID;
	private String employeeBloodGroup;
	private int employeeSalary;
	
	private static int employeeCounter=0;
	
	public Employee(){}
	public Employee(String employeeId,String employeeName,String employeeDepartment,String employeeNID,String employeeBloodGroup,int employeeSalary){
		
		this.employeeName=employeeName;
		this.employeeDepartment=employeeDepartment;
		this.employeeId=employeeId;
		this.employeeNID=employeeNID;
		this.employeeSalary = employeeSalary;
		this.employeeBloodGroup=employeeBloodGroup;
		employeeCounter ++;
	}
	
	public void setEmployeeName(String employeeName){
		this.employeeName=employeeName;
	}
	
	public void setEmployeeDepartment(String employeeDepartment){
		this.employeeDepartment=employeeDepartment;
	}
	
	public void setEmployeeId(String employeeId){
		this.employeeId=employeeId;
	}
	
	public void setEmployeeNID(String employeeNID){
		this.employeeNID=employeeNID;
	}
	
	public void setEmployeeSalary(int employeeSalary){
		if(employeeSalary>=0){
			this.employeeSalary=employeeSalary;
		}
	}
	public void setEmployeeBloodGroup(String employeeBloodGroup){
		this.employeeBloodGroup=employeeBloodGroup;
	}
	
	
	public String getEmployeeId(){return employeeId;}
	public String getEmployeeName(){return employeeName;}
	public String getEmployeeDepartment(){return employeeDepartment;}
	public String getEmployeeNID(){return employeeNID;}
	public int getEmployeeSalary(){return employeeSalary;}
	public String getEmployeeBloodGroup(){return employeeBloodGroup;}
	
	public void showEmployeeInfo(){
		System.out.println("-------------------------");
		System.out.println("Employee Name : "+employeeName);
		System.out.println("Employee Id : "+employeeId);
		System.out.println("Employee Department : "+employeeDepartment);
		System.out.println("Employee NID : "+employeeNID);
		System.out.println("Employee BloodGroup : "+employeeBloodGroup);
		System.out.println("Employee Salary : "+employeeSalary);
		System.out.println("-------------------------");
	}
	
	public String toString(){
		return "--------  ID: "+employeeId+"  ----------"+"\n"+
			"Employee Name : "+employeeName+"\n"+
			"Employee Department : "+employeeDepartment+"\n"+
			"Employee NID : "+employeeNID+"\n"+
			"Employee BloodGroup : "+employeeBloodGroup+"\n"+
			"Employee Salary : "+employeeSalary+"\n"+
			"-------------------------"+"\n";
        }
}