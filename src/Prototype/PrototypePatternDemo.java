package Prototype;

public class PrototypePatternDemo {
  public static void main(String[] args) {
    ShapeCache.loadCache();

    Shape clonedShape = (Shape) ShapeCache.getShape("1");
    System.out.println("Shape : " + clonedShape.getType());

    Shape clonedShape2 = (Shape) ShapeCache.getShape("2");
    System.out.println("Shape : " + clonedShape2.getType());

    Shape clonedShape3 = (Shape) ShapeCache.getShape("3");
    System.out.println("Shape : " + clonedShape3.getType());
  }

}
/*
 * // Shape.java (Abstract Class)
 * public abstract class Shape implements Cloneable {
 * private String id;
 * protected String type;
 * 
 * abstract void draw();
 * 
 * public String getType() { return type; }
 * public String getId() { return id; }
 * public void setId(String id) { this.id = id; }
 * public void setType(String type) { this.type = type; }
 * 
 * public Object clone() {
 * Object clone = null;
 * try {
 * clone = super.clone(); // Object ক্লাসের clone() মেথড কল
 * } catch (CloneNotSupportedException e) {
 * e.printStackTrace();
 * }
 * return clone;
 * }
 * }
 * 
 * // Circle.java
 * class Circle extends Shape {
 * public Circle() { setType("Circle"); }
 * 
 * @Override
 * void draw() { System.out.println("Drawing Circle"); }
 * }
 * 
 * // Demo.java
 * public class Demo {
 * public static void main(String[] args) {
 * Circle c1 = new Circle();
 * c1.setId("1");
 * 
 * // c1 থেকে clone তৈরি করা
 * Circle c2 = (Circle) c1.clone();
 * 
 * System.out.println("c1 ID: " + c1.getId() + ", Type: " + c1.getType());
 * System.out.println("c2 ID: " + c2.getId() + ", Type: " + c2.getType());
 * 
 * // c2 এর ID পরিবর্তন করলে c1 তে প্রভাব হবে না
 * c2.setId("2");
 * System.out.println("\nAfter changing c2 ID:");
 * System.out.println("c1 ID: " + c1.getId()); // 1
 * System.out.println("c2 ID: " + c2.getId()); // 2
 * }
 * }
 */