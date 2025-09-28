import java.util.*;
class InventoryManager{
    Map<String,Intger>productStock=new HashMap<>();
    List<String> salesLog=new LinkedList<>();
    Set<String> category=new HashSet<>();
    // public class InventoryManager{
    //     productStock=
    // }
    public void addProductStock(String sku,int quantity){
        if(sku==null || quantity<=0){
            System.out.println("Invalid qantity");
            return;
        }
        productStock.put(sku,productStock.getOrDefault(sku,0)+quantity);
        System.out.println(" product add: "+sku+", stock:"+productStock.get(sku));
    }
        public void displayStock(){
        for(Map.Entry<String,Intger>entry:productStock.entrySet()){
            System.out.println("Sku:",entry.getKey()+",stock: "+entry.getValue());
        }
    }
    public int getProductStock(String sku){
        return productStock.getOrDefault(sku,0);
    }
    public void addCategory(String categoryName){
        productStock.add("Electronics");
    }
    public Set<String> getAvailableCategories(){
        return null;
    }
    public void recordSale(String sku){
        if(productStock.containskey(sku) && productStock.get(sku>0)){
            productStock.put(sku,productStock.get(sku)-1);
            salesLog.add(0,sku);
            System.out.println("sales recorded"+sku);
        }else{
            System.out.println("sale failed")
        }
    }
    public List<String>getSalesHistory(){
        return new ArrayList<>(salesLog);
    }
    public static void main(String[]a) {
        InventoryManager m=new InventoryManager();
        m.addProductStock("P001",10);
        m.addProductStock("P002",5);
        m.displayStock();
        m.recordSale(P001);
        m.recordSale(P002);
        System.out.println("sales:"+m.getSalesHistory());
        System.out.println("stock of P001: "+m.getProductStock("P001"));
    }
    
}
// You must implement the logic inside these methods.

public class InventoryManager {

    // Task 1: Use a Map to store product SKUs and their stock quantities.
    public void addProductStock(String sku, int quantity) {
        // TODO: Add the product SKU and its initial stock quantity.
        // If the product already exists, this should INCREASE its stock by the given quantity.
    }

    public int getProductStock(String sku) {
        // TODO: Return the current stock quantity for a specific product SKU.
        // If the product does not exist, return 0.
        return 0;
    }

    // Task 2: Use a Set to store the unique names of product categories.
    public void addCategory(String categoryName) {
        // TODO: Add a new, unique product category name to the set.
    }

    public Set<String> getAvailableCategories() {
        // TODO: Return the set of all unique product categories.
        return null;
    }

    // Task 3: Use a List to maintain a chronological log of sales.
    public void recordSale(String sku) {
        // TODO: Add the SKU of a sold product to the sales history log.
        // This list should maintain the order of sales as they happen.
    }

    public List<String> getSalesHistory() {
        // TODO: Return the complete list of sales transactions.
        return null;
    }
}
