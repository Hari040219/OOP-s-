package Problems.LEVEL4;

class MathOperation{
    int a;
    int b;
    int c;

    int add(int a , int b){
        return a+b;
    }
    double add(double a, double b){
        return a+b;
    }

    int add(int a , int b , int c){
        return a+b+c;
    }
    
}

public class Math {
    public static void main(String[] args) {
        MathOperation math = new MathOperation();

        System.out.println(math.add(3,5));
                System.out.println(math.add(3.2, 5.8));   
        System.out.println(math.add(2, 4, 6)); 
    }
}

