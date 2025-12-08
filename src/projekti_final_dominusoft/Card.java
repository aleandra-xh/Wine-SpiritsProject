
package projekti_final_dominusoft;

import java.util.ArrayList;

public class Card {
    private static Card card;
    private ArrayList<Product> products;

    private Card() {
        products = new ArrayList<>();
    }

    public static Card getInstance() {
        if (card == null) {
            card = new Card();
        }
        return card;
    }

    public void addProduct(Product product) {
        products.add(product);
    }

    public void removeProduct(Product product) {
        products.remove(product);
    }

    public void clearCart() {
        products.clear();
    }

    public double getTotalPrice() {
        double total = 0;
        for (Product p : products) {
            total += p.getCmimi();
        }
        return total;
    }

    public ArrayList<Product> getProducts() {
        return products;
    }

    public void listProducts() {
        if (products.isEmpty()) {
            System.out.println("Karta juaj eshte bosh.");
        } else {
            System.out.println("Produktet ne karten tuaj:");
            for (Product p : products) {
                System.out.println(p.getemri() + " - " + p.getCmimi() + " €");
            }
        }
    }
}