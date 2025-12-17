public class Music extends Content implements Purchasable{
  private String singer;

  public Music(String title, int price, String singer) {
    super(title,price);
    this.singer = singer;
  }

  // Content 추상 메소드에 대한 오버라이딩
  @Override
  public void showInfo() {
    System.out.println(
        "[Music] Title: " + this.getTitle() + " / "
            + "Price: " + this.getPrice() + " / "
            + "Singer: " + this.singer
    );
  }

  // Purchasable 인터페이스에 대한 오버라이딩
  @Override
  public void buy() {
    System.out.println("[Music] " + this.title + " 구매 완료");
  }
}
