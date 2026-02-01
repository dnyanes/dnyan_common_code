package org.example.java17features.switchstmt;

import org.example.java17features.sealedclasses.Circle;
import org.example.java17features.sealedclasses.Rectangle;
import org.example.java17features.sealedclasses.Square;

public class PatternMatchingSwitchCase {

    public static void getDetailsOfShape(Object object){

         switch (object){
            case Circle c -> System.out.println("radius of circle is : "+c.getRadius());
            case Rectangle r -> System.out.println("width :"+r.getWidth()+" and Height :"+r.getHeight());
            case Square s -> System.out.println("side of square is : "+s.getSide());
            case null -> System.out.println("object is null");
            default -> System.out.println("Invalid shape");
        }
    }

    public static void main(String[] args) {
        Circle circle = new Circle(5);
        getDetailsOfShape(circle);

        Rectangle rectangle = new Rectangle(3,6);
        getDetailsOfShape(rectangle);

        Square square = new Square(10);
        getDetailsOfShape(square);

        getDetailsOfShape(null);
    }
}
