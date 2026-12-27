public class HotelRoomTest {
    public static void main(String[] args) {
        // 1. Normal cases
        HotelRoom r1 = new HotelRoom("201", "Double", 20000, 2);
        check("Normal: price saved", r1.getPricePerNight() == 20000);
        check("Normal: book available room", r1.book());
        check("Normal: room is now unavailable", !r1.isAvailable());

        Hotel hotel = new Hotel(2);
        hotel.add(r1);
        HotelRoom r2 = new HotelRoom("202", 10000);
        hotel.add(r2);
        check("Normal: average price", hotel.averagePrice() == 15000.0);

        // 2. Boundary cases
        HotelRoom minRoom = new HotelRoom("1", 1);
        check("Boundary: capacity 1 and price 1 accepted", minRoom.getCapacity() == 1 && minRoom.getPricePerNight() == 1);

        Hotel emptyHotel = new Hotel(1);
        check("Boundary: empty hotel average price is 0", emptyHotel.averagePrice() == 0.0);

        check("Boundary: full hotel rejects new room", !hotel.add(minRoom));

        // 3. Invalid cases
        try {
            new HotelRoom("301", "VIP", 0, 2);
            check("Invalid: 0 price rejected", false);
        } catch (IllegalArgumentException e) {
            check("Invalid: 0 price rejected", true);
        }

        try {
            new HotelRoom("", "VIP", 15000, 2);
            check("Invalid: empty room number rejected", false);
        } catch (IllegalArgumentException e) {
            check("Invalid: empty room number rejected", true);
        }

        try {
            r2.applyDiscount(150);
            check("Invalid: discount > 100 rejected", false);
        } catch (IllegalArgumentException e) {
            check("Invalid: discount > 100 rejected", true);
        }
    }

    static void check(String name, boolean ok) {
        System.out.println((ok ? "PASS: " : "FAIL: ") + name);
    }
}
