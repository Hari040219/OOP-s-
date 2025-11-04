class ConCon{
    String name;
    int age;

    ConCon(String newName){
        this.name =newName;
    }
}


public class Constructors {
    public static void main(String[] args) {
        ConCon hari = new ConCon("Hari Prasad");
        System.out.println(hari.name);
    }
}
