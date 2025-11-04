package Problems.LEVEL3;

class Shape{
    void draw(){
        System.out.println("Every stucture has it's own shapes");
    }
}
class Circle extends Shape{
    void draw(){
        System.out.println("The shape is Circle ...");
    }
}
class Square extends Shape{
    void draw(){
        System.out.println("The shape is Square");
    }
}

public class Shapess {
    public static void main(String[] args) {
        Circle circle = new Circle();
        Square square = new Square();
        square.draw();
        circle.draw();

    }
}
