public class Main {
  public static void main(String[] args) {
    Human jp = new Japanese();
    Human am = new American();
    jp.speak();
    am.speak();

    Japanese jp2 = new Japanese();
    American am2 = new American();
    jp2.run();
    am2.run();
  }
}
