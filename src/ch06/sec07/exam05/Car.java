package ch06.sec07.exam05;

public class Car {
    String company = "현대자동차";
    String model;
    String color;
    int maxSpeed;

    // 생성자들
    Car(String model) {
        // 2번째 생성자 호출
        this(model, "은색", 250);
    }

    Car(String model, String color) {
        // 3번째 생성자 호출
        this(model, color, 250);
    }

    Car(String model, String color, int maxSpeed) {
        this.model = model;
        this.color = color;
        this.maxSpeed = maxSpeed;
    }
}
