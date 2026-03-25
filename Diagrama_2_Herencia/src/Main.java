public class Main {

    public static void main(String[] args) {

        Shape myShape = new Shape();
        System.out.println(myShape);
        System.out.println();

        Circle myCircle = new Circle(5.0, "Azul", true);
        System.out.println(myCircle);
        System.out.println();

        Rectangle myRectangle = new Rectangle(4.0, 6.0, "Verde", false);
        System.out.println(myRectangle);
        System.out.println();

        Square mySquare = new Square(3.0, "Rojo", true);
        System.out.println(mySquare);
        System.out.println();
    }
}