import java.util.LinkedList;
import java.util.List;

public class App {
    public static void main(String[] args) throws Exception {
        // System.out.println("Hello, World!");

        List<Product> products = new LinkedList<Product>(
            List.of(
                new Product("Felpa", 20),
                new Product("T-shirt", 15),
                new Product("Maglione", 40),
                new Product("Scarpe", 86),
                new Product("Cappello", 14)
            )
        );

        List<Product> products2 = new LinkedList<>();

        for (Product product : products) {
            if (product.getPrice()> 20){
                products2.add(product);
            }
        }

        System.out.println("Lista di tutti i prodotti:");
        for (Product product : products) {
            System.out.println(product.getName() + " " + product.getPrice()); 
        }
        
       System.out.println("Prodotti nella seconda lista (Prezzo > 20)");
        for (Product product : products2) {
            System.out.println(product.getName() + " " + product.getPrice()); 
        }
        
    }
}
