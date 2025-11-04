class Vehicle{
    String name;
    int price;

    void milage(int km){
        System.out.println("The vehile has ran " +  km + "kms");
    }

    void run(){
        System.out.println("All vehicels run on fuels");
    }

    void color(String color){
        System.out.println("The " + name + " color is :" + color);
    }
}


public class Methods{
    public static void main(String[] args) {
        Vehicle bike = new Vehicle();
        bike.name="Apache";
         System.out.println();
        bike.price=220000;
        bike.milage(20);
        bike.run();
        bike.color("pink");
    }
}