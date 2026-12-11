public class AreaCalculator {

    // Square
    int calculateArea(int side) {
        return side * side;
    }

    // Rectangle
    int calculateArea(int length, int breadth) {
        return length * breadth;
    }

    // Circle
    double calculateArea(double radius) {
        return Math.PI * radius * radius;
    }
}