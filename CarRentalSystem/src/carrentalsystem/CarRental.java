package carrentalsystem;
public class CarRental {
    public static void main(String[] args) {
        LendAgency agency = new LendAgency();

        Cars motorcar1 = new Cars("Germanmachine", "Benz", 2020);
        Cars motorcar2;
        motorcar2 = new Cars("Germanmachine", "Benz", 2019);
        Customers Reen = new Customers("Reen Njiru", "G001");

        agency.addCar(motorcar1);
        agency.addCar(motorcar2);
        agency.addClient(Reen);

        System.out.println("\nIsaac trying to take out the first GariFiti...");
        if (agency.rentCar(Reen, motorcar1)) {
            System.out.println("Success! Isaac is now cruising with the ride.");
        } else {
            System.out.println("Couldn’t process. The ride is currently taken.");
        }

        System.out.println("\nAttempting another rental on the same ride...");
        if (!agency.rentCar(Reen, motorcar1)) {
            System.out.println("Expected result: Still in use by someone else.");
        } else {
            System.out.println("Unexpected behavior! Car lent twice?");
        }

        System.out.println("\nReen bringing back the ride...");
        agency.returnCar(motorcar1);

        System.out.println("\nReen goes again for the same ride...");
        if (agency.rentCar(Reen, motorcar1)) {
            System.out.println("Great! The ride is back with Reen.");
        }

        System.out.println("\nFinal report of available rides:");
        for (Cars car : agency.getCars()) {
            System.out.println(car);
        }
    }
}