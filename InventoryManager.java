import java.util.*;
public class InventoryManager{
    private Map<String,Integer>productStock =new HashMap<>();
    
    public void addProductStock(String sku,int quantity){
        productStock.put(sku,productStock.getOrDefault(sku,0)+quantity);
    }
    public int getProductStock(String sku){
        return productStock.getOrDefault(sku,0);
    }
    private Set<String> categories =new HashSet<>();

    public void addCategory(String categoryName){
        categories.add(categoryName);
    }

    public Set<String> getAvailableCategories(){
        return categories;
    }
    private List<String> salesHistory =new ArrayList<>();

    public void recordSale(String sku){
        salesHistory.add(sku);
    }

    public List<String> getSalesHistory(){
        return salesHistory;
    }

    public static void main(String[] a){
        InventoryManager inventoryManager = new InventoryManager();
        inventoryManager.addProductStock("SKU123", 100);
        inventoryManager.addProductStock("SKU456", 200);
        inventoryManager.addProductStock("SKU123", 50);
        System.out.println("SKU123 stock: " + inventoryManager.getProductStock("SKU123")); 
        System.out.println("SKU456 stock: " + inventoryManager.getProductStock("SKU456"));
        System.out.println("SKU789 stock: " + inventoryManager.getProductStock("SKU789")); 
        inventoryManager.addCategory("Electronics");
        inventoryManager.addCategory("Furniture");
        inventoryManager.addCategory("Electronics");
        System.out.println("Available categories: " + inventoryManager.getAvailableCategories()); 
        inventoryManager.recordSale("SKU123");
        inventoryManager.recordSale("SKU456");
        inventoryManager.recordSale("SKU123");
        System.out.println("Sales history: " + inventoryManager.getSalesHistory());
    }

}
