package Bridge;

public class Circle extends Shape {

    private final int x;
    private final int y;
    private final int radious;

    public Circle(int x, int y, int radious, DrawAPI drawAPI) {
        super(drawAPI);
        this.x = x;
        this.y = y;
        this.radious = radious;
    }

    public void draw() {
        drawAPI.drawCircle(radious, x, y);
    }

}
