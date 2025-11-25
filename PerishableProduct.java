public class PerishableProduct extends product {
        private String expiryDate;

        // These are the constructors we made
        public PerishableProduct(String productId, String productName, double price, int quantity, String expiryDate) {
            super(productId, productName, price, quantity);
            this.expiryDate = expiryDate;
        }

        // These are the getters we made for expiry date
        public String getExpiryDate() {
            return expiryDate;
        }

        // These are the setters we made for expiry date
        public void setExpiryDate(String expiryDate) {
            this.expiryDate = expiryDate;
        }

        // Here we override displayProductInfo()
        @Override
        public void displayProductInfo() {
            super.displayProductInfo();
            System.out.println("Expiry Date: " + expiryDate);
        }
    }