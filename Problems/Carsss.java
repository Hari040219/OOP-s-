package Problems;

class Car{
    String Model;
    int Price;
    String Brand;
}



public class Carsss {
    public static void main(String[] args) {
        Car car = new Car();
        car.Brand="Mercedes AMG";
        car.Model="AMG";
        car.Price=30000000;

        System.out.println(car.Brand);
        System.out.println(car.Price);
        System.out.println(car.Model);

    }
}
