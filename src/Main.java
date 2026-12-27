public class Main {
    public static void main(String[] args) {
        Hotel hotel = new Hotel(5);

        HotelRoom r1 = new HotelRoom("101", "Standard", 15000, 2);
        HotelRoom r2 = new HotelRoom("102", "Suite", 35000, 4);
        HotelRoom r3 = new HotelRoom("103", 12000); // this(...) конструкторы

        hotel.add(r1);
        hotel.add(r2);
        hotel.add(r3);

        System.out.println("=== All Rooms ===");
        hotel.printAll();

        System.out.println("\nAverage price: " + hotel.averagePrice());
        System.out.println("Available rooms: " + hotel.countAvailable());

        System.out.println("\n=== Booking & Discount ===");
        System.out.println("Booking room 101: " + r1.book());
        System.out.println("Booking room 101 again: " + r1.book());
        System.out.println("Available rooms after booking: " + hotel.countAvailable());

        r2.applyDiscount(10);
        System.out.println("Room 102 after 10% discount: " + r2);

        System.out.println("Check out room 101: " + r1.checkOut());

        System.out.println("\n=== Search & Remove ===");
        System.out.println("Find ID 2: " + hotel.findById(2));
        System.out.println("Remove ID 1: " + hotel.removeById(1));

        System.out.println("\n=== Remaining Rooms ===");
        hotel.printAll();

        System.out.println("\n=== Validation Demo ===");
        try {
            new HotelRoom("999", "VIP", -5000, 2);
        } catch (IllegalArgumentException e) {
            System.out.println("Rejected: " + e.getMessage());
        }
    }
}
