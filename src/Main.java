import java.sql.SQLOutput;

public class Main {
    public static void main(String[] args) {

        Person myPerson = new Person("Luis", "Pasto");
        System.out.println("==========PERSONA=============");
        System.out.println(myPerson);

        Student myStudent = new Student("Sebastian", "Cali", "Ingenieria de software", 4, 3000000);
        System.out.println("==========ESTUDIANTE===========");
        System.out.println(myStudent);

        Staff myStaff = new Staff("Sam", "Bogota", "Universidad Coope",400000);
        System.out.println("=============STAFF==============");
        System.out.println(myStaff);
    }
}
