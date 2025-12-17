public abstract class Content {
  protected String title;
  protected int price;

  public Content(String title, int price) {
    this.title = title;
    setPrice(price);
  }

  // 추상메소드
  public abstract void showInfo();

  // 일반 메소드
  public String getTitle() {
    return this.title;
  }

  public void setTitle(String newTitle) {
    this.title = newTitle;
  }

  public int getPrice() {
    return this.price;
  }

  public void setPrice(int newPrice) {
    if (newPrice < 0) {
      throw new IllegalArgumentException("가격은 음수가 될 수 없습니다.");
    }
    this.price = newPrice;
  }
}
