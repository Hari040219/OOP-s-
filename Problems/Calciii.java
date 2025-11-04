package Problems;

class Calculator{
    int a;
    int b;
    int select;

    void addition(int a , int b){
        System.out.println("The sum is " +(a+b));
    }
    void subtraction(int a , int b){
        System.out.println(a-b);
    }

    void multiplicatio (int a , int b){
        System.out.println(a*b);
    }

    void division(int a , int b){
       if(b!=0){
        System.out.println(a/b);
       }
       else{
        System.out.println("Division by zero is not possible here broii");
       }
    }



}



public class Calciii {
    public static void main(String[] args) {
        Calculator cal = new Calculator();

        cal.addition(10, 5);
        cal.division(23, 5);
        cal.multiplicatio(10, 9);
        cal.subtraction(3, 9);

    }
}
