public class InventoryManager {
    
    private product[] products;
    private int productCount;
    
    public InventoryManager() {
        products = new product[50];
        productCount = 0;
    }
    
    public void addProduct(product product) throws Exception {
        if (productCount >= 50) {
            throw new Exception("Array is full! Cannot add more products.");
        }
        products[productCount] = product;
        productCount = productCount + 1;
        System.out.println("product added successfully!");
    }
    
    public void viewProducts() {
        if (productCount == 0) {
            System.out.println("No products in inventory.");
        } else {
            System.out.println("\nAll Products:");
            for (int i = 0; i < productCount; i++) {
                products[i].displayProductInfo();
                System.out.println();
            }
        }
    }
    
    public void updateProduct(String productId, Double newPrice, Integer newQuantity) throws ProductNotFoundException {
        product product = searchProductById(productId);
        
        if (product == null) {
            throw new ProductNotFoundException("product with ID " + productId + " not found!");
        }
        
        if (newPrice != null) {
            product.setPrice(newPrice);
        }
        if (newQuantity != null) {
            product.setQuantity(newQuantity);
        }
        System.out.println("product updated successfully!");
    }
    
    public void deleteProduct(String productId) throws ProductNotFoundException {
        int index = -1;
        
        for (int i = 0; i < productCount; i++) {
            if (products[i].getproductId().equals(productId)) {
                index = i;
                break;
            }
        }
        
        if (index == -1) {
            throw new ProductNotFoundException("product with ID " + productId + " not found!");
        }
        
        for (int i = index; i < productCount - 1; i++) {
            products[i] = products[i + 1];
        }
        products[productCount - 1] = null;
        productCount = productCount - 1;
        System.out.println("product deleted successfully!");
    }
    
    public product searchProductById(String productId) {
        for (int i = 0; i < productCount; i++) {
            if (products[i].getproductId().equals(productId)) {
                return products[i];
            }
        }
        return null;
    }

    public product searchProductByIndex(int index) {
        if (index >= 0 && index < productCount) {
            return products[index];
        }
        return null;
    }
    
    public void searchProduct(String productId) throws ProductNotFoundException {
        product product = searchProductById(productId);
        
        if (product == null) {
            throw new ProductNotFoundException("product with ID " + productId + " not found!");
        }
        
        System.out.println("\nproduct found:");
        product.displayProductInfo();
    }
}