package EntityList;
import Entity.Supply; // Ensure the Supply class is in the correct package
//package GUI;

public class SupplyList {
    private Supply[] supplys;

    public SupplyList() {
        supplys = new Supply[50];
    }

    public SupplyList(int size) {
        supplys = new Supply[size];
    }

    public Supply getBySupplyId(String id) {
        for (Supply supply : supplys) {
            if (supply != null && supply.getSupplyId().equals(id)) {
                System.out.println("Supply Found.");
                return supply;
            }
        }
        System.out.println("No Supply Found with this ID.");
        return null;
    }

    public void insert(Supply b) {
        for (int i = 0; i < supplys.length; i++) {
            if (supplys[i] == null) {
                supplys[i] = b;
                System.out.println("Supply Successfully Inserted.");
                return;
            }
        }
        System.out.println("Supply Insertion Failed.");
    }

    public void deleteBySupplyId(String id) {
        for (int i = 0; i < supplys.length; i++) {
            if (supplys[i] != null && supplys[i].getSupplyId().equals(id)) {
                supplys[i] = null;
                System.out.println("Supply Details Deleted.");
                return;
            }
        }
        System.out.println("No Supply Found.");
    }

    public void showAll() {
        for (Supply supply : supplys) {
            if (supply != null) {
                supply.showSupplyInfo();
            }
        }
    }

    public String getAllAsString() {
        StringBuilder allSupplys = new StringBuilder();
        for (Supply supply : supplys) {
            if (supply != null) {
                allSupplys.append(supply.getSupplyAsString()).append("\n");
            }
        }
        return allSupplys.toString();
    }
}