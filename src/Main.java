import java.util.ArrayList;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
  public static void main(String[] args) {
    ArrayList<Content> contents = new ArrayList<>();

    // Practice 1
//    contents.add(new Book("해리포터",12000,"J.K. Rowling"));
//    contents.add(new Movie("인셉션",15000,148));
//    contents.add(new Music("Dynamite", 2000, "BTS"));

//     showInfo(), 구매 기능, 대여 기능 테스트
//    for(Content c: contents) {
//      c.showInfo();
//      if (c instanceof Purchasable) {
//        ((Purchasable)c).buy();
//      }
//
//      if (c instanceof Rentable) {
//        ((Rentable)c).rent();
//        ((Rentable)c).extendRent();
//      }
//    }
    Scanner sc = new Scanner(System.in);

    // Practice 2
    while (true) {
      System.out.println("=== 콘텐츠 추가 ===");
      System.out.println("1. Book");
      System.out.println("2. Movie");
      System.out.println("3. Music");
      System.out.println("0. 종료");
      System.out.print("선택: ");
      String input = sc.next();

      int selection;
      try {
        selection = Integer.parseInt(input);
      } catch (NumberFormatException e) {
        System.out.println("숫자만 입력해주세요.\n");
        continue;
      }

      if (selection == 0) {
        break;
      } else if (selection < 1 || selection > 3) {
        System.out.println("잘못된 입력입니다. 다시 입력해주세요.\n");
        continue;
      }

      System.out.print("제목: ");
      String title = sc.next();

      System.out.print("가격: ");
      int price = sc.nextInt();

      Content newContent = null;

      try {
        switch (selection) {
          case 1: // Book
            System.out.print("저자: ");
            String author = sc.next();
            newContent = new Book(title, price, author);
            break;
          case 2: // Movie
            System.out.print("상영 시간(분): ");
            int runningTime = sc.nextInt();
            newContent = new Movie(title, price, runningTime);
            break;
          case 3: // Music
            System.out.print("아티스트: ");
            String artist = sc.next();
            newContent = new Music(title, price, artist);
            break;
        }
        contents.add(newContent);

      } catch (IllegalArgumentException e) {
        System.out.println(e.getMessage() + "\n");
      }
    }

    System.out.println("=== 콘텐츠 목록 ===");
    for (Content c: contents) {
      c.showInfo();
    }

    // Practice 3
    while (true) {
      System.out.println("=== 구매 / 대여 ===");
      System.out.println("1. Book");
      System.out.println("2. Movie");
      System.out.println("3. Music");
      System.out.println("0. 종료");
      System.out.print("선택: ");
      int input = sc.nextInt();
      if (input == 0) {
        break;
      }

      System.out.print("제목 입력: ");
      String title = sc.next();

      int targetIdx=0;

      for (int i=0; i<contents.size(); i++) {
        if (contents.get(i).title.equals(title)) {
          targetIdx = i;
          break;
        }
      }

      System.out.println("1. 구매");
      System.out.println("2. 대여");
      System.out.println("3. 대여 기간 연장");
      System.out.print("선택: ");
      int input2 = sc.nextInt();

      try {
        switch (input2) {
          case 1: // 구매
            if (input == 1) {
              ((Book)contents.get(targetIdx)).buy();
            } else if (input == 2) {
              ((Movie)contents.get(targetIdx)).buy();
            } else {
              ((Music)contents.get(targetIdx)).buy();
            }
            break;
          case 2: // 대여
            if (input == 1) {
              ((Book)contents.get(targetIdx)).rent();
            } else if (input == 2) {
              ((Movie)contents.get(targetIdx)).rent();
            } else {
              System.out.println("대여할 수 없는 콘텐츠입니다.");
            }
            break;
          case 3: // Music
            if (input == 1) {
              ((Book)contents.get(targetIdx)).extendRent();
            } else if (input == 2) {
              ((Movie)contents.get(targetIdx)).extendRent();
            } else {
              System.out.println("대여할 수 없는 콘텐츠입니다.");
            }
            break;
        }

      } catch (IllegalArgumentException e) {
        System.out.println(e.getMessage() + "\n");
      }
    }
  }
}