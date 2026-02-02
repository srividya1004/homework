class ElectronicDevice {
    String brand;

    void powerOn() {
        System.out.println("Device powered on");
    }
}

class Laptop extends ElectronicDevice {
    int ramSize;

    void display() {
        System.out.println("Brand: " + brand);
        System.out.println("RAM: " + ramSize + "GB");
    }
}
class code27
{

    public static void main(String[] args) {
        Laptop l = new Laptop();
        l.brand = "HP";
        l.ramSize = 16;
        l.powerOn();
        l.display();
    }
}



