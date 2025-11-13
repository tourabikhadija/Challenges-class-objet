public class Car {
    String brand;
   int model;
   int year;

   Car(){
        brand = "Unknown";
        model = 0;
        year = 0;
    }
        void displayInfo(){
            System.out.println("brand :" + brand);
            System.out.println("model :" + model);
            System.out.println("year :" + year);

}
}

