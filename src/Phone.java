/**
 * Утас
 *
 * Утас нь бодит ертөнц дээрх объект юм. Утас нь загвар, өнгө,
 * цэнэгийн хувь, асаалттай эсэх гэсэн өгөгдөлтэй.
 *
 * Утас нь асах, унтрах, дуудлага хийх, цэнэглэх гэсэн үйлдлүүдтэй.
 */
public class Phone {
    private String model;
    private String color;
    private int battery;
    private boolean turnedOn;

    public Phone(String model, String color, int battery) {
        this.model = model;
        this.color = color;
        this.battery = battery;
        this.turnedOn = false;
    }

    public void turnOn() {
        turnedOn = true;
        System.out.println(model + " утас аслаа.");
    }

    public void turnOff() {
        turnedOn = false;
        System.out.println(model + " утас унтарлаа.");
    }

    public void call(String phoneNumber) {
        if (turnedOn && battery > 0) {
            System.out.println(phoneNumber + " дугаар руу залгаж байна.");
            battery = battery - 5;
        } else {
            System.out.println("Утас унтарсан эсвэл цэнэггүй байна.");
        }
    }

    public void charge(int amount) {
        battery = battery + amount;

        if (battery > 100) {
            battery = 100;
        }

        System.out.println("Утас цэнэглэгдлээ. Одоогийн цэнэг: " + battery + "%");
    }

    public void showInfo() {
        System.out.println("Загвар: " + model);
        System.out.println("Өнгө: " + color);
        System.out.println("Цэнэг: " + battery + "%");
        System.out.println("Асаалттай эсэх: " + turnedOn);
    }
}
