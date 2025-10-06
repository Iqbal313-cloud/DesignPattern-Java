package Builder;

public class WoodenHouseBuilder implements Builder {

  private House house;

  public WoodenHouseBuilder() {
    reset();
  }

  @Override
  public void reset() {
    house = new House();
  }

  @Override
  public void buildWalls() {
    house.setWalls("Wooden walls");
    System.out.println("Building wooden walls");
  }

  @Override
  public void buildRoof() {
    house.setRoof("Wooden roof");
    System.out.println("Building wooden roof");
  }

  @Override
  public void buildInterior() {
    house.setInterior("Wooden interior");
    System.out.println("Decorating wooden interior");
  }

  public House getResult() {
    House result = house;
    reset();
    return result;
  }

}
