package sacco;

import java.util.Scanner;

class sacco extends Exception {
    // Declare parameterized constructor.
    sacco(String COMMENT) {
        super(COMMENT); // Call super exception class constructor.
    }

    static double time, distance, speed; // make it static to enable referencing from static context

    static void COMPUTE_SPEED() throws sacco { // make it static to enable referencing from static context
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter time=");
        time = sc.nextDouble();
        System.out.println("Enter distance=");
        distance = sc.nextDouble();
        speed = distance / time;
        System.out.printf("Speed=%.2f km/h\n", speed);
    }

    public static void main(String[] args) {
        try {
            COMPUTE_SPEED();
            sacco vehicle = new sacco("overspeeding");
            if (speed > 80) {
                throw vehicle;
            } else {
                System.out.println("within the range");
            }
        } catch (sacco e) {
            System.out.println(e.getMessage());
        }
}
    
