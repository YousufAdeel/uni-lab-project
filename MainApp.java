import java.util.Scanner;
import java.util.InputMismatchException;

public class MainApp {
    
    public static void main(String[] args) {
        
        InventoryManager manager = new InventoryManager();
        Scanner scanner = new Scanner(System.in);
        boolean running = true;
        
        while (running) {
            
            System.out.println("\n====== Inventory Management System ======");
            System.out.println("1. Add Product");
            System.out.println("2. View All Products");
            System.out.println("3. Update Product");
            System.out.println("4. Delete Product");
            System.out.println("5. Search Product by ID");
            System.out.println("6. Save to File");
            System.out.println("7. Load from File");
            System.out.println("8. Exit");
            System.out.print("Enter your choice: ");
            
            try {
                int choice = scanner.nextInt();
                scanner.nextLine();
                
                if (choice == 1) {
                    System.out.println("\nAdd Product");
                    System.out.println("1. Regular Product");
                    System.out.println("2. Perishable Product");
                    System.out.print("Enter type: ");
                    
                    int type = scanner.nextInt();
                    scanner.nextLine();
                    
                    System.out.print("Enter Product ID: ");
                    String id = scanner.nextLine();
                    
                    System.out.print("Enter Product Name: ");
                    String name = scanner.nextLine();
                    
                    System.out.print("Enter Price: ");
                    double price = scanner.nextDouble();
                    
                    if (price < 0) {
                        throw new InvalidInputException("Price cannot be negative!");
                    }
                    
                    System.out.print("Enter Quantity: ");
                    int quantity = scanner.nextInt();
                    scanner.nextLine();
                    
                    if (quantity < 0) {
                        throw new InvalidInputException("Quantity cannot be negative!");
                    }
                    
                    if (type == 1) {
                        product product = new product(id, name, price, quantity);
                        manager.addProduct(product);
                    } else if (type == 2) {
                        System.out.print("Enter Expiry Date: ");
                        String expiry = scanner.nextLine();
                        PerishableProduct product = new PerishableProduct(id, name, price, quantity, expiry);
                        manager.addProduct(product);
                    } else {
                        System.out.println("Invalid product type!");
                    }
                    
                } else if (choice == 2) {
                    manager.viewProducts();
                    
                } else if (choice == 3) {
                    System.out.print("\nEnter Product ID: ");
                    String id = scanner.nextLine();
                    
                    System.out.print("Enter new price (or 0 to skip): ");
                    double price = scanner.nextDouble();
                    
                    System.out.print("Enter new quantity (or 0 to skip): ");
                    int quantity = scanner.nextInt();
                    scanner.nextLine();
                    
                    Double newPrice = null;
                    Integer newQuantity = null;
                    
                    if (price > 0) {
                        newPrice = price;
                    }
                    if (quantity > 0) {
                        newQuantity = quantity;
                    }
                    
                    manager.updateProduct(id, newPrice, newQuantity);
                    
                } else if (choice == 4) {
                    System.out.print("\nEnter Product ID to delete: ");
                    String id = scanner.nextLine();
                    manager.deleteProduct(id);
                    
                } else if (choice == 5) {
                    System.out.print("\nEnter Product ID to search: ");
                    String id = scanner.nextLine();
                    manager.searchProduct(id);
                
                } else if (choice == 6) {
                    System.out.print("\nEnter filename to save: ");
                    String filename = scanner.nextLine();
                    FileManager.saveToFile(manager, filename);
                    
                } else if (choice == 7) {
                    System.out.print("\nEnter filename to load: ");
                    String filename = scanner.nextLine();
                    FileManager.loadFromFile(manager, filename);
                    
                } else if (choice == 8) {
                    System.out.println("Thank you for using the system!");
                    running = false;
                    
                } else {
                    System.out.println("Invalid choice! Please enter 1-8.");
                }
                
            } catch (InputMismatchException e) {
                System.out.println("Error: Invalid input! Please enter a number.");
                scanner.nextLine();
                
            } catch (ProductNotFoundException e) {
                System.out.println("Error: " + e.getMessage());
                
            } catch (InvalidInputException e) {
                System.out.println("Error: " + e.getMessage());
                
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
        
        scanner.close();
    }
}