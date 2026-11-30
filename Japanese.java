public class Japanese extends Human implements Runner {
  public void speak() {
    System.out.println("こんにちは");
  }

  @Override public void run() {
    System.out.println("東京を走る");
  }
}
