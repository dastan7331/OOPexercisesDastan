package encapsulationTask10;

public class Main {
    public static void main(String[] args) {
        Desktop desktop = new Desktop();
        desktop.setBrand("Dastan");
        desktop.setProcessor("Intel i7");
        desktop.setRamSize(16);
        desktop.upgradeRam(16);

        System.out.println("Brand: " + desktop.getBrand());
        System.out.println("Processor: " + desktop.getProcessor());
        System.out.println("RAM Size: " + desktop.getRamSize() + " GB");
    }
}