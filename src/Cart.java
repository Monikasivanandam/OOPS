import java.util.ArrayList;
import java.util.List;

public class Cart {

    List<Product> prod=new ArrayList<>();

    public List<Product> getProducts(){
        return prod;
    }

    void addProducts(Product p){
        prod.add(p);
        System.out.println("Added to cart");

    }

    void showCart(){
        for(Product p:prod) {
            System.out.println(p.getName());
        }
    }
    double total=0;
    void calculateTotal(){
        for(Product p:prod) {
            total=total+p.getPrice();

        }
        System.out.println("Total:"+total);
    }

    
}
