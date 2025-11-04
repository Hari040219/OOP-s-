class getSet{
    private String name;
    int age;


   void setName(String name){
        this.name=name;
    }

    String getName(){
        return this.name;
    }

    void setAge(int age){
        this.age= age;
    }

    int getAge(){
        return this.age;
    }
}


public class GetterSetter {
    public static void main(String args[]){
        getSet hari = new getSet();
        hari.setName("hari prasad");
        System.out.println(hari.getName());

        hari.setAge(22);
        System.out.println(hari.getAge());
    }
}
