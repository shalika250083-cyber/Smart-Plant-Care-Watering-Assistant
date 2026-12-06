
class Plant {
    String name;

    Plant(String name) {
        this.name = name;
    }

    void wateringFrequency() {
        System.out.println("Watering information");
    }

    void sunlightAlert() {
        System.out.println("Sunlight information");
    }

    void healthStatus() {
        System.out.println("Check soil and leaves regularly.");
    }
}

class Succulent extends Plant {
    Succulent() {
        super("Succulent");
    }

    void wateringFrequency() {
        System.out.println("Water once every 2 weeks.");
    }

    void sunlightAlert() {
        System.out.println("Needs bright sunlight.");
    }

    void healthStatus() {
        System.out.println("Status: Healthy when soil is dry.");
    }
}

class Fern extends Plant {
    Fern() {
        super("Fern");
    }

    void wateringFrequency() {
        System.out.println("Water every 2 to 3 days.");
    }

    void sunlightAlert() {
        System.out.println("Needs indirect sunlight.");
    }

    void healthStatus() {
        System.out.println("Status: Keep soil moist.");
    }
}

class FloweringPlant extends Plant {
    FloweringPlant() {
        super("Flowering Plant");
    }

    void wateringFrequency() {
        System.out.println("Water every 2 days.");
    }

    void sunlightAlert() {
        System.out.println("Needs 6 hours of sunlight.");
    }

    void healthStatus() {
        System.out.println("Status: Check flowers and leaves.");
    }
}

public class Main {
    public static void main(String[] args) {
        java.util.Scanner sc = new java.util.Scanner(System.in);

        Plant p1 = new Succulent();
        Plant p2 = new Fern();
        Plant p3 = new FloweringPlant();

        int choice;

        do {
            System.out.println("\n===== SMART PLANT CARE SYSTEM =====");
            System.out.println("1. Succulent");
            System.out.println("2. Fern");
            System.out.println("3. Flowering Plant");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("\nSucculent:");
                    p1.wateringFrequency();
                    p1.sunlightAlert();
                    p1.healthStatus();
                    break;

                case 2:
                    System.out.println("\nFern:");
                    p2.wateringFrequency();
                    p2.sunlightAlert();
                    p2.healthStatus();
                    break;

                case 3:
                    System.out.println("\nFlowering Plant:");
                    p3.wateringFrequency();
                    p3.sunlightAlert();
                    p3.healthStatus();
                    break;

                case 4:
                    System.out.println("Thank you!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }
        } while (choice != 4);

        sc.close();
    }
}
