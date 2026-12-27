public class HotelRoom {

    private static int nextId = 1;



    private final int id;

    private String roomNumber;

    private String type;

    private double pricePerNight;

    private int capacity;

    private boolean available;



// Негізгі конструктор (барлық өрістерді қабылдайды)

    public HotelRoom(String roomNumber, String type, double pricePerNight, int capacity) {

        this.id = nextId++;

        setRoomNumber(roomNumber);

        setType(type);

        setPricePerNight(pricePerNight);

        setCapacity(capacity);

        this.available = true;

    }



// Екінші конструктор (this(...) арқылы біріншіні шақырады)

    public HotelRoom(String roomNumber, double pricePerNight) {

        this(roomNumber, "Standard", pricePerNight, 2);

    }



// Getters

    public int getId() {

        return id;

    }



    public String getRoomNumber() {

        return roomNumber;

    }



    public String getType() {

        return type;

    }



    public double getPricePerNight() {

        return pricePerNight;

    }



    public int getCapacity() {

        return capacity;

    }



    public boolean isAvailable() {

        return available;

    }



// Setters (id-ге setter жоқ!)

    public void setRoomNumber(String roomNumber) {

        if (roomNumber == null || roomNumber.trim().isEmpty()) {

            throw new IllegalArgumentException("Room number cannot be empty");

        }

        this.roomNumber = roomNumber.trim();

    }



    public void setType(String type) {

        if (type == null || type.trim().isEmpty()) {

            throw new IllegalArgumentException("Room type cannot be empty");

        }

        this.type = type.trim();

    }



    public void setPricePerNight(double pricePerNight) {

        if (pricePerNight <= 0) {

            throw new IllegalArgumentException("Price per night must be positive");

        }

        this.pricePerNight = pricePerNight;

    }



    public void setCapacity(int capacity) {

        if (capacity <= 0) {

            throw new IllegalArgumentException("Capacity must be at least 1");

        }

        this.capacity = capacity;

    }



// Behaviour methods (кемінде 3 мағыналы әдіс)

    public boolean book() {

        if (!available) {

            return false;

        }

        available = false;

        return true;

    }



    public boolean checkOut() {

        if (available) {

            return false;

        }

        available = true;

        return true;

    }



    public void applyDiscount(double percent) {

        if (percent <= 0 || percent >= 100) {

            throw new IllegalArgumentException("Discount percent must be between 0 and 100");

        }

        pricePerNight = pricePerNight * (1 - percent / 100.0);

    }



    @Override

    public String toString() {

        return String.format(

                "HotelRoom{id=%d, roomNumber='%s', type='%s', price=%.2f, capacity=%d, available=%s}",

                id, roomNumber, type, pricePerNight, capacity, available

        );

    }

}

```[cite: 1, 2, 3]