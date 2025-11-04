package Problems.LEVEL3;

class Animals{
    String AnimalName;
    String Territory;

    void makeSound(){
        System.out.println("The animal always has a sound to make...");
    }
}

class Dog extends Animals{
    @Override
    void makeSound() {
        // TODO Auto-generated method stub
        System.out.println("Bark Bark");
    }
}
public class Animal {
    public static void main(String[] args) {
        Dog dog = new Dog();
        dog.makeSound();
    }
}
