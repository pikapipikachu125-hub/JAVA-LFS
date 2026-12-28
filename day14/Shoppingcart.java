
package day14;

class ShoppingCart {

    String productName;
    int price;
    int quantity;

    // Parameterized Constructor
    public ShoppingCart(String productName, int price, int quantity) {

        this.productName = productName;
        this.price = price;
        this.quantity = quantity;
    }

    // Calculate Product Amount
    int calculateAmount() {
        return price * quantity;
    }

    // Display Product Details
    void display() {

        System.out.println(productName +
                " - " + calculateAmount());
    }
}

public class shoppingcart {

    public static void main(String[] args) {

        ShoppingCart s1 = new ShoppingCart("Mouse", 500, 2);

        ShoppingCart s2 = new ShoppingCart("Keyboard", 1000, 2);

        ShoppingCart s3 = new ShoppingCart("Headphone", 1500, 2);

        // Store Objects in Array
        ShoppingCart[] products = {s1, s2, s3};

        int total = 0;

        // Calculate Combined Purchase Amount
        for (ShoppingCart s : products) {

            s.display();

            total = total + s.calculateAmount();
        }

        double discount = 0;

        // Discount Calculation
        if (total < 1000) {
            discount = 0;
        }
        else if (total < 3000) {
            discount = total * 0.05;
        }
        else if (total < 5000) {
            discount = total * 0.10;
        }
        else {
            discount = total * 0.15;
        }

        double finalAmount = total - discount;

        System.out.println("\nTotal Purchase: " + total);
        System.out.println("Discount: " + discount);
        System.out.println("Final Amount: " + finalAmount);
    }
}
