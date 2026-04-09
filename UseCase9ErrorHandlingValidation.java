import java.util.*;

class InvalidBookingException extends Exception {
    public InvalidBookingException(String message) {
        super(message);
    }
}

class HotelInventory {
    private Map<String, Integer> rooms = new HashMap<>();

    public HotelInventory() {
        rooms.put("STANDARD", 5);
        rooms.put("DELUXE", 3);
        rooms.put("SUITE", 2);
    }

    public void validateRoomType(String type) throws InvalidBookingException {
        if (!rooms.containsKey(type)) {
            throw new InvalidBookingException("Invalid room type: " + type);
        }
    }

    public void validateAvailability(String type, int count) throws InvalidBookingException {
        int available = rooms.get(type);
        if (count <= 0) {
            throw new InvalidBookingException("Invalid booking count");
        }
        if (available < count) {
            throw new InvalidBookingException("Not enough rooms available");
        }
    }

    public void bookRoom(String type, int count) throws InvalidBookingException {
        validateRoomType(type);
        validateAvailability(type, count);
        rooms.put(type, rooms.get(type) - count);
        System.out.println("Booking successful for " + count + " " + type + " room(s)");
    }

    public void displayInventory() {
        System.out.println("Current Inventory:");
        for (Map.Entry<String, Integer> entry : rooms.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
    }
}

public class UseCase9ErrorHandlingValidation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        HotelInventory inventory = new HotelInventory();

        while (true) {
            try {
                System.out.println("\nEnter room type (STANDARD/DELUXE/SUITE) or EXIT:");
                String type = sc.next().toUpperCase();

                if (type.equals("EXIT")) {
                    break;
                }

                System.out.println("Enter number of rooms:");
                int count = sc.nextInt();

                inventory.bookRoom(type, count);
                inventory.displayInventory();

            } catch (InvalidBookingException e) {
                System.out.println("Error: " + e.getMessage());
            } catch (Exception e) {
                System.out.println("Invalid input format");
                sc.nextLine();
            }
        }

        sc.close();
        System.out.println("System exited safely");
    }
}