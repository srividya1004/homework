class Appliance {
    int powerRating;

    void turnOn() {
        System.out.println("Appliance turned on");
    }
}

class WashingMachine extends Appliance {
    void washClothes() {
        System.out.println("Washing clothes");
    }
}
class code30
{

    public static void main(String[] args) {
        WashingMachine wm = new WashingMachine();
        wm.powerRating = 2000;
        wm.turnOn();
        wm.washClothes();
    }
}
