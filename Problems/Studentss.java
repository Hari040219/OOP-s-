package Problems;

class Student{
    int RollNo;
    String name;
    int marks;

    Student( String name , int Roll , int maa){
        this.name=name;
        this.RollNo=Roll;
        this.marks=maa;

    }

}


public class Studentss {
    public static void main(String[] args) {
        Student stud = new Student("Hari",22,99);

        System.out.println(stud.name);
        System.out.println(stud.marks);
        System.out.println(stud.RollNo);

    }
}
