//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
    // to see how IntelliJ IDEA suggests fixing it.

        Shape s1 = new Shape();
        System.out.println("Shape object UML number 1");
        System.out.println("The color: "+s1.getColor());
        System.out.println("is filled? "+s1.isFilled());
        System.out.println(s1.toString());
        System.out.println();


        Shape s2 = new Shape();
        System.out.println("object 2");
        s2.setColor("Blue");
        s2.setFilled(false);
        System.out.println(s2.toString());
        System.out.println();

        Shape s3 = new Shape("red",true);
        System.out.println("object 3");
        System.out.println(s3.toString());
        System.out.println();

        // end shape test

        // start circle test

        Circle c1 = new Circle(2,"blue",true);
        System.out.println("Circle object UML number 1");
        System.out.println("The radius = "+c1.getRadius());
        System.out.println("The color "+c1.getColor());
        System.out.println(c1.isFilled());
        System.out.println(c1.toString());
        System.out.println();

        Circle c2 = new Circle(6);
        System.out.println("object number 2 circle");
        System.out.println("The area = " + c2.getArea());
        System.out.println("The perimeter = "+ c2.getPerimeter());
        System.out.println();
        // end circle test





        Rectangle r1 = new Rectangle(2.0, 2,"blue",false);

        System.out.println("object Rectangle");
        System.out.println("The area = "+r1.getArea());
        System.out.println("The width = " + r1.getWidth());
        System.out.println("The length = " + r1.getLength());
        System.out.println("The perimeter = "+ r1.getPerimeter());
        System.out.println(r1.toString());
        System.out.println();




        Square sq1 = new Square();
        System.out.println("Object square");
        System.out.println("The side = " + sq1.getSide());
        System.out.println(sq1.toString());


}
