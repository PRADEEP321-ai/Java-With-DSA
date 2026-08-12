class Mobile {
    private String brand;
    private int batteryLevel;

    public Mobile(String brand) {
        this.brand = brand;
        this.batteryLevel = 50; // default battery
    }

    public void chargeBattery(int charge) {
        if (batteryLevel + charge <= 100) {
            batteryLevel += charge;
            System.out.println("Battery charged by " + charge + "%");
        } else {
            batteryLevel = 100;
            System.out.println("Battery is fully charged");
        }
    }

    public void useBattery(int usage) {
        if (usage <= batteryLevel) {
            batteryLevel -= usage;
            System.out.println("Battery used: " + usage + "%");
        } else {
            System.out.println("Battery too low!");
        }
    }

    public int getBatteryLevel() {
        return batteryLevel;
    }

    public String getBrand() {
        return brand;
    }
}


