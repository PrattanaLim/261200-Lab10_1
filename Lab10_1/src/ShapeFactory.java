public class ShapeFactory {
    public static final int TYPE_CIRCLE = 0;
    public static final int TYPE_TRIANGLE = 1;
    public static final int TYPE_ELLIPSE = 2;

    public static int c_Shape = 0;
    public static int c_Circle = 0;
    public static int c_Triangle = 0;
    public static int c_Ellipse = 0;

    public static Shape getShape(int shapeType) {
//  รับค่า MagicNumber(ใช้ตัวเลขแทนความหมาย) เข้าและทำการ return Shape ออกไป
        if (c_Shape < 5) {
//      ---------------------------------------------------
            if (shapeType == TYPE_CIRCLE) {
                if (c_Circle < 2) {
                    c_Circle++;
                    c_Shape++;
                    return new Circle();
                }
                else {
                    System.out.println("Circle is Overload");
                }
            }
//      ---------------------------------------------------
            else if (shapeType == TYPE_TRIANGLE) {
                if (c_Triangle < 2) {
                    c_Triangle++;
                    c_Shape++;
                    return new Triangle();
                }
                else {
                    System.out.println("Triangle is Overload");
                }
            }
//      ---------------------------------------------------
            else if (shapeType == TYPE_ELLIPSE) {
                if (c_Ellipse < 2) {
                    c_Ellipse++;
                    c_Shape++;
                    return new Ellipse();
                }
                else {
                    System.out.println("Ellipse is Overload");
                }
            }
//      ---------------------------------------------------
        }
        else {

            System.out.println("Shape is Overloading");
        }
        return new Shape() {
            @Override
            public void draw() {
            }
        };

    }
}