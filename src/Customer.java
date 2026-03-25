public class Customer {
    private String name1;

    public Customer(String name1) {
        this.name1 = name1;
    }

    public Customer() {
    }

    void viewProduct(Product p){
        System.out.println(getName1()+" "+"is viewing"+" "+p.getName());
    }

    public String getName1() {
        return name1;
    }

    public void setName1(String name1) {
        this.name1 = name1;
    }


}
