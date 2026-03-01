package encapsulationTask9;

public class Main {
    public static void main(String[] args) {
        Smartphone phone = new Smartphone();
        phone.setBrand("Apple");
        phone.setModel("iPhone 14 Pro Max");
        phone.setStorageCapacity(128);
        phone.increaseStorage(128);

        System.out.println("Brand: " + phone.getBrand());
        System.out.println("Model: " + phone.getModel());
        System.out.println("Storage Capacity: " + phone.getStorageCapacity() + " GB");
    }
}