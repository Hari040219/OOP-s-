class Cars{
    String name;
    int price;
    String color;
    private int seat;


    public void fuel(){
        System.out.println("Cars run on petrol or diesel");
    }

    public void typre(){
        System.out.println("cars usually use MRF tyres");
    }

    Cars(int seat){
        this.seat=seat;
    }

    public int getSeat(){
        return this.seat;
    }
}

class BMW extends Cars{
    public void fuel(){
        System.out.println("BMW runs on Diesel ");
    }

    BMW(){
        super(2);
    }
}

public class Inheritance{
    public static void main(String[] args) {
        Cars cars = new Cars(4);
        BMW bmw = new BMW();
        cars.fuel();
        bmw.fuel();
        System.out.println(bmw.getSeat());
    }
}