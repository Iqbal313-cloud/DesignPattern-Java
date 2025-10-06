package Builder;

public class StoneHouseBuilder implements Builder {

  private House house;

  public StoneHouseBuilder() {
    reset();
  }

  @Override
  public void reset() {
    house = new House();
  }

  @Override
  public void buildWalls() {
    house.setWalls("Stone walls");
    System.out.println("Building stone walls");
  }

  @Override
  public void buildRoof() {
    house.setRoof("Stone roof");
    System.out.println("Building stone roof");
  }

  @Override
  public void buildInterior() {
    house.setInterior("Modern interior");
    System.out.println("Decorating modern interior");
  }

  public House getResult() {
    House result = house;
    reset();
    return result;
  }

}
