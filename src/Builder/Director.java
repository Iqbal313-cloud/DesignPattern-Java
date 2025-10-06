package Builder;

public class Director {

  private Builder builder;

  public Director(Builder builder) {
    this.builder = builder;

  }

  public void changeBuilder(Builder builder) {
    this.builder = builder;
  }

  public void constructSimpleHouse() {
    builder.reset();
    builder.buildWalls();
  }

  public void constructFullHouse() {
    builder.reset();
    builder.buildWalls();
    builder.buildRoof();
    builder.buildInterior();
  }

}
