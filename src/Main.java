//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {


        Product product=new Product(1,"Laptop",100);
        Product product1=new Product(2,"Mac",200);
        Product product2=new Product(3,"Iphone",300);
        product.display();

        Customer customer=new Customer("Monika");
        customer.viewProduct(product);

        Cart cart=new Cart();
       //Added
        cart.addProducts(product);
        cart.addProducts(product1);
        cart.addProducts(product2);

        //display name of product
        cart.showCart();

        //calculate total
        cart.calculateTotal();

        //placed order
        Order order=new Order(cart);
        order.placeOrder();

       //Payment
        double total = 0;
        for(Product p : cart.getProducts()){
            total += p.getPrice();
        }

        payment paymt = new payment();
        paymt.pay(total);

    }
    }
