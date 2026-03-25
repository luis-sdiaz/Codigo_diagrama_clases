public class Main {

    public static void main(String[] args) {

        Animal myAnimal = new Animal("Animalito");
        System.out.println(myAnimal);
        System.out.println();

        Mammal myMammal = new Mammal("Mamifero");
        System.out.println(myMammal);
        System.out.println();

        Cat myCat = new Cat("Michi");
        System.out.println(myCat);
        myCat.greets();
        System.out.println();

        Dog myDog1 = new Dog("Firulais");
        Dog myDog2 = new Dog("Max");

        System.out.println(myDog1);
        myDog1.greets();
        myDog1.greets(myDog2);
        System.out.println();
    }
}
