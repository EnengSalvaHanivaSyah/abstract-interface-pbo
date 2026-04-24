public class LaptopUser {
    private Laptop deviceLaptop;

    public LaptopUser(Laptop deviceLaptop) {
        this.deviceLaptop = deviceLaptop;
    }

    public void turnOnLaptop(){
        this.deviceLaptop.powerOn();
    }

    public void turnOffLaptop(){
        this.deviceLaptop.powerOff();
    }

    public void makeLaptopLouder(){
        this.deviceLaptop.volumeUp();
    }

    public void makeLaptopSilence(){
        this.deviceLaptop.volumeDown();
    }
}