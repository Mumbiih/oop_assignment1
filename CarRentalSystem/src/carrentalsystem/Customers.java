package carrentalsystem;

/**
 * Represents a person looking to borrow a vehicle from our network.
 */
public class Customers {
    private final String name;
    private final String id;

    /**
     * Registers a new client with their full name and national ID.
     * @param name
     */
    public Customers(String name, String id) {
        this.name = name;
        this.id = id;
    }

    /**
     * Retrieves the full name of the customer.
     */
    public String getName() {
        return name;
    }

    /**
     * Retrieves the national ID of the customer.
     */
    public String getId() {
        return id;
    }
}