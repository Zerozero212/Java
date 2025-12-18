# 📚 Java Content Management System (콘텐츠 관리 시스템)

자바의 **객체지향 프로그래밍(OOP)** 개념을 활용하여 도서, 영화, 음악 등의 멀티미디어 콘텐츠를 관리하는 콘솔 애플리케이션입니다. 상속, 다형성, 인터페이스, 그리고 예외 처리를 중점적으로 구현했습니다.

## 🛠 사용 기술 (Tech Stack)
* **Language:** Java
* **IDE:** IntelliJ IDEA
* **Key Concepts:** Inheritance, Polymorphism, Interface, Exception Handling, ArrayList

## 📂 클래스 구조 (Class Structure)

### 1. 상속 관계 (Inheritance)
모든 콘텐츠의 공통 속성(제목, 가격)을 부모 클래스로 추상화하여 중복을 제거했습니다.
* **`Content` (Abstract Class):** `title`, `price` 필드 및 공통 메서드(`showInfo`, `setPrice`) 정의
    * **`Book`:** `author`(저자) 필드 추가
    * **`Movie`:** `runningTime`(상영 시간) 필드 추가
    * **`Music`:** `artist`(아티스트) 필드 추가

### 2. 인터페이스 (Interface)
콘텐츠별로 수행 가능한 기능을 정의하고 구현했습니다.
* **`Purchasable`:** 구매 기능 (`buy`)
* **`Rentable`:** 대여 기능 (`rent`)

## ✨ 주요 기능 (Key Features)

### 1. 콘텐츠 등록 및 관리 (`ArrayList`)
* **동적 배열 사용:** `ArrayList<Content>`를 사용하여 콘텐츠 개수에 제한 없이 데이터를 추가하고 관리합니다.
* **다형성 활용:** 모든 자식 객체(`Book`, `Movie`, `Music`)를 부모 타입인 `Content` 리스트 하나로 통합 관리합니다.

### 2. 데이터 무결성 검증 (Validation)
* **생성자 검증:** 객체 생성 시점에 `setPrice()`를 호출하여 유효하지 않은 데이터 생성을 원천 차단합니다.
* **예외 던지기 (`throw`):** 가격이 음수일 경우 `IllegalArgumentException`을 발생시켜 잘못된 값 저장을 방지합니다.

### 3. 견고한 예외 처리 (Exception Handling)
* **입력 오류 방지:** 사용자 입력 시 숫자가 아닌 값을 넣었을 때 (`InputMismatchException` 등), `try-catch`로 처리하여 프로그램이 비정상 종료되지 않도록 구현했습니다.

### 4. 코드 최적화 (Refactoring)
* 중복되는 입력 로직(제목, 가격 등)을 공통화하고, `switch` 문을 활용하여 가독성과 유지보수성을 높였습니다.

## 📝 코드 예시 (Code Snippet)

```java
// 다형성을 활용한 타입 검사 및 형변환
for (Content c : contents) {
    c.showInfo();
    // 인터페이스 구현 여부 확인
    if (c instanceof Purchasable) {
        ((Purchasable) c).buy(); // 다운캐스팅 후 기능 실행
    }
}
