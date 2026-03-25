public class Order {

   private Cart cart;

   public Order(Cart cart){
     this.cart=cart;
}

    void placeOrder(){
        System.out.println("order placed successfully");
        cart.showCart();
    }
}
