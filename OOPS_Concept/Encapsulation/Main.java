public class Main {
    public static void main(String[] args) {

        Mobile m = new Mobile("Samsung");

        m.chargeBattery(30);
        m.useBattery(40);
        m.useBattery(50);

        System.out.println("Brand: " + m.getBrand());
        System.out.println("Battery Level: " + m.getBatteryLevel() + "%");
    }
}