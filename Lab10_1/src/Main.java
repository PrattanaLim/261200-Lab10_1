public class Main{
    public static void main(String[] args){
        Shape shape1 = ShapeFactory.getShape(ShapeFactory.TYPE_CIRCLE);
        shape1.draw();
        Shape shape2 = ShapeFactory.getShape(ShapeFactory.TYPE_CIRCLE);
        shape2.draw();
        Shape shape3 = ShapeFactory.getShape(ShapeFactory.TYPE_TRIANGLE);
        shape3.draw();
        Shape shape4 = ShapeFactory.getShape(ShapeFactory.TYPE_ELLIPSE);
        shape4.draw();
        Shape shape5 = ShapeFactory.getShape(ShapeFactory.TYPE_ELLIPSE);
        shape5.draw();
        Shape shape6 = ShapeFactory.getShape(ShapeFactory.TYPE_ELLIPSE);
        shape6.draw();

        System.out.println("Shape : " + ShapeFactory.c_Shape);
        System.out.println("Circle : " + ShapeFactory.c_Circle);
        System.out.println("Triangle : " + ShapeFactory.c_Triangle);
        System.out.println("Ellipse : " + ShapeFactory.c_Ellipse);
    }
}
