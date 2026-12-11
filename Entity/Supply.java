package Entity;

public class Supply {
    private String supplyId;
    private String supplyName;
    private String supplyCategory;
    private int supplyQuantity;

    private static int supplyCounter = 0;

    public Supply() {}

    public Supply(String supplyId, String supplyName, String supplyCategory, int supplyQuantity) {
        this.supplyId = supplyId;
        this.supplyName = supplyName;
        this.supplyCategory = supplyCategory;
        this.supplyQuantity= supplyQuantity; // Use the setter to validate quantity
        Supply.supplyCounter++; // Access static member using ClassName.member
    }

    public void setSupplyName(String supplyName) {
        this.supplyName = supplyName;
    }

    public void setSupplyCategory(String supplyCategory) {
        this.supplyCategory = supplyCategory;
    }

    public void setSupplyId(String supplyId) {
        this.supplyId = supplyId;
    }

    public void setSupplyQuantity(int supplyQuantity) {
        if (supplyQuantity > 0) {
            this.supplyQuantity = supplyQuantity;
        } else {
            System.err.println("Quantity must be greater than 0."); // Handle invalid input
        }
    }

    public String getSupplyId() {
        return supplyId;
    }

    public String getSupplyName() {
        return supplyName;
    }

    public String getSupplyCategory() {
        return supplyCategory;
    }

    public int getSupplyQuantity() {
        return supplyQuantity;
    }

    public void showSupplyInfo() {
        System.out.println("-------------------------");
        System.out.println("Supply Name : " + supplyName);
        System.out.println("Supply Category : " + supplyCategory);
        System.out.println("Supply Id : " + supplyId);
        System.out.println("Number of Supply Quantity: " + supplyQuantity);
        System.out.println("-------------------------");
    }

    public void addSupplyQuantity(int x) {
        if (x > 0) {
            supplyQuantity += x;
        } else {
            System.err.println("Quantity to add must be greater than 0.");
        }
    }

    public static void totalNumberOfUniqueSupplies() {
        System.out.println("Total Number Of Unique Supplies : " + supplyCounter);
    }

    public String getSupplyAsString() { 				//return "--------  ID: "+employeeId+"  ----------"+"\n"+
    return "--------ID: " + supplyId+"  ----------"+"\n"+
           "Name: " + supplyName + "\n" +
           "Category: " + supplyCategory + "\n" +
           "Quantity: " + supplyQuantity +"\n"+
			"-------------------------"+"\n" ;
}
	
	public static void main(String[] args) {
    Supply sample = new Supply("S001", "Paper", "Office Supplies", 100);
    sample.showSupplyInfo();
}

}