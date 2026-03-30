class Rectangle {

    int length;
    int width;

    Rectangle() {
        length = 1;
        width = 1;
    }

    Rectangle(int side) {
        length = side;
        width = side;
    }

    Rectangle(int length, int width) {
        this.length = length;
        this.width = width;
    }

    void display() {
        System.out.println("Length: " + length + ", Width: " + width);
    }
}

public class RectangleConstructorOverloading {
    public static void main(String[] args) {

        Rectangle r1 = new Rectangle();

        Rectangle r2 = new Rectangle(5);

        Rectangle r3 = new Rectangle(10, 20);

        r1.display();
        r2.display();
        r3.display();
    }
}
