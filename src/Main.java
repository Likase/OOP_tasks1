public class Main {
    public static void main(String[] args) {
        Circle circle = new Circle(12);
        Square square = new Square(10);
        Triangle triangle = new Triangle(6, 8);

        System.out.println("The area of the circle is " + circle.calculateArea());
        System.out.println("The area of the square is " + square.calculateArea());
        System.out.println("The area of the triangle is " + triangle.calculateArea());
    }
}
