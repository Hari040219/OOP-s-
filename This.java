class Human{
    int age;
    String name;


    void speak(String name){
        System.out.println(this.name);
    }
    void walk(String name){
        System.out.println(name+" is walking ");
    }

}


public class This{
    public static void main(String[] args) {
        Human hari = new Human();
        Human batman = new Human();

        hari.age=23;
        hari.name="Hari Prasad ";
        batman.age=25;
        batman.name="Batman ";

        batman.speak("ayoo ");
        hari.speak("harii");
       hari.walk("hari");

        
    }
}