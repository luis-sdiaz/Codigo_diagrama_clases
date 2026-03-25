public class Square extends Rectangle {

    public Square() {
        super(1.0, 1.0);
    }

    public Square(double side) {
        super(side, side);
    }

    public Square(double side, String color, boolean filled) {
        super(side, side, color, filled);
    }

    public double getSide() {
        return getWidth();
    }

    public void setSide(double side) {
        super.setWidth(side);
        super.setLength(side);
    }

    @Override
    public void setWidth(double side) {
        super.setWidth(side);
        super.setLength(side);
    }

    @Override
    public void setLength(double side) {
        super.setWidth(side);
        super.setLength(side);
    }

    @Override
    public String toString()
    {
        return "CUADRADO\n" +
                "Color: " + getColor() + "\n" +
                "Relleno: " + isFilled() + "\n" +
                "Lado: " + this.getSide() + "\n" +
                "Area: " + this.getArea() + "\n" +
                "Perimetro: " + this.getPerimeter();
    }
}