public class rectangle {
    double  length;
     double  width;

    rectangle(double length, double width ){
        this.length = length;
        this.width = width;
    }

public double calculateArea(){
   return length * width;
}
void  display(){
    System.out.println("length :" + length);
    System.out.println("width :" + width);
    System.out.println("sourface :" +  calculateArea());

}
}

void main(){
    rectangle R1 = new rectangle(12.5,56.8);
    R1.display();

}
