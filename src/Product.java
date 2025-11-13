public class product {
    int id;
    String name;
    double price;

    product(int id, String name, double price){
        this.id = id;
        this.name = name;
        this.price = price;
    }
      void displayProduct(){
          System.out.println("id :" + id);
          System.out.println("name :" + name);
          System.out.println("price :" + price);
      }
}

void main(){
    product P1 = new product(132, "jkl",2345.6);
    P1.displayProduct();
}
