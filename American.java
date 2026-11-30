public class American extends Human implements Runner {
  public void speak() {
    System.out.println("Hello");
  }

  @Override public void run() {
    System.out.println("ニューヨークを走る");
  }
}
