

package Problems.LEVEL2;

class Rectangle {
    int length;
    int breadth;

    Rectangle(){
        this.length=0;
        this.breadth=0;
    }

    Rectangle(int len , int bre){
        this.length = len;
        this.breadth = bre;
    }

    void Area(){
        System.out.println(length*breadth);
    }

    
}
public class Rect {
    public static void main(String[] args) {
        Rectangle rectangle = new Rectangle();
        Rectangle rectangle2 = new Rectangle(5 , 6);
        

        rectangle.Area();
        rectangle2.Area();
    }
}
