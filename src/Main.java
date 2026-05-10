public class Main {
    public static void main(String[] args) {
        Phone myPhone = new Phone("Samsung A15", "Хар", 70);

        myPhone.showInfo();
        myPhone.turnOn();
        myPhone.call("99112233");
        myPhone.charge(20);
        myPhone.turnOff();
    }
}
