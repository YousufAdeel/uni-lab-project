public class product {
    // These are the attributes we made
    public String productId;
    public String productName;
    public double price;
    public int quantity;

    // These are the constructors we made
    public product(String productId, String productName, double price, int quantity) {
        this.productId = productId;
        this.productName = productName;
        this.price = price;
        this.quantity = quantity;
    }

    // These are the getters we made
    public String getproductId() {
        return productId;
    }
    public String getproductName() {
        return productName;
    }
    public double getprice() {
        return price;
    }
    public int getquantity() {
        return quantity;
    }

    // These are the setters we made
    public void setproductId(String productId) {
        this.productId = productId;
    }
    public void setProductName(String productName) {
        this.productName = productName;
    }
    
    public void setPrice(double price) {
        this.price = price;
    }
    
    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    // Here we display product information
    public void displayProductInfo() {
        System.out.println("\n--- Product Information ---");
        System.out.println("Product ID: " + productId);
        System.out.println("Product Name: " + productName);
        System.out.println("Price: $" + String.format("%.2f", price));
        System.out.println("Quantity: " + quantity);
    }
}