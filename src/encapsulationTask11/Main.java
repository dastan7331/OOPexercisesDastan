package encapsulationTask11;

public class Main {
    public static void main(String[] args) {
        House house = new House();
        house.setAddress("1/8 Ankara st.");
        house.setNumberOfRooms(25);
        house.setArea(120.5);

        System.out.println("Address: " + house.getAddress());
        System.out.println("Number of Rooms: " + house.getNumberOfRooms());
        System.out.println("Area: " + house.getArea() + " m²");
        System.out.println("Price: $" + house.calculatePrice(1500));
    }
}