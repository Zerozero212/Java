public class Movie extends Content implements Purchasable,Rentable {
  private int runningTime;
  private boolean rented = false;

  public Movie(String title, int price, int runningTime) {
    super(title,price);
    this.runningTime = runningTime;
  }

  // Content 추상메소드에 대한 오버라이딩
  @Override
  public void showInfo() {
    System.out.println(
        "[Movie] Title: " + this.getTitle() + " / "
            + "Price: " + this.getPrice() + " / "
            + "Running Time: " + this.runningTime + "min"
    );
  }

  // Purchasable 인터페이스에 대한 오버라이딩
  @Override
  public void buy() {
    System.out.println("[Movie] " + this.title + " 구매 완료");
  }

  // Rentable 인터페이스에 대한 오버라이딩
  @Override
  public void rent() {
    if (this.rented) {
      System.out.println("이미 대여 중입니다.");
    } else {
      this.rented = true;
      System.out.println("[Movie] " + getTitle() + " 대여 완료");
    }
  }

  @Override
  public void extendRent() {
    if (this.rented) {
      System.out.println("대여 기간 연장 완료");
    } else {
      System.out.println("대여 중인 상품이 아닙니다.");
    }
  }
}
