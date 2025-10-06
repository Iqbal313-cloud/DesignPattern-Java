package Builder;

public class Client {
  public static void main(String[] args) {

    System.out.println("---- Wooden House ----");
    WoodenHouseBuilder woodenBuilder = new WoodenHouseBuilder();
    Director director = new Director(woodenBuilder);

    director.constructSimpleHouse();
    House simpleWoodHouse = woodenBuilder.getResult();
    System.out.println("Result: " + simpleWoodHouse);

    director.constructFullHouse();
    House fullWoodHouse = woodenBuilder.getResult();
    System.out.println("Result: " + fullWoodHouse);

    System.out.println("\n---- Stone House ----");
    StoneHouseBuilder stoneBuilder = new StoneHouseBuilder();
    director.changeBuilder(stoneBuilder);

    director.constructSimpleHouse();
    House simpleStoneHouse = stoneBuilder.getResult();
    System.out.println("Result: " + simpleStoneHouse);

    director.constructFullHouse();
    House fullStoneHouse = stoneBuilder.getResult();
    System.out.println("Result: " + fullStoneHouse);

  }

}
