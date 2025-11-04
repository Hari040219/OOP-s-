package Problems.LEVEL4;

class Person{
    private int age;
    private String name;

    void setName(String name){
        this.name = name;

    }

    void setAge(int Age){
        this.age = Age;
    }
    String getName(){
        return this.name;
    }
    
    int getAge(){
        return this.age;
    }
}


public class Getset{
    public static void main(String[] args) {
        Person hari = new Person();
        hari.setName("Hari Prasad : ");
        hari.setAge(22);
        System.out.println(hari.getName());
        System.out.println(hari.getAge());
    }
}