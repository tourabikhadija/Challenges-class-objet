//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class student {
    String name;
    int age ;
    char grade;


   student(String name, int age, char grade){
       this.name = name;
       this.age = age;
       this.grade= grade;
   }

  void displayInfo(){
       System.out.println("name :" + name);
       System.out.println("age :" + age);
       System.out.println("grade : " + grade);
   }
}



void main(){
    student S1 = new student("salma", 20,'A');
    S1.displayInfo();

}



