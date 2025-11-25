import java.io.*;

public class FileManager {
    
    public static void saveToFile(InventoryManager manager, String filename) {
        try {
            FileWriter writer = new FileWriter(filename);
            BufferedWriter buffer = new BufferedWriter(writer);
            
            for (int i = 0; i < 50; i++) {
                product p = manager.searchProductByIndex(i);
                if (p != null) {
                    if (p instanceof PerishableProduct) {
                        PerishableProduct pp = (PerishableProduct) p;
                        buffer.write("PERISHABLE," + p.getproductId() + "," + 
                                   p.getproductName() + "," + p.getprice() + "," + 
                                   p.getquantity() + "," + pp.getExpiryDate());
                    } else {
                        buffer.write("REGULAR," + p.getproductId() + "," + 
                                   p.getproductName() + "," + p.getprice() + "," + 
                                   p.getquantity());
                    }
                    buffer.newLine();
                }
            }
            
            buffer.close();
            writer.close();
            System.out.println("\nInventory saved to " + filename);
            
        } catch (IOException e) {
            System.out.println("\nError saving: " + e.getMessage());
        }
    }
    
    public static void loadFromFile(InventoryManager manager, String filename) {
        try {
            FileReader reader = new FileReader(filename);
            BufferedReader buffer = new BufferedReader(reader);
            
            String line;
            int count = 0;
            
            while ((line = buffer.readLine()) != null) {
                String[] parts = line.split(",");
                
                if (parts[0].equals("REGULAR")) {
                    product p = new product(parts[1], parts[2], 
                                          Double.parseDouble(parts[3]), 
                                          Integer.parseInt(parts[4]));
                    manager.addProduct(p);
                    count++;
                    
                } else if (parts[0].equals("PERISHABLE")) {
                    PerishableProduct p = new PerishableProduct(parts[1], parts[2], 
                                                              Double.parseDouble(parts[3]), 
                                                              Integer.parseInt(parts[4]), 
                                                              parts[5]);
                    manager.addProduct(p);
                    count++;
                }
            }
            
            buffer.close();
            reader.close();
            System.out.println("\nLoaded " + count + " products from " + filename);
            
        } catch (FileNotFoundException e) {
            System.out.println("\nFile not found: " + filename);
        } catch (Exception e) {
            System.out.println("\nError: " + e.getMessage());
        }
    }
}