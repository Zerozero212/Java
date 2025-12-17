public class Book extends Content implements Purchasable,Rentable {
  private String author;
  private boolean rented = false;

  public Book(String title, int price, String author) {
    super(title, price);
    this.author = author;
  }

  // Content 추상메소드에 대한 오버라이딩
  @Override
  public void showInfo() {
    System.out.println(
        "[Book] Title: " + this.getTitle() + " / "
        + "Price: " + this.getPrice() + " / "
        + "Author: " + this.author
    );
  }

  // Purchasable 인터페이스에 대한 오버라이딩
  @Override
  public void buy() {
    System.out.println("[Book] " + this.title + " 구매 완료");
  }

  // Rentable 인터페이스에 대한 오버라이딩
  @Override
  public void rent() {
    if (this.rented) {
      System.out.println("이미 대여 중입니다.");
    } else {
      this.rented = true;
      System.out.println("[Book] " + getTitle() + " 대여 완료");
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
