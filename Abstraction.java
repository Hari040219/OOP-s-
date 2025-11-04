abstract class Bike{ // by making this as abstract we cannot implement this directly in our main function
    int price;
    abstract  void Start();

}

class Hyabusa extends Bike{

    void  Start(){
        System.out.println(" The bike has Started ");
    }
}


public class Abstraction {
    public static void main(String[] args) {
        Hyabusa hb = new Hyabusa();
        hb.price=2200000;
        hb.Start();
    }
}
