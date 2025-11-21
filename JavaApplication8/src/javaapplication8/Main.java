package javaapplication8;

import java.util.Scanner;

public class Main {
    // Overloaded method ME to compute age
    public static int ME(int birth, int current) {
        return current - birth;
    }

    // Overloaded method ME to compute retirement year (assuming retirement at age 65)
    public static int ME(int birth) {
        return birth + 60;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter your year of birth: ");
        int birth = scanner.nextInt();
        
        System.out.print("Enter the current year: ");
        int current = scanner.nextInt();
        
        System.out.println("Your age is: " + ME(birth, current));
        System.out.println("Your retirement year is: " + ME(birth));
        
        scanner.close();
    }
}
