import java.util.Scanner; // I/O only allowed it is not a collection

public class Main {
    public static void main(String[] args) {
        RideSharingSystem system = new RideSharingSystem();

        system.loadRidersFromCSV("riders_100.csv");
        system.loadDriversFromCSV("drivers_30.csv");
        system.loadRidesFromCSV("rides_40.csv");

        Scanner input = new Scanner(System.in);
        int choice = -1;
        while (choice != 0) {
            printMenu();
            System.out.print("Enter your choice: ");
            if (!input.hasNextLine()) break;
            try {
                choice = Integer.parseInt(input.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid choice. Enter a number from 0 to 12.");
                continue;
            }

            switch (choice) {
                case 1: {
                    printAll(system.getAllRiders());
                    break;
                }

                case 2: {
                    System.out.print("Enter home city: ");
                    String homeCity = input.nextLine().trim();

                    printAll(system.searchRidersByHomeCity(homeCity));
                    break;
                }

                case 3: {
                    System.out.print("Enter full name: ");
                    String fullName = input.nextLine().trim();

                    printAll(system.searchRidersByName(fullName));
                    break;
                }

                case 4: {
                    try {
                        System.out.print("Rider ID: ");
                        int rId = Integer.parseInt(input.nextLine().trim());

                        System.out.print("Full name: ");
                        String rName = input.nextLine().trim();

                        System.out.print("Phone number (10 digits): ");
                        String rPhone = input.nextLine().trim();

                        System.out.print("Email: ");
                        String rEmail = input.nextLine().trim();

                        System.out.print("Home city: ");
                        String rCity = input.nextLine().trim();

                        Rider rider = new Rider(rId, rName, rPhone, rEmail, rCity);
                        boolean success = system.addRider(rider);

                        if (success) {
                            System.out.println("Rider added successfully.");
                        } else {
                            System.out.println("Failed to add rider: duplicate ID, duplicate email, or invalid information.");
                        }
                    } catch (IllegalArgumentException e) {
                        System.out.println("Invalid rider information: " + e.getMessage());
                    }

                    break;
                }

                case 5: {
                    printAll(system.getAllDrivers());
                    break;
                }

                case 6: {
                    try {
                        System.out.print(
                                "Vehicle type (SEDAN, LUXURY_SEDAN, SUV, VAN): ");

                        VehicleType vehicleType = VehicleType.valueOf(
                                input.nextLine().trim().toUpperCase());

                        printAll(system.searchDriversByVehicleType(vehicleType));

                    } catch (IllegalArgumentException e) {
                        System.out.println(
                                "Invalid vehicle type. Enter SEDAN, LUXURY_SEDAN, SUV, or VAN.");
                    }
                    break;
                }

                case 7: {
                    try {
                        System.out.print("Driver ID: ");
                        int dId = Integer.parseInt(input.nextLine().trim());

                        System.out.print("Full name: ");
                        String dName = input.nextLine().trim();

                        System.out.print("Phone number (10 digits): ");
                        String dPhone = input.nextLine().trim();

                        System.out.print("Vehicle plate (e.g., ABC1234): ");
                        String dPlate = input.nextLine().trim();

                        System.out.print("Vehicle type (SEDAN, LUXURY_SEDAN, SUV, VAN): ");
                        VehicleType dType = VehicleType.valueOf(
                                input.nextLine().trim().toUpperCase());

                        Driver driver = new Driver(dId, dName, dPhone, dPlate, dType);
                        boolean success = system.addDriver(driver);

                        if (success) {
                            System.out.println("Driver added successfully.");
                        } else {
                            System.out.println("Failed: duplicate driver ID or vehicle plate.");
                        }
                    } catch (IllegalArgumentException e) {
                        System.out.println(
                                "Invalid driver information. Check ID, phone, plate, and vehicle type.");
                    }
                    break;
                }

                case 8:
                    printAll(system.getAllRidesAlphabetically());
                    break;

                case 9:
                    System.out.print("Enter pickup location: ");
                    String pickupLoc = input.nextLine().trim();
                    printAll(system.searchRidesByPickupLocation(pickupLoc));
                    break;

                case 10:
                    System.out.print("Enter rider name: ");
                    String riderName = input.nextLine().trim();
                    printAll(system.searchRidesByRiderName(riderName));
                    break;

                case 11:
                    System.out.print("Enter pickup location for shared ride: ");
                    String sharedLoc = input.nextLine().trim();
                    printAll(system.getSharedRideParticipants(sharedLoc));
                    break;

                case 12:
                    try {
                        handleAddRide(system, input);
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid ID. Enter numeric IDs.");
                    }
                    break;

                case 0:
                    System.out.println("Goodbye!");
                    break;

                default:
                    System.out.println("Invalid option.");
            }
        }
        input.close();
    }

    // some helper methods
    private static void handleAddRide(RideSharingSystem system, Scanner input) {
        System.out.print("Is this a PRIVATE or SHARED ride?: ");
        String type = input.nextLine().trim().toUpperCase(); // an example for trim is " PRIVATE " it will become
                                                             // "PRIVATE" with no extra space

        System.out.print("Pickup Location: ");
        String pLoc = input.nextLine().trim();

        // Use the helper method to read dates safely from the user
        IDateTime pickupTime = readDateTime(input, "Pickup Time");
        IDateTime dropoffTime = readDateTime(input, "Drop-off Time");

        System.out.print("Drop-off Location: ");
        String dLoc = input.nextLine().trim();

        System.out.print("Driver ID: ");
        int dId = Integer.parseInt(input.nextLine().trim()); // we convert the id form String to int

        if (type.equals("PRIVATE")) {
            System.out.print("Rider ID: ");
            int rId = Integer.parseInt(input.nextLine().trim());

            boolean success = system.schedulePrivateRide(pLoc, pickupTime, dropoffTime, dLoc, rId, dId);
            System.out.println(success
                    ? "Private ride scheduled successfully!"
                    : "Failed to schedule (conflict or invalid ID).");

        } else if (type.equals("SHARED")) {
            System.out.print("Enter Rider IDs (comma separated, e.g., 1,2,3): ");
            String idsString = input.nextLine();

            // Convert "1,2,3" into an array [1, 2, 3]
            String[] parts = idsString.split(",", -1);
            int[] rIds = new int[parts.length];

            try {
                for (int i = 0; i < parts.length; i++) {
                    rIds[i] = Integer.parseInt(parts[i].trim());
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid rider IDs. Please enter numbers separated by commas.");
                return;
            }

            boolean success = system.scheduleSharedRide(pLoc, pickupTime, dropoffTime, dLoc, rIds, dId);
            System.out.println(success
                    ? "Shared ride scheduled successfully!"
                    : "Failed to schedule (conflict or invalid ID).");

        } else {
            System.out.println("Invalid ride type.");
        }
    }

    private static IDateTime readDateTime(Scanner input, String prompt) {
        while (true) {
            System.out.print(prompt + " (Format MM/DD/YYYY HH:MM): ");
            String line = input.nextLine().trim();

            try {
                // Split "10/20/2026 14:00" into ["10/20/2026", "14:00"]
                String[] mainParts = line.split(" ");

                // Split date into ["10", "20", "2026"]
                String[] dateParts = mainParts[0].split("/");
                int month = Integer.parseInt(dateParts[0]);
                int day = Integer.parseInt(dateParts[1]);
                int year = Integer.parseInt(dateParts[2]);

                // Split time into ["14", "00"]
                String[] timeParts = mainParts[1].split(":");
                int hour = Integer.parseInt(timeParts[0]);
                int minute = Integer.parseInt(timeParts[1]);

                // Create and return the DateTime object
                return new DateTime(year, month, day, hour, minute);
            } catch (IllegalArgumentException | ArrayIndexOutOfBoundsException e) {
                System.out.println("Wrong format. Please try again.");
            }
        }
    }

    private static <T> void printAll(LinkedList<T> items) {
        if (items == null || items.empty()) {
            System.out.println("No results found.");
            return;
        }

        items.findFirst();
        while (true) {
            System.out.println(items.retrieve());

            if (items.last()) {
                break;
            }
            items.findNext();
        }
    }

    private static void printMenu() {
        System.out.println();
        System.out.println("RIDE SHARING SYSTEM");
        System.out.println("--------------------------------------------------");

        System.out.println("RIDER MANAGEMENT");
        System.out.println("1. List all riders");
        System.out.println("2. Search for riders by home city");
        System.out.println("3. Search for riders by name");
        System.out.println("4. Add a rider");
        System.out.println();

        System.out.println("DRIVER MANAGEMENT");
        System.out.println("5. List all drivers");
        System.out.println("6. Search for drivers by vehicle type");
        System.out.println("7. Add a driver");
        System.out.println();

        System.out.println("RIDE MANAGEMENT");
        System.out.println("8. List all rides alphabetically by pickup location");
        System.out.println("9. Search for rides by pickup location");
        System.out.println("10. Search for rides by rider name");
        System.out.println("11. List the participants of a shared ride by pickup location");
        System.out.println("12. Add a ride (private or shared)");
        System.out.println();

        System.out.println("0. Exit the program");
        System.out.println("--------------------------------------------------");
    }
}
